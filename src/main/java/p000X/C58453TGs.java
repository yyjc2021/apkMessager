package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.nativepagereply.plugins.highmessagespersecond.quickpromotion.HMPSQuickPromotionBanner;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: X.TGs */
/* loaded from: classes11.dex */
public final class C58453TGs {
    public Context A00;
    public FbUserSession A01;
    public FbUserSession A02;
    public C19p A03;
    public ViewerContext A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C40431pd A0G;
    public C33839Fwh A0H;
    public C28051Cd A0I;
    public Integer A0J;
    public Set A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    /* JADX WARN: Removed duplicated region for block: B:22:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(final C58453TGs c58453TGs, Integer num) {
        boolean z;
        if (c58453TGs.A0M || num == C0RG.A01) {
            z = true;
        } else {
            z = false;
            if (num == C0RG.A0C) {
            }
        }
        c58453TGs.A0M = z;
        ((C40851JVd) C273418w.A0D(c58453TGs.A0D)).A00 = num == C0RG.A01;
        c58453TGs.A0J = num;
        C273418w.A0E(c58453TGs.A0F).execute(new Runnable() { // from class: X.3Wb
            public static final String __redex_internal_original_name = "HMPSController$broadcastHmpsStateToListener$1";

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = this.A00.A0K.iterator();
                while (it.hasNext()) {
                    HMPSQuickPromotionBanner.A00(((C69523Gd) it.next()).A00);
                }
            }
        });
    }

    public Integer A01() {
        C273418w.A0G(this.A09);
        return AnonymousClass235.A00(this.A01) ? this.A0J : C0RG.A00;
    }

    public final void A02(boolean z) throws NumberFormatException {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A0B);
        long j = Long.parseLong(((FbUserSessionImpl) this.A01).A00);
        PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(this.A0E)).A00("367103207806489");
        C58992TgP c58992TgP = new C58992TgP(1, this, z);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c58992TgP);
        if (interfaceExecutorC879147rARm.CtE(new C59113TiQ(1, j, mailboxFeatureA0Z, privacyContextA00, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(boolean z, boolean z2) {
        Integer num;
        Integer num2;
        Integer num3;
        if (z2) {
            C205829pb c205829pb = (C205829pb) C273418w.A0D(this.A0A);
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C273418w.A0D(c205829pb.A00);
            if (z) {
                C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "messenger_business_high_messages_per_second_update_status_turn_on");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(AbstractC76793hO.A00(30), C18M.A00(72));
                    C62112rg.A03(new S9O(), c62112rgA0A, fbUserSession);
                }
                num3 = this.A0J;
                num2 = C0RG.A01;
                if (num3 == num2) {
                    return;
                }
            } else {
                C62112rg c62112rgA0A2 = C18O.A0A(interfaceC12540aG, C18M.A00(1656));
                if (c62112rgA0A2.isSampled()) {
                    c62112rgA0A2.A7f(AbstractC76793hO.A00(30), C18M.A00(72));
                    C62112rg.A03(new S9N(), c62112rgA0A2, fbUserSession);
                }
                num = this.A0J;
                num2 = C0RG.A00;
                if (num != num2) {
                    return;
                }
                if (num == C0RG.A01) {
                    C18N.A1I(C273418w.A0A(this.A08), this.A0I, true);
                    A00(this, C0RG.A0C);
                }
            }
        } else if (z) {
            num3 = this.A0J;
            num2 = C0RG.A01;
            if (num3 == num2) {
            }
        } else {
            num = this.A0J;
            num2 = C0RG.A00;
            if (num != num2) {
            }
        }
        A00(this, num2);
        if (this.A0J == C0RG.A00 && ((FbSharedPreferences) C273418w.A0D(this.A08)).Ac7(this.A0I, false) && !this.A0N) {
            this.A0N = true;
            C273418w.A0G(this.A07);
            if (!C18P.A1O()) {
                ((ExecutorService) C273418w.A0D(this.A06)).submit(new RunnableC35981HAb(this));
                return;
            }
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A0B);
            C56244Ryt c56244Ryt = new C56244Ryt(this, 18);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c56244Ryt);
            if (interfaceExecutorC879147rA0P.CtE(new C56232Ryg(mailboxFeatureA0Z, mailboxFutureImplA06, 5))) {
                return;
            }
            mailboxFutureImplA06.cancel(false);
        }
    }
}
