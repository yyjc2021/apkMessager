package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.0Fq */
/* loaded from: classes.dex */
public final class C08500Fq extends C0WK {
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08500Fq(C07590Bm c07590Bm, boolean z, boolean z2) {
        super(c07590Bm);
        C24750yX.A0G(c07590Bm, 1);
        Integer num = c07590Bm.A00;
        Integer num2 = C0RG.A01;
        Fragment fragmentA00 = c07590Bm.A00();
        this.A01 = num == num2 ? z ? fragmentA00.getReenterTransition() : fragmentA00.getEnterTransition() : z ? fragmentA00.getReturnTransition() : fragmentA00.getExitTransition();
        this.A02 = num == num2 ? z ? fragmentA00.getAllowReturnTransitionOverlap() : fragmentA00.getAllowEnterTransitionOverlap() : true;
        this.A00 = z2 ? z ? fragmentA00.getSharedElementReturnTransition() : fragmentA00.getSharedElementEnterTransition() : null;
    }

    private final C0XI A00(Object obj) {
        C0XI c0xi = C0XC.A00;
        if (c0xi.A0N(obj) || ((c0xi = C0XC.A01) != null && c0xi.A0N(obj))) {
            return c0xi;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Transition ");
        sbA0k.append(obj);
        sbA0k.append(" for fragment ");
        sbA0k.append(super.A00.A00());
        throw AnonymousClass001.A0M(" is not a valid framework Transition or AndroidX Transition", sbA0k);
    }

    public final C0XI A02() {
        Object obj = this.A01;
        C0XI c0xiA00 = obj == null ? null : A00(obj);
        Object obj2 = this.A00;
        C0XI c0xiA002 = obj2 == null ? null : A00(obj2);
        if (c0xiA00 == null) {
            return c0xiA002;
        }
        if (c0xiA002 == null || c0xiA00 == c0xiA002) {
            return c0xiA00;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
        sbA0k.append(super.A00.A00());
        sbA0k.append(" returned Transition ");
        sbA0k.append(obj);
        throw AnonymousClass002.A05(obj2, " which uses a different Transition  type than its shared element transition ", sbA0k);
    }
}
