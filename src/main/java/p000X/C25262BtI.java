package p000X;

import android.animation.ValueAnimator;

/* renamed from: X.BtI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25262BtI extends C4DG {
    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c49352Fl, 1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.addUpdateListener(new C22808As2(c45441zCA0J, 12));
        C0ID.A00(valueAnimatorOfFloat);
        C28337DVf c28337DVf = C28337DVf.A00;
        C49402Fq c49402FqA0o = AbstractC22358AkJ.A0o(c49352Fl, AbstractC22358AkJ.A0p(KG5.A00, true), E0B.A00);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        return new C2G1(AbstractC165637oT.A0J(AbstractC22362AkN.A0R(AbstractC22363AkO.A0Q(null, num, 100.0f, 0), new C120675mV(c45441zCA0J, num)), 0.0d, 1), c28337DVf, c49402FqA0o);
    }
}
