package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.EDt */
/* loaded from: classes7.dex */
public final class C30222EDt implements EBY {
    public static final String __redex_internal_original_name = "ContactsTabActiveNowLoaderCoordinator";
    public C30217EDn A01;
    public ListenableFuture A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A0A;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final InterfaceC36340HOp A0F;
    public final C273418w A09 = C273518x.A00(65608);
    public final C273418w A08 = C273318u.A00(68418);
    public final C273418w A07 = C273518x.A00(68619);
    public final C273418w A0B = ECG.A0L();
    public final C30228EDz A0G = new C30228EDz(this, 0);
    public final HOJ A0H = new C30226EDx(this, 0);
    public boolean A02 = true;
    public EDU A00 = new EDU(new EDV());
    public final C30227EDy A0I = new C30227EDy(this, 0);

    public C30222EDt(Context context, FbUserSession fbUserSession, InterfaceC36340HOp interfaceC36340HOp) {
        this.A0F = interfaceC36340HOp;
        this.A04 = context;
        this.A05 = fbUserSession;
        this.A06 = C273318u.A01(context, 98341);
        this.A0E = C273318u.A01(context, 67046);
        this.A0C = C273318u.A01(context, 99830);
        this.A0D = C273318u.A01(context, 99831);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 82454);
    }

    public static final void A00(C30222EDt c30222EDt) {
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c30222EDt.A08);
        if (C35791gc.A04(c30222EDt.A05)) {
            EEJ eej = new EEJ(c30222EDt);
            if (!C18N.A1V(C1DO.A0A, C1CO.A04(c0m4A0I), 72340576551114251L)) {
                eej.run();
                return;
            }
            C1IT c1it = (C1IT) C272118f.A01(67028);
            C1I7 c1i7A0M = C18P.A0M();
            c1i7A0M.A01 = eej;
            c1i7A0M.A03("NotesFetch");
            c1i7A0M.A02(ServerW3CShippingAddressConstants.DEFAULT);
            c30222EDt.A03 = c1it.A03(c1i7A0M.A01(), "None");
        }
    }

    public static final void A01(C30222EDt c30222EDt, EDU edu) {
        if (!AbstractC22360AkL.A1W(c30222EDt.A09.A00)) {
            EDV edv = new EDV(edu);
            edv.A02 = EnumC32435FKc.A04;
            EDV.A00(edv, "activeNowLoaderState");
            edv.A06 = EDS.A03;
            edu = EDU.A00(edv, "currentlyAndRecentlyActiveEntities");
        }
        c30222EDt.A00 = edu;
        c30222EDt.A0F.CQY(edu);
    }

    @NeverInline
    public static final void A02(C30222EDt c30222EDt, List list) {
        EDV edv = new EDV(c30222EDt.A00);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((NoteWithUserInfo) it.next()).A00);
        }
        edv.A0C = arrayListA1R;
        EDU.A01(c30222EDt, edv, "notes");
    }

    @Override // p000X.EBY
    public void Bym() {
    }

    @Override // p000X.EBY
    public void init() {
        ((C48Q) C273418w.A0D(this.A06)).A01 = new EXl(this, 1);
        AbstractC272018e.A05(98536);
        C30217EDn c30217EDn = new C30217EDn(this.A05, this.A04);
        this.A01 = c30217EDn;
        c30217EDn.A02 = new EE9(this);
        ((EE3) C273418w.A0D(this.A0C)).A00 = new C34993Gil(this, 3);
        ((EE2) C273418w.A0D(this.A0D)).A00 = new EEA(this);
        if (C18N.A1X(C273418w.A09(this.A07), 36321988666477030L)) {
            ((CXT) C273418w.A0D(this.A0A)).A05 = new G7k(this);
        }
    }

    @Override // p000X.EBY
    public void start() {
        C30217EDn c30217EDn;
        C0M4 c0m4 = this.A09.A00;
        ((C46M) c0m4.get()).A64(this);
        ((C46M) c0m4.get()).A7L(this.A0G);
        ((C48Q) C273418w.A0D(this.A06)).DCN(C18N.A0g());
        C273418w.A0G(this.A08);
        FbUserSession fbUserSession = this.A05;
        if (C35791gc.A04(fbUserSession)) {
            ((EB7) AbstractC29061Hl.A06(fbUserSession, 65623)).CmL(this.A0H);
        }
        A00(this);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A0B);
        boolean zA00 = C31351Sk.A00();
        c0m4A0I.get();
        if ((C31351Sk.A03(fbUserSession) || zA00) && (c30217EDn = this.A01) != null) {
            c0m4A0I.get();
            C1BN.A09();
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            c30217EDn.A04((zA00 ? C18N.A08(interfaceC90164IoA08, 36600083504174285L) : C18N.A08(interfaceC90164IoA08, 36597407741382469L)) + 1, zA00);
        }
        boolean zA1N = AnonymousClass001.A1N(AbstractC50342Jp.A01(fbUserSession) ? 1 : 0);
        boolean zA1N2 = AnonymousClass001.A1N(C18N.A1X(C1CO.A08(), 36319269952568488L) ? 1 : 0);
        if (zA1N) {
            ((EE3) C273418w.A0D(this.A0C)).A02(fbUserSession, 1 - C0RG.A01.intValue() != 0 ? 3 : 1, ((int) AbstractC50342Jp.A00(fbUserSession)) + 1, C18N.A08(C1CO.A08(), 36600744929990185L), false, true, false);
        }
        if (zA1N2) {
            ((EE2) C273418w.A0D(this.A0D)).A02(fbUserSession, AbstractC50342Jp.A00(fbUserSession) + 1, !this.A02);
            this.A02 = false;
        }
        if (C18N.A1X(C273418w.A09(this.A07), 36321988666477030L)) {
            ((CXT) C273418w.A0D(this.A0A)).A00();
        }
        ((AnonymousClass266) C273418w.A0D(this.A0E)).A01(fbUserSession, this.A0I);
    }

    @Override // p000X.EBY
    public void stop() {
        C0M4 c0m4 = this.A09.A00;
        ((C46M) c0m4.get()).CpP(this.A0G);
        ((C46M) c0m4.get()).Col(this);
        ((C48Q) C273418w.A0D(this.A06)).AEA();
        C273418w.A0G(this.A08);
        FbUserSession fbUserSession = this.A05;
        if (C35791gc.A04(fbUserSession)) {
            ((EB7) AbstractC29061Hl.A06(fbUserSession, 65623)).DGu(this.A0H);
        }
        AbstractC22356AkH.A1W(this.A03);
        this.A03 = null;
        C30217EDn c30217EDn = this.A01;
        if (c30217EDn != null) {
            c30217EDn.A03();
        }
        ((EE3) C273418w.A0D(this.A0C)).A01(fbUserSession);
        ((EE2) C273418w.A0D(this.A0D)).A01(fbUserSession);
        ((AnonymousClass266) C273418w.A0D(this.A0E)).A00();
    }
}
