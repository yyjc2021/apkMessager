package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.DFw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27948DFw implements InterfaceC11400Ue {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C479229a A01;
    public final /* synthetic */ C2JG A02;
    public final /* synthetic */ C2JG A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public C27948DFw(Context context, C479229a c479229a, C2JG c2jg, C2JG c2jg2, boolean z, boolean z2) {
        this.A05 = z;
        this.A04 = z2;
        this.A03 = c2jg;
        this.A01 = c479229a;
        this.A00 = context;
        this.A02 = c2jg2;
    }

    @Override // p000X.InterfaceC11400Ue
    public final C0A1 BpV(View view, C0A1 c0a1) {
        EnumC44982LFw enumC44982LFw;
        C24750yX.A0I(view, c0a1);
        C08290Eo c08290Eo = c0a1.A00;
        boolean zA0J = c08290Eo.A0J(8);
        C0PO c0poA0C = c08290Eo.A0C(8);
        C24750yX.A0C(c0poA0C);
        C0PO c0poA0C2 = c08290Eo.A0C(2);
        C24750yX.A0C(c0poA0C2);
        if (this.A05 && !this.A04) {
            C2JG c2jg = this.A03;
            int iA05 = AbstractC165637oT.A05(this.A01, 14.0d);
            int i = c0poA0C.A00;
            if (zA0J) {
                i -= c0poA0C2.A00;
            }
            c2jg.A04(AbstractC22352AkD.A0f(AbstractC165617oR.A07(iA05 + i)));
        }
        if (this.A04) {
            Context context = this.A00;
            if (zA0J) {
                enumC44982LFw = EnumC44982LFw.A08;
            } else {
                AbstractC41131Jcg.A01(context);
                enumC44982LFw = EnumC44982LFw.A0A;
            }
            NP3.A02(context, null, null, enumC44982LFw, null);
        } else {
            AbstractC22355AkG.A1P(this.A02, zA0J);
            if (!zA0J) {
                AbstractC41131Jcg.A01(this.A00);
            }
        }
        return C0AH.A05(view, c0a1);
    }
}
