package uz.unnarsx.cherrygram.chats.ui

import android.content.Context
import android.view.View
import org.telegram.messenger.MessageObject
import org.telegram.ui.ChatActivity

class MessageMenuCompactView @JvmOverloads constructor(
    chatActivity: ChatActivity? = null,
    selectedObject: MessageObject? = null,
    optionsSize: Int = 0,
    allowReply: Boolean = false,
    allowReplyDirectly: Boolean = false,
    allowEdit: Boolean = false,
    allowForward: Boolean = false,
    allowCopy: Boolean = false,
    allowCopyPhoto: Boolean = false,
    allowCopyLink: Boolean = false,
    allowDelete: Boolean = false
) : View(chatActivity?.context) {
    companion object {
        @JvmStatic
        fun allowCompactStyle(): Boolean = false
    }
}
