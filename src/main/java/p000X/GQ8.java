package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class GQ8 {
    public InterfaceC76223ei A00;
    public final C273418w A01 = AbstractC165607oQ.A0J();

    public static final void A00(FbUserSession fbUserSession, HMs hMs, EnumC113315Th enumC113315Th, String str, String str2, String str3, long j, boolean z, boolean z2) {
        Object[] objArr;
        String str4;
        C24750yX.A0G(fbUserSession, 0);
        C271918d c271918dA00 = C271918d.A00(83143);
        HashMap mapA0w = AnonymousClass001.A0w();
        if (z) {
            mapA0w.put("MCAMailboxSDKReportingOptionsInteropThreadPkKey", Long.valueOf(j));
        }
        long jLongValue = 0;
        if (!z || z2) {
            try {
                Number number = (Number) ((C27414Cue) c271918dA00.get()).A00(fbUserSession, j).get();
                if (number != null) {
                    jLongValue = number.longValue();
                }
            } catch (InterruptedException e) {
                objArr = new Object[]{e};
                str4 = "Thread interrupted while fetching thread key ID";
                AbstractC19000nL.A04("MsysReportHelper", str4, objArr);
                return;
            } catch (ExecutionException e2) {
                objArr = new Object[]{e2};
                str4 = "Failed to fetch thread key ID";
                AbstractC19000nL.A04("MsysReportHelper", str4, objArr);
                return;
            }
        }
        C46265LvH c46265LvH = new C46265LvH(AbstractC22359AkK.A0l(fbUserSession));
        mapA0w.put("MCAMailboxSDKReportingOptionsSupportsScreenQueryKey", true);
        int iOrdinal = enumC113315Th.ordinal();
        int i = 2;
        if (iOrdinal != 12) {
            i = 4;
            if (iOrdinal != 25) {
                i = 3;
                if (iOrdinal != 1) {
                    if (iOrdinal != 27) {
                        i = 8;
                        if (iOrdinal != 28) {
                            i = 1;
                        }
                    } else {
                        i = 6;
                    }
                }
            }
        }
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46265LvH, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35657Gxg(mailboxFutureImplA04, c46265LvH, str3, str, str2, mapA0w, i, jLongValue), false);
        ECr.A01(mailboxFutureImplA04, hMs, 34);
    }

    public static final void A01(FbUserSession fbUserSession, HP6 hp6, String str, String str2, List list) {
        C24750yX.A0G(fbUserSession, 0);
        C46265LvH c46265LvH = new C46265LvH(AbstractC22359AkK.A0l(fbUserSession));
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46265LvH, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new GxI(c46265LvH, mailboxFutureImplA04, list, str, str2, 6), false);
        ECr.A01(mailboxFutureImplA04, hp6, 36);
    }

    public final void A02(FbUserSession fbUserSession, MailboxCallback mailboxCallback, MailboxCallback mailboxCallback2, ImmutableList immutableList, Long l, String str, String str2, int i, long j, long j2) {
        C24750yX.A0G(immutableList, 5);
        C35625Gwa c35625Gwa = new C35625Gwa(fbUserSession, this, mailboxCallback2, str, j2);
        this.A00 = c35625Gwa;
        ((C23K) C1C7.A05(fbUserSession, 66145)).A00(c35625Gwa);
        F7s f7s = (F7s) C1C7.A05(fbUserSession, 100148);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7s.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59083Thw(mailboxFutureImplA04, f7s, l, immutableList, str, str2, i, j, j2), false);
        mailboxFutureImplA04.Cwv(C273418w.A0E(this.A01)).D4A(mailboxCallback);
    }
}
