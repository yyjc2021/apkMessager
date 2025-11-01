package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMf */
/* loaded from: classes5.dex */
public final class C21425AMf implements InterfaceC22152Agc {
    public float A00;
    public C188138tl A01;
    public MigColorScheme A02;
    public AnonymousClass709 A03;
    public InterfaceC875945w A04;
    public InterfaceC22051Aen A05;
    public InterfaceC22290AjA A06;
    public AbstractC187958sr A07;
    public C168047ta A08;
    public AnonymousClass277 A09;
    public AnonymousClass277 A0A;
    public boolean A0B;
    public boolean A0C;

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C9NS c9ns;
        C1GB c1gbA0X;
        AbstractC187088rA abstractC187088rAA01;
        CharSequence charSequenceA18;
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A1P(c6ba, interfaceC21908AcS, list);
        C169417vu c169417vu = null;
        if (!this.A08.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C113955Wf c113955Wf = (C113955Wf) c131016Ek.A00;
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        Capabilities capabilities = c131016Ek.A01.A00;
        String str = c113955Wf.A0C;
        if (str.length() == 0) {
            c1gbA0X = null;
        } else {
            InterfaceC22051Aen interfaceC22051Aen = this.A05;
            if (interfaceC22051Aen == null && this.A0A == null && this.A09 == null) {
                C189688wc c189688wc = new C189688wc(c44101wk, new C189638wX());
                C189638wX c189638wX = c189688wc.A01;
                c189638wX.A01 = fbUserSessionA0G;
                BitSet bitSet = c189688wc.A02;
                bitSet.set(1);
                MigColorScheme migColorScheme = this.A02;
                c189638wX.A03 = migColorScheme;
                bitSet.set(0);
                AbstractC187958sr abstractC187958sr = this.A07;
                if (abstractC187958sr == null || (abstractC187088rAA01 = abstractC187958sr.A01(capabilities, c113955Wf)) == null) {
                    abstractC187088rAA01 = c113955Wf;
                }
                C130956Dz c130956DzA04 = AbstractC187088rA.A04(abstractC187088rAA01);
                if (c130956DzA04 == null || (charSequenceA18 = c130956DzA04.A00) == null) {
                    charSequenceA18 = AbstractC165607oQ.A18(c6ba, str);
                }
                c189638wX.A06 = charSequenceA18;
                bitSet.set(2);
                c189638wX.A02 = this.A01;
                c189638wX.A05 = c113955Wf;
                c189638wX.A00 = migColorScheme.B7S();
                bitSet.set(3);
                AbstractC165617oR.A1C(c189688wc, EnumC45451zD.A05);
                AbstractC93744aC.A1D(c189688wc, EnumC45451zD.A04);
                AbstractC88894Cm.A02(bitSet, c189688wc.A03);
                C18Q.A0O(c189688wc);
                c9ns = c189638wX;
            } else {
                int iB7S = this.A02.B7S();
                Integer numValueOf = interfaceC22051Aen != null ? Integer.valueOf(interfaceC22051Aen.AzN(c113955Wf)) : null;
                AnonymousClass277 anonymousClass277 = this.A0A;
                AnonymousClass277 anonymousClass2772 = this.A09;
                C9NS c9ns2 = new C9NS();
                c9ns2.A03 = str;
                c9ns2.A00 = iB7S;
                c9ns2.A04 = numValueOf;
                c9ns2.A02 = anonymousClass277;
                c9ns2.A01 = anonymousClass2772;
                c9ns2.A05 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c9ns = c9ns2;
            }
            C26u c26uA01 = C26D.A01(c44101wk, null, 0);
            if (!this.A0B) {
                c26uA01.A15(this.A06.AzL(context, c113955Wf));
            }
            c1gbA0X = AbstractC165607oQ.A0X(c26uA01, c9ns);
        }
        OnXmaRendered.A00(this.A04, c113955Wf);
        C26u c26uA012 = C26D.A01(c44101wk, null, 0);
        if (!this.A0C) {
            c26uA012.A1E(C01882._name_removed__res_0x7f190116);
        }
        if (!this.A0B) {
            if (c1gbA0X != null) {
                float[] fArrA00 = new C167377sO(context).A00(7);
                C29Y c29y = C29X.A02;
                c169417vu = new C169417vu(c1gbA0X, C61682qx.A00(null, C0RG.A0B, 0, Double.doubleToRawLongBits(this.A00)), fArrA00);
            }
            c1gbA0X = c169417vu;
        }
        return AbstractC165607oQ.A0X(c26uA012, c1gbA0X);
    }
}
