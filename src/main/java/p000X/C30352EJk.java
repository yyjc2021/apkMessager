package p000X;

import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.EJk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30352EJk {
    public final float A00;
    public final MontageMessageReaction A01;
    public final UserKey A02;

    @NeverInline
    public C30352EJk(MontageMessageReaction montageMessageReaction, UserKey userKey, float f) {
        C24750yX.A0G(userKey, 1);
        C24750yX.A0G(montageMessageReaction, 2);
        this.A02 = userKey;
        this.A01 = montageMessageReaction;
        this.A00 = f;
    }
}
