package com.facebook.rsys.reactions.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class EmojiReactionsModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(72);
    public static long sMcfTypeId;
    public final ArrayList emojiParticipants;
    public final boolean isEmojiReactionsFeatureEnabled;
    public final PendingReactionModel pendingReaction;

    public EmojiReactionsModel(ArrayList arrayList, boolean z, PendingReactionModel pendingReactionModel) {
        if (arrayList != null) {
            Boolean boolValueOf = Boolean.valueOf(z);
            if (boolValueOf != null) {
                this.emojiParticipants = arrayList;
                this.isEmojiReactionsFeatureEnabled = z;
                this.pendingReaction = pendingReactionModel;
                return;
            }
            C1RM.A00(boolValueOf);
        } else {
            C1RM.A00(arrayList);
        }
        throw C0RU.createAndThrow();
    }

    public static native EmojiReactionsModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EmojiReactionsModel) {
                EmojiReactionsModel emojiReactionsModel = (EmojiReactionsModel) obj;
                if (this.emojiParticipants.equals(emojiReactionsModel.emojiParticipants) && this.isEmojiReactionsFeatureEnabled == emojiReactionsModel.isEmojiReactionsFeatureEnabled) {
                    PendingReactionModel pendingReactionModel = this.pendingReaction;
                    PendingReactionModel pendingReactionModel2 = emojiReactionsModel.pendingReaction;
                    if (pendingReactionModel != null ? !pendingReactionModel.equals(pendingReactionModel2) : pendingReactionModel2 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.emojiParticipants, 527) + (this.isEmojiReactionsFeatureEnabled ? 1 : 0)) * 31) + AnonymousClass001.A00(this.pendingReaction);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EmojiReactionsModel{emojiParticipants=");
        sbA0k.append(this.emojiParticipants);
        sbA0k.append(",isEmojiReactionsFeatureEnabled=");
        sbA0k.append(this.isEmojiReactionsFeatureEnabled);
        sbA0k.append(",pendingReaction=");
        return AbstractC165637oT.A0v(this.pendingReaction, sbA0k);
    }
}
