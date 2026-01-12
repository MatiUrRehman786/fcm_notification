package com.sonitech.fcm.notification.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sonitech.fcm.notification.databinding.ItemDesignAppBinding
import com.sonitech.fcm.notification.model.AppsModel

class AppsAdapter(
    private val isAppUrlSelection: Boolean,
    private val appsList: List<AppsModel>,
    private val onItemClick: (AppsModel) -> Unit
) : RecyclerView.Adapter<AppsAdapter.AppsViewHolder>() {

    inner class AppsViewHolder(private val binding: ItemDesignAppBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(appsModel: AppsModel) {

            if(isAppUrlSelection){
                binding.sendBtn.text="Select"
            }else{

                binding.sendBtn.text="Send"
            }

            binding.titleTV.text = appsModel.title
            binding.shoertDesTV.text = appsModel.topic

            Glide.with(binding.notificationIconIV.context)
                .load(appsModel.icon)
                .into(binding.notificationIconIV)

            binding.sendBtn.setOnClickListener {
                onItemClick(appsModel)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppsViewHolder {
        val binding = ItemDesignAppBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AppsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AppsViewHolder, position: Int) {
        holder.bind(appsList[position])
    }

    override fun getItemCount(): Int = appsList.size
}

