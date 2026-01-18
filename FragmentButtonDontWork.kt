package com.horclotkworkproject.citysightseeingrussia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.horclotkworkproject.citysightseeingrussia.databinding.FragmentButtonDontWorkBinding

class FragmentButtonDontWork : Fragment() {

    private var _binding: FragmentButtonDontWorkBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentButtonDontWorkBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Можно установить текст сообщения, если нужно
        binding.messageText.text = "Информация временно недоступна"

        binding.closeButton.setOnClickListener {
            // Закрыть фрагмент или выполнить другое действие
            parentFragmentManager.beginTransaction().remove(this).commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
