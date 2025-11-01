package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.1pL */
/* loaded from: classes2.dex */
public final class C40251pL extends C4LP {
    public MigColorScheme A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final Observer A08;

    public C40251pL() {
        super("EbInboxRestoreStatusBannerNotification");
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = (MigColorScheme) AbstractC272018e.A08(contextA00, null, 66203);
        this.A03 = C273518x.A00(66011);
        this.A02 = C273318u.A00(69401);
        Integer num = C0RG.A0C;
        this.A07 = AnonymousClass016.A00(num, new C2r6(this, 42));
        this.A04 = C273518x.A00(67219);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        C271918d c271918d = new C271918d(contextA002, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A01 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A08 = new C63522uB(this, 0);
        this.A06 = AnonymousClass016.A00(num, new C2r6(this, 41));
        this.A05 = AnonymousClass016.A00(num, new C2r6(this, 40));
    }

    public static final void A00(C40251pL c40251pL, boolean z) {
        if (z) {
            if (C18N.A1V(AbstractC62132rj.A03(), AnonymousClass223.A01(c40251pL.A04.A00), 36315726625253493L)) {
                ((C4LP) c40251pL).A00.A09(c40251pL);
                return;
            }
        }
        ((C4LP) c40251pL).A00.A05(c40251pL);
    }

    @Override // p000X.AnonymousClass482
    public View BNq(ViewGroup viewGroup) {
        C1GB c24992Boj;
        AnonymousClass223 anonymousClass223 = (AnonymousClass223) C273418w.A0D(this.A04);
        FbUserSession fbUserSession = this.A01;
        if (C18N.A1V(AbstractC62132rj.A03(), anonymousClass223.A06(), 36315726622369885L)) {
            c24992Boj = new C196249Mt(C273418w.A05(this.A03), (InterfaceC21951AdA) this.A05.getValue(), this.A00);
        } else {
            c24992Boj = new C24992Boj(fbUserSession, (E7Z) this.A06.getValue(), this.A00, ((C78603ky) C272118f.A01(82167)).A01(fbUserSession) ? 2132023816 : 2132023818);
        }
        return LithoView.A01(FbInjector.A00(), c24992Boj);
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void BwE(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        if (C24750yX.areEqual(this.A00, migColorScheme)) {
            return;
        }
        this.A00 = migColorScheme;
        if (super.A00.A08(this)) {
            C1BN.A0C();
            super.A00.A05(this);
            A00(this, true);
        }
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onPause() {
        C0K4 c0k4 = this.A07;
        C471925q c471925q = (C471925q) c0k4.getValue();
        ((C23K) c471925q.A08.A00.get()).A01(c471925q.A0A);
        C4EB c4eb = c471925q.A00;
        if (c4eb != null) {
            c4eb.DGl();
        }
        ((C471925q) c0k4.getValue()).A02.removeObserver(this.A08);
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onResume() {
        C0K4 c0k4 = this.A07;
        ((C471925q) c0k4.getValue()).A02();
        ((C471925q) c0k4.getValue()).A02.observeForever(this.A08);
    }
}
