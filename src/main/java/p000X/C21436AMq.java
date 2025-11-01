package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.aibot.psi.event.OnOptInRenderedEvent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21436AMq implements InterfaceC22152Agc {
    public final MigColorScheme A00;
    public final AnonymousClass709 A01;
    public final InterfaceC875945w A02;
    public final AK2 A03;

    @NeverInline
    public C21436AMq(MigColorScheme migColorScheme, InterfaceC875945w interfaceC875945w) {
        C18P.A1I(migColorScheme, interfaceC875945w);
        this.A00 = migColorScheme;
        this.A02 = interfaceC875945w;
        this.A01 = AnonymousClass709.A0S;
        this.A03 = new AK2();
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0H(c44101wk, 0, interfaceC21908AcS);
        if (this.A03.BZY(interfaceC21908AcS, i)) {
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            C170347xR c170347xR = (C170347xR) c131016Ek.A01.A01.A00(C170347xR.A03);
            if (c170347xR != null) {
                String str = c170347xR.A02;
                String strA07 = C6EI.A07(c131016Ek.A00);
                if (strA07 == null) {
                    strA07 = "";
                }
                BTO bto = c170347xR.A01;
                long j = c170347xR.A00;
                FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c44101wk);
                String strA0P = c44101wk.A0P(2132031163);
                String strA0P2 = c44101wk.A0P(2132031164);
                String strA0P3 = c44101wk.A0P(2132031162);
                String str2 = strA07;
                AnonymousClass834 anonymousClass834 = new AnonymousClass834(null, C6GG.A03, null, new C21264AEt(bto, this, str, strA0P2, strA0P, str2, 1, j), strA0P2, null, null, true);
                AnonymousClass834 anonymousClass834A01 = AnonymousClass833.A01(new C21264AEt(bto, this, str, strA0P3, strA0P, str2, 0, j), strA0P3);
                InterfaceC875945w interfaceC875945w = this.A02;
                OnOptInRenderedEvent onOptInRenderedEvent = new OnOptInRenderedEvent();
                onOptInRenderedEvent.A00 = strA07;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC875945w.Cjl(onOptInRenderedEvent);
                AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c44101wk);
                MigColorScheme migColorScheme = this.A00;
                anonymousClass837A05.A2R(migColorScheme);
                Capabilities capabilities = Capabilities.A02;
                String strA0P4 = c44101wk.A0P(2132031163);
                int iB7S = migColorScheme.B7S();
                C169367vp c169367vp = new C169367vp(fbUserSessionA09, C6BA.A01, null, null, capabilities, null, null, null, null, false, false, null, null, null, Integer.valueOf(C01882._name_removed__res_0x7f190031), null, null, strA0P4, iB7S, Integer.MAX_VALUE, true, true, false, false, false, false, false);
                AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
                anonymousClass835.A0B = c169367vp.makeShallowCopy();
                anonymousClass835.A0V = AbstractC16250gj.A1H(anonymousClass834A01, anonymousClass834);
                return anonymousClass837A05.A2N();
            }
        }
        return null;
    }
}
