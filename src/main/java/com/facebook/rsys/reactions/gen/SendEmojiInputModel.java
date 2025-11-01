package com.facebook.rsys.reactions.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class SendEmojiInputModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(31);
    public static long sMcfTypeId;
    public final String emojiId;
    public final int source;
    public final int type;

    public SendEmojiInputModel(String str, int i, int i2) {
        AbstractC165627oS.A1Q(str, i);
        C1RM.A00(Integer.valueOf(i2));
        this.emojiId = str;
        this.type = i;
        this.source = i2;
    }

    public static native SendEmojiInputModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SendEmojiInputModel) {
                SendEmojiInputModel sendEmojiInputModel = (SendEmojiInputModel) obj;
                if (!this.emojiId.equals(sendEmojiInputModel.emojiId) || this.type != sendEmojiInputModel.type || this.source != sendEmojiInputModel.source) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.emojiId, 527) + this.type) * 31) + this.source;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SendEmojiInputModel{emojiId=");
        sbA0k.append(this.emojiId);
        sbA0k.append(",type=");
        sbA0k.append(this.type);
        sbA0k.append(",source=");
        sbA0k.append(this.source);
        return C18O.A0n(sbA0k);
    }
}
