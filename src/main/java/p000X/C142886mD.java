package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6mD */
/* loaded from: classes4.dex */
public final class C142886mD {
    public static final String A07 = C142886mD.class.getName();
    public final C1Ae A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06 = C273518x.A00(16424);

    public C142886mD(C1Ae c1Ae) {
        this.A00 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 98755);
        this.A05 = C273318u.A03(interfaceC76673fl, 67134);
        this.A03 = C273318u.A03(interfaceC76673fl, 100150);
        this.A04 = C273318u.A03(interfaceC76673fl, 100086);
        this.A02 = C273518x.A00(68360);
    }

    public static final void A00(FbUserSession fbUserSession, ThreadKey threadKey, C142886mD c142886mD, String str) {
        MailboxFeature mailboxFeature;
        long j;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        C1070751e c1070751eA07;
        int iA02;
        int i;
        if (AbstractC93744aC.A1V(C0RG.A00, str)) {
            mailboxFeature = (MailboxFeature) AbstractC29061Hl.A05(c142886mD.A00.A00.A00, fbUserSession, 65700);
            j = threadKey.A01;
            z = false;
            interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
            iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientBottomSheetDismissLocationWarnings");
            i = 3;
        } else {
            if (AbstractC93744aC.A1V(C0RG.A0j, str)) {
                ((C34417GQj) AbstractC29061Hl.A05(c142886mD.A00.A00.A00, fbUserSession, 99643)).A03(FOB.SCAM_DETECTED_BANNER, threadKey);
                C27248CrM c27248CrM = new C27248CrM(fbUserSession);
                long j2 = threadKey.A01;
                ECa eCa = new ECa(c142886mD, 28);
                CB5 cb5 = c27248CrM.A01;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = cb5.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm2, new Rz1(mailboxFutureImplA04, cb5, 20, j2), false);
                mailboxFutureImplA04.addResultCallback(new C187358rd((Function1) eCa, 28));
            }
            mailboxFeature = (MailboxFeature) AbstractC29061Hl.A05(c142886mD.A00.A00.A00, fbUserSession, 65700);
            j = threadKey.A01;
            z = false;
            interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
            iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientThreadBannerDismissProactiveWarnings");
            i = 2;
        }
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59008Tgf(iA02, i, j, c1070751eA07, mailboxFeature), z), iA02);
    }

    public static final void A01(FbUserSession fbUserSession, C142886mD c142886mD, C168537uO c168537uO) {
        if (!c142886mD.A03(fbUserSession)) {
            A02(fbUserSession, c142886mD, c168537uO, null, null);
            return;
        }
        C37781kC c37781kC = (C37781kC) AbstractC29061Hl.A05(c142886mD.A00.A00.A00, fbUserSession, 65700);
        long j = c168537uO.A01.A01;
        long j2 = c168537uO.A00;
        C188448uV c188448uV = new C188448uV(1, fbUserSession, c142886mD, c168537uO);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runTamClientShouldShowLocationWarningBottomSheet", "direct_db_procedures");
        c1070751e.A00 = iA00;
        c1070751e.D4A(c188448uV);
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new S0L(c1070751e, c37781kC, iA00, 2, j, j2));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }

    public static final void A02(FbUserSession fbUserSession, C142886mD c142886mD, C168537uO c168537uO, Boolean bool, String str) {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(711925119663867L));
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        C140196hD c140196hD = (C140196hD) AbstractC29061Hl.A05(c142886mD.A00.A00.A00, fbUserSession, 66686);
        long j = c168537uO.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c140196hD.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C168647uZ(mailboxFutureImpl, privacyContextNewPrivacyContextNative, c140196hD, bool, str, j))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    private final boolean A03(FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A02.A00;
        c0m4.get();
        if (!C118595iC.A00(fbUserSession)) {
            c0m4.get();
            InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(fbUserSession, 0);
            C1DO c1do = C1DO.A0A;
            if (!C18N.A1V(c1do, interfaceC90164IoA0B, 36324642956400418L) && !C18N.A1V(c1do, C1CO.A09(c0m4), 36324642956269344L)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean A04(String str) {
        return AbstractC93744aC.A1V(C0RG.A00, str) || AbstractC93744aC.A1V(C0RG.A01, str) || AbstractC93744aC.A1V(C0RG.A0C, str) || AbstractC93744aC.A1V(C0RG.A0Y, str) || AbstractC93744aC.A1V(C0RG.A0N, str);
    }

    @NeverInline
    public final void A05(Context context, FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c62082rd, context, threadKey);
        ((CBQ) AbstractC93754aD.A0m(this.A00, fbUserSession, 69073)).A00(new Gx9(0, context, fbUserSession, c62082rd, threadKey, this), threadKey.A01);
    }

    public final void A06(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0I(fbUserSession, threadKey);
        C273418w.A0G(this.A05);
        if (!C18N.A1X(C1CO.A0A(fbUserSession), 36315060885398957L)) {
            if (!C18N.A1V(C1DO.A0A, C273418w.A09(this.A02), 36324256409343442L) && !A03(fbUserSession)) {
                A00(fbUserSession, threadKey, this, null);
                return;
            }
        }
        C24750yX.A0F(((CBQ) AbstractC93754aD.A0m(this.A00, fbUserSession, 69073)).A00(new EGD(7, fbUserSession, threadKey, this), threadKey.A01));
    }
}
