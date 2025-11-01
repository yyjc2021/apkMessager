package com.facebook.rsys.reactions.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class EmojiReactionsParticipantModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(73);
    public static long sMcfTypeId;
    public final EmojiModel emoji;
    public final long emojiExpiryTime;
    public final String participantId;
    public final ArrayList reactions;

    public EmojiReactionsParticipantModel(String str, EmojiModel emojiModel, long j, ArrayList arrayList) {
        C1RM.A00(str);
        C1RM.A00(emojiModel);
        C1RM.A00(Long.valueOf(j));
        C1RM.A00(arrayList);
        this.participantId = str;
        this.emoji = emojiModel;
        this.emojiExpiryTime = j;
        this.reactions = arrayList;
    }

    public static native EmojiReactionsParticipantModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EmojiReactionsParticipantModel) {
                EmojiReactionsParticipantModel emojiReactionsParticipantModel = (EmojiReactionsParticipantModel) obj;
                if (!this.participantId.equals(emojiReactionsParticipantModel.participantId) || !this.emoji.equals(emojiReactionsParticipantModel.emoji) || this.emojiExpiryTime != emojiReactionsParticipantModel.emojiExpiryTime || !this.reactions.equals(emojiReactionsParticipantModel.reactions)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.reactions, AnonymousClass002.A01(this.emojiExpiryTime, AnonymousClass002.A03(this.emoji, AnonymousClass001.A04(this.participantId, 527))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EmojiReactionsParticipantModel{participantId=");
        sbA0k.append(this.participantId);
        sbA0k.append(",emoji=");
        sbA0k.append(this.emoji);
        sbA0k.append(",emojiExpiryTime=");
        sbA0k.append(this.emojiExpiryTime);
        sbA0k.append(",reactions=");
        return AbstractC165637oT.A0v(this.reactions, sbA0k);
    }
}
