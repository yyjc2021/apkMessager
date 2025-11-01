package com.facebook.rsys.reactions.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class EmojiModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(71);
    public static long sMcfTypeId;
    public final String emojiClickId;
    public final String emojiId;
    public final int type;

    public EmojiModel(String str, String str2, int i) {
        C1RM.A00(str);
        AbstractC165627oS.A1Q(str2, i);
        this.emojiId = str;
        this.emojiClickId = str2;
        this.type = i;
    }

    public static native EmojiModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EmojiModel) {
                EmojiModel emojiModel = (EmojiModel) obj;
                if (!this.emojiId.equals(emojiModel.emojiId) || !this.emojiClickId.equals(emojiModel.emojiClickId) || this.type != emojiModel.type) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.emojiClickId, AnonymousClass001.A04(this.emojiId, 527)) + this.type;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EmojiModel{emojiId=");
        sbA0k.append(this.emojiId);
        sbA0k.append(",emojiClickId=");
        sbA0k.append(this.emojiClickId);
        sbA0k.append(",type=");
        sbA0k.append(this.type);
        return C18O.A0n(sbA0k);
    }
}
