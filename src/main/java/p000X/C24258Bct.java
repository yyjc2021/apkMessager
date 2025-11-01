package p000X;

import android.text.InputFilter;
import android.text.TextWatcher;

/* renamed from: X.Bct, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24258Bct extends C1H4 {
    public C57162hE A00;
    public IFB A01;
    public C23889BPq A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22490AmU(24, this, c479229a));
        IFB ifb = this.A01;
        boolean z = ifb.A09;
        C41681s6 c41681s6 = c479229a.A06;
        if (z) {
            C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
            c169057vIA05.A1Q(null);
            c169057vIA05.A01.A01 = 17;
            c169057vIA05.A1m(this.A00);
            c169057vIA05.A2Y(ifb.A05);
            c169057vIA05.A2Q(2132024253);
            C169037vG c169037vG = c169057vIA05.A01;
            c169037vG.A0D = null;
            c169057vIA05.A2R(3);
            c169037vG.A0i = true;
            c169057vIA05.A2U(new InputFilter.LengthFilter(1024));
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            C23889BPq c23889BPq = this.A02;
            c169057vIA05.A20(anonymousClass277, AbstractC165617oR.A02(c479229a, c23889BPq.A0D));
            c169057vIA05.A20(AnonymousClass277.HORIZONTAL, AbstractC165617oR.A02(c479229a, c23889BPq.A0B));
            c169057vIA05.A2A("add_yours_prompt");
            c169057vIA05.A01.A08 = 4;
            c169057vIA05.A01.A09 = AbstractC165617oR.A02(c479229a, c23889BPq.A0C);
            c169057vIA05.A2V((TextWatcher) c2jgA00.A00());
            c169057vIA05.A01.A0C = C43911wQ.A01(c41681s6.A0C, C0RG.A01);
            c169057vIA05.A0T();
            c1gbA2N = c169057vIA05.A2O();
        } else {
            C2IM c2imA05 = C2IK.A05(c41681s6, 0);
            c2imA05.A2Q();
            c2imA05.A2l(3);
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
            C23889BPq c23889BPq2 = this.A02;
            c2imA05.A20(anonymousClass2772, AbstractC165617oR.A02(c479229a, c23889BPq2.A0D));
            c2imA05.A20(AnonymousClass277.HORIZONTAL, AbstractC165617oR.A02(c479229a, c23889BPq2.A0B));
            c2imA05.A2s(AbstractC165617oR.A02(c479229a, c23889BPq2.A0C));
            c2imA05.A2v(C43911wQ.A01(c41681s6.A0C, C0RG.A01));
            c2imA05.A0T();
            c2imA05.A36(false);
            String str = ifb.A05;
            if (str.length() == 0) {
                c2imA05.A2r(2132024253);
            } else {
                c2imA05.A34(str);
            }
            c1gbA2N = c2imA05.A2N();
        }
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }
}
