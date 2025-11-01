package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AN3 implements InterfaceC22152Agc {
    public final AnonymousClass709 A00;
    public final InterfaceC22290AjA A01;
    public final InterfaceC22151Agb A02;
    public final JX1 A03;
    public final InterfaceC147926v3 A04;
    public final boolean A05;
    public final AK1 A06;

    @NeverInline
    public AN3(InterfaceC22290AjA interfaceC22290AjA, InterfaceC22151Agb interfaceC22151Agb, JX1 jx1, InterfaceC147926v3 interfaceC147926v3, boolean z) {
        C18Q.A0W(jx1, interfaceC22290AjA, interfaceC147926v3);
        this.A03 = jx1;
        this.A01 = interfaceC22290AjA;
        this.A04 = interfaceC147926v3;
        this.A02 = interfaceC22151Agb;
        this.A05 = z;
        this.A00 = AnonymousClass709.A0M;
        this.A06 = new AK1();
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A11(1, c6ba, interfaceC21908AcS, list);
        if (this.A06.BZY(interfaceC21908AcS, i)) {
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            C5WZ c5wz = (C5WZ) c131016Ek.A00;
            C6ER c6er = c131016Ek.A01.A02;
            ImmutableList immutableList = c5wz.A01;
            if (immutableList.size() > 1) {
                String strA03 = c5wz.A0A;
                if (strA03 == null || strA03.length() <= 0) {
                    strA03 = C24750yX.A03(immutableList);
                }
                Context context = c44101wk.A0C;
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
                JX1 jx1 = this.A03;
                InterfaceC147926v3 interfaceC147926v3 = this.A04;
                InterfaceC22290AjA interfaceC22290AjA = this.A01;
                int iB5N = interfaceC22290AjA.B5N();
                int iBHC = interfaceC22290AjA.BHC(context);
                int iB5R = interfaceC22290AjA.B5R(context);
                int iBMQ = interfaceC22290AjA.BMQ(context, c5wz);
                InterfaceC22151Agb interfaceC22151Agb = this.A02;
                boolean z = this.A05;
                C24750yX.A0G(fbUserSessionA0G, 1);
                C9MV c9mv = new C9MV();
                c9mv.A04 = fbUserSessionA0G;
                c9mv.A07 = c5wz;
                c9mv.A0B = interfaceC147926v3;
                c9mv.A06 = c6er;
                c9mv.A05 = c6ba;
                c9mv.A00 = iB5N;
                c9mv.A09 = interfaceC22151Agb;
                c9mv.A0A = jx1;
                c9mv.A03 = iBMQ;
                c9mv.A02 = iB5R;
                c9mv.A01 = iBHC;
                c9mv.A0C = true;
                c9mv.A08 = interfaceC21908AcS;
                c9mv.A0D = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC138016dJ.A01(c9mv, strA03);
                return c9mv;
            }
        }
        return null;
    }
}
