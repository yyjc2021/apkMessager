package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.8t8 */
/* loaded from: classes5.dex */
public final class C8t8 implements InterfaceC22152Agc {
    public final C273418w A00;
    public final C4H5 A01;
    public final AnonymousClass709 A02;
    public final boolean A03;
    public final ThreadKey A04;
    public final MigColorScheme A05;
    public final InterfaceC22258Aie A06;
    public final GBm A07;
    public final C137926d9 A08;
    public final InterfaceC875945w A09;
    public final C207499t2 A0A;
    public final InterfaceC22136AgM A0B;
    public final AnonymousClass713 A0C;
    public final InterfaceC22290AjA A0D;
    public final InterfaceC90084Ig A0E;
    public final boolean A0F;
    public final boolean A0G;

    public C8t8(ThreadKey threadKey, MigColorScheme migColorScheme, InterfaceC22258Aie interfaceC22258Aie, GBm gBm, C137926d9 c137926d9, C4H5 c4h5, InterfaceC875945w interfaceC875945w, C207499t2 c207499t2, InterfaceC22136AgM interfaceC22136AgM, AnonymousClass713 anonymousClass713, InterfaceC22290AjA interfaceC22290AjA, InterfaceC90084Ig interfaceC90084Ig, boolean z, boolean z2, boolean z3) {
        C18P.A1I(migColorScheme, interfaceC90084Ig);
        C18O.A1P(interfaceC22290AjA, 5, interfaceC875945w);
        C24750yX.A0G(gBm, 11);
        this.A05 = migColorScheme;
        this.A0E = interfaceC90084Ig;
        this.A06 = interfaceC22258Aie;
        this.A08 = c137926d9;
        this.A0D = interfaceC22290AjA;
        this.A04 = threadKey;
        this.A09 = interfaceC875945w;
        this.A01 = c4h5;
        this.A0B = interfaceC22136AgM;
        this.A0C = anonymousClass713;
        this.A07 = gBm;
        this.A03 = z;
        this.A0A = c207499t2;
        this.A0G = z2;
        this.A0F = z3;
        this.A02 = AnonymousClass709.A04;
        this.A00 = C273518x.A00(68502);
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) throws Resources.NotFoundException {
        int i2;
        String strA0u;
        C9IS c9is;
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, c6ba);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(list, 4);
        AbstractC187088rA abstractC187088rAA0w = AbstractC165607oQ.A0w(interfaceC21908AcS);
        C187118rD c187118rDA00 = C187118rD.A00(this, 15);
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        HTD htd = (HTD) C272118f.A01(67301);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        if (C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA0G, 0), 72343488536455148L)) {
            int iA07 = htd.A07();
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190055);
            i2 = C01882._name_removed__res_0x7f190056;
            if (iA07 > dimensionPixelSize) {
                i2 = C01882._name_removed__res_0x7f190054;
            }
        } else {
            i2 = C01882._name_removed__res_0x7f190053;
        }
        C8AH c8ah = new C8AH(c44101wk, new C8AG());
        C8AG c8ag = c8ah.A01;
        c8ag.A02 = fbUserSessionA0G;
        BitSet bitSet = c8ah.A02;
        bitSet.set(3);
        c8ah.A1B(zA0Q ? 1 : 0);
        boolean z = abstractC187088rAA0w.A0F;
        if (z) {
            strA0u = c44101wk.A0P(2132032900);
        } else {
            C5W0 c5w0 = abstractC187088rAA0w.A05;
            String str = c5w0.A0A;
            if (str == null) {
                str = c5w0.A07;
                C24750yX.A0C(str);
            }
            strA0u = AbstractC165617oR.A0u(c44101wk, str, 2132031447);
        }
        c8ah.A2L(strA0u);
        c8ah.A1K(i2);
        boolean zA1X = C18N.A1X(C1CO.A04(c0m4A0I), 72343488536455148L);
        int i3 = C01882._name_removed__res_0x7f19004e;
        if (zA1X) {
            i3 = 2132344848;
        }
        c8ah.A1A(i3);
        c8ag.A0C = interfaceC21908AcS;
        bitSet.set(8);
        c8ag.A0H = zA0Q;
        bitSet.set(5);
        c8ag.A04 = c6ba;
        AnonymousClass713 anonymousClass713 = this.A0C;
        c8ag.A0G = anonymousClass713 != null ? anonymousClass713.A02(abstractC187088rAA0w) : false;
        InterfaceC22290AjA interfaceC22290AjA = this.A0D;
        c8ag.A00 = interfaceC22290AjA.AzL(context, abstractC187088rAA0w);
        c8ag.A01 = interfaceC22290AjA.BIY(context, abstractC187088rAA0w);
        c8ag.A0B = this.A0B;
        c8ag.A0I = zA0Q;
        bitSet.set(11);
        c8ag.A06 = this.A06;
        c8ag.A08 = this.A08;
        bitSet.set(0);
        c8ag.A07 = this.A07;
        bitSet.set(9);
        c8ah.A2H(zA0Q);
        c8ag.A0D = abstractC187088rAA0w.A0A;
        bitSet.set(6);
        c8ag.A0E = c187118rDA00;
        bitSet.set(7);
        c8ag.A0A = this.A0A;
        InterfaceC875945w interfaceC875945w = this.A09;
        c8ag.A09 = interfaceC875945w;
        bitSet.set(2);
        MigColorScheme migColorScheme = this.A05;
        c8ag.A05 = migColorScheme;
        bitSet.set(zA0Q ? 1 : 0);
        c8ag.A0F = z;
        bitSet.set(4);
        ThreadKey threadKey = this.A04;
        c8ag.A03 = threadKey;
        bitSet.set(10);
        AbstractC165627oS.A1F(c8ah, bitSet, c8ah.A03, 12);
        if (!this.A0G || (c9is = (C9IS) abstractC187088rAA0w.B09(C130126Al.A00)) == null) {
            return c8ag;
        }
        return new C196519Nu(fbUserSessionA0G, c8ag, threadKey, migColorScheme, this.A01, interfaceC875945w, abstractC187088rAA0w, interfaceC21908AcS, interfaceC22290AjA, this.A0E, (Integer) c9is.A00, c9is.A01, this.A0F, ((C139236fY) AbstractC272018e.A05(69095)).A00());
    }
}
