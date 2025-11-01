package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import java.util.Map;

/* renamed from: X.MyE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48262MyE {
    public final C273418w A00 = AbstractC93734aB.A0d();

    public final void A00(FbUserSession fbUserSession, String str, String str2, String str3, Map map, int i, int i2, long j, boolean z) {
        int i3;
        String str4;
        C24750yX.A0G(str, 4);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(552)), 193);
        if (C0JZ.A00(c56332fOA0I)) {
            c56332fOA0I.A0B("promotion_id", Long.valueOf(j));
            c56332fOA0I.A0B("context_surface_id", C18N.A0l(i));
            int iHashCode = str.hashCode();
            if (iHashCode == -817598092) {
                str4 = "secondary";
            } else {
                if (iHashCode != -314765822) {
                    if (iHashCode == 1671672458) {
                        str4 = "dismiss";
                    }
                    throw AnonymousClass001.A0T("Cannot log unsupported action");
                }
                str4 = "primary";
            }
            if (str.equals(str4)) {
                c56332fOA0I.A0C("action_type", str4);
                c56332fOA0I.A0C("instance_log_data", str2);
                c56332fOA0I.A00.A6Z("extra_client_data", map);
                c56332fOA0I.Beo();
            }
            throw AnonymousClass001.A0T("Cannot log unsupported action");
        }
        if (z) {
            MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 65707);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new NsL(mailboxFutureImplA04, mailboxFeature, i, i2, 1, 0, j), false);
        }
        switch (str.hashCode()) {
            case -817598092:
                if (str.equals("secondary")) {
                    i3 = 2;
                    break;
                } else {
                    return;
                }
            case -314765822:
                if (str.equals("primary")) {
                    i3 = 1;
                    break;
                } else {
                    return;
                }
            case 120623625:
                if (str.equals("impression")) {
                    i3 = 0;
                    break;
                } else {
                    return;
                }
            case 1671672458:
                if (str.equals("dismiss")) {
                    i3 = 3;
                    break;
                } else {
                    return;
                }
            default:
                return;
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            MailboxFeature mailboxFeature2 = (MailboxFeature) C1C7.A02(null, fbUserSession, 65707);
            C0M4 c0m4 = this.A00.A00;
            long jA0F = C18P.A0F(c0m4);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
            C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new C28288DTi(mailboxFeature2, mailboxFutureImplA042, iIntValue, 1, j, jA0F), false);
            if (str3 != null) {
                PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", C18M.A00(122));
                C24750yX.A0C(privacyContextNewPrivacyContextNative);
                long jA0F2 = C18P.A0F(c0m4);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature2, 0);
                MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                if (interfaceExecutorC879147rA0P.CtE(new NsU(mailboxFeature2, privacyContextNewPrivacyContextNative, mailboxFutureImplA043, str3, iIntValue, 1, j, jA0F2))) {
                    return;
                }
                mailboxFutureImplA043.cancel(false);
            }
        }
    }
}
