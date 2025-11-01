package p000X;

import android.animation.Animator;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HgT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36979HgT {
    public InterfaceC76573fZ A00;
    public final IF7 A01;

    @NeverInline
    public C36979HgT() {
        IF7 if7 = new IF7();
        if7.A03 = "";
        if7.A04 = true;
        if7.A01 = 1;
        if7.A02 = null;
        if7.A00 = 0.0f;
        this.A01 = if7;
    }

    public static final void A00(C36979HgT c36979HgT) {
        InterfaceC76573fZ interfaceC76573fZ = c36979HgT.A00;
        if (interfaceC76573fZ == null) {
            throw AnonymousClass001.A0O();
        }
        IF7 if7 = c36979HgT.A01;
        if (if7.A04) {
            interfaceC76573fZ.ChI();
        }
        int i = if7.A01;
        if (i == 0) {
            interfaceC76573fZ.CqC();
        } else {
            interfaceC76573fZ.CqB(i);
        }
        Animator.AnimatorListener animatorListener = if7.A02;
        if (animatorListener != null) {
            interfaceC76573fZ.A6E(animatorListener);
        }
        interfaceC76573fZ.Cue(if7.A00);
    }
}
