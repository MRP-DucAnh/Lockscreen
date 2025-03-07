package com.afica.wallpaper.utils.dialog

import android.app.AlertDialog
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.widget.Toast
import com.afica.wallpaper.R
import com.afica.wallpaper.databinding.DialogRatingBinding

class DialogManager {
    companion object {
        fun showRatingDialog(context: Context,onRatingSelected: (Int) -> Unit) {
            val binding = DialogRatingBinding.inflate(LayoutInflater.from(context))
            val dialog = AlertDialog.Builder(context)
                .setView(binding.root)
                .setCancelable(true)
                .create()

            val starViews = listOf(
                binding.star1,
                binding.star2,
                binding.star3,
                binding.star4,
                binding.star5
            )

            var selectedRating = 0

            // Cập nhật trạng thái của các ngôi sao
            fun updateStars(rating: Int) {
                selectedRating = rating
                for (i in starViews.indices) {
                    starViews[i].setImageResource(
                        if (i < rating) R.drawable.ic_star_filled else R.drawable.ic_star_outline
                    )
                }
            }
            val handler = Handler(Looper.getMainLooper())
            // Xử lý khi người dùng nhấn vào sao
            for (i in starViews.indices) {
                starViews[i].setOnClickListener {
                    updateStars(i + 1)
                    Toast.makeText(context, context.getString(R.string.thanks_for_rating), Toast.LENGTH_SHORT).show()
                    onRatingSelected(selectedRating)

                    handler.postDelayed({
                        if (dialog.isShowing) {
                            dialog.dismiss()
                        }
                    }, 2000)
                }
            }

            binding.xBtn.setOnClickListener {

                dialog.dismiss()
            }

            dialog.show()
        }
    }
}
