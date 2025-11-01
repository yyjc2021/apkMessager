package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class Conversation {
    public static InterfaceC881448s CONVERTER = new C36502HVw(16);
    public static long sMcfTypeId;
    public final String conversationId;
    public final String conversationName;
    public final String conversationProfilePicUrls;
    public final boolean isE2ee;
    public final boolean isSelfConversation;
    public final ArrayList messages;

    public Conversation(String str, String str2, String str3, ArrayList arrayList, boolean z, boolean z2) {
        AbstractC165617oR.A1Y(str, str2, str3);
        AbstractC165627oS.A1S(arrayList, z);
        AbstractC165607oQ.A1W(z2);
        this.conversationName = str;
        this.conversationId = str2;
        this.conversationProfilePicUrls = str3;
        this.messages = arrayList;
        this.isSelfConversation = z;
        this.isE2ee = z2;
    }

    public static native Conversation createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Conversation) {
                Conversation conversation = (Conversation) obj;
                if (!this.conversationName.equals(conversation.conversationName) || !this.conversationId.equals(conversation.conversationId) || !this.conversationProfilePicUrls.equals(conversation.conversationProfilePicUrls) || !this.messages.equals(conversation.messages) || this.isSelfConversation != conversation.isSelfConversation || this.isE2ee != conversation.isE2ee) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.messages, AnonymousClass001.A04(this.conversationProfilePicUrls, AnonymousClass001.A04(this.conversationId, AnonymousClass001.A04(this.conversationName, 527)))) + (this.isSelfConversation ? 1 : 0)) * 31) + (this.isE2ee ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Conversation{conversationName=");
        sbA0k.append(this.conversationName);
        sbA0k.append(",conversationId=");
        sbA0k.append(this.conversationId);
        sbA0k.append(",conversationProfilePicUrls=");
        sbA0k.append(this.conversationProfilePicUrls);
        sbA0k.append(",messages=");
        sbA0k.append(this.messages);
        sbA0k.append(",isSelfConversation=");
        sbA0k.append(this.isSelfConversation);
        sbA0k.append(",isE2ee=");
        return AbstractC165647oU.A0c(sbA0k, this.isE2ee);
    }
}
