package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.9hQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201579hQ {
    public int A00;
    public String A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.renderer.jumppill.viewmodel.BottomJumpPillWWAIConfig");
                C201579hQ c201579hQ = (C201579hQ) obj;
                if (!C24750yX.areEqual(this.A01, c201579hQ.A01) || this.A04 != c201579hQ.A04 || this.A00 != c201579hQ.A00 || this.A05 != c201579hQ.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AbstractC56782gY.A01(AbstractC93734aB.A03(this.A01), this.A04) + this.A00) * 31, this.A05);
    }
}
