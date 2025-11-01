package p000X;

import android.graphics.Color;

/* renamed from: X.BrE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25147BrE extends C1H4 {
    public static final int A00 = Color.parseColor("#E5E0CE");

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 100.0f, zA1b ? 1 : 0);
        Integer num = C0RG.A00;
        return C2H5.A0Q(c479229a.A06, AbstractC22362AkN.A0f(C61672qw.A00(c29xA0S, num, 100.0f, zA1b ? 1 : 0), num, A00));
    }
}
