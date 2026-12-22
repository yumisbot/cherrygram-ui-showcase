package uz.unnarsx.cherrygram.chats.filters

import org.telegram.messenger.MessageObject
import org.telegram.tgnet.TLRPC

object MessagesFilterHelper {
    private val excluded = ArrayList<String>()

    fun getExcludedList(): String = "cg_excluded_chats_stub"

    fun getExcludedChatsCount(): Int = excluded.size

    fun getArrayList(key: String?): ArrayList<String> = ArrayList(excluded)

    fun saveArrayList(list: ArrayList<String>?, key: String?) {
        excluded.clear()
        if (list != null) excluded.addAll(list)
    }

    fun shouldBlockMessage(messageObject: MessageObject?): Boolean = false

    fun addSpoilerEntities(messageObject: MessageObject?): ArrayList<TLRPC.MessageEntity> =
        messageObject?.messageOwner?.entities ?: ArrayList()

    fun addSpoilerEntities(
        messageObject: MessageObject?,
        entities: ArrayList<TLRPC.MessageEntity>?,
        text: CharSequence?
    ): ArrayList<TLRPC.MessageEntity> = entities ?: ArrayList()

    fun spoilerText(messageObject: MessageObject?, text: CharSequence?): String? = text?.toString()
}
