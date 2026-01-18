package com.horclotkworkproject.citysightseeingrussia

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView

class InfoFragment : Fragment() {
    private var message: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            // Support both "message" (from newInstance) and "infoText" (from MainActivity direct call)
            message = it.getString("message") ?: it.getString("infoText")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_info, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val titleTextView: TextView = view.findViewById(R.id.info_title)
        val messageTextView: TextView = view.findViewById(R.id.info_message)
        val closeButton: ImageButton = view.findViewById(R.id.CloseButton)
        val iconImageView: ImageView = view.findViewById(R.id.info_icon)

        // For simplicity, we use one text field if we only have one string
        messageTextView.text = message
        
        // Hide title if not explicitly provided (we can expand this later if needed)
        titleTextView.visibility = View.GONE

        closeButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        
        // Ensure the fragment captures clicks so they don't leak to the activity below
        view.setOnClickListener { }
    }
}
