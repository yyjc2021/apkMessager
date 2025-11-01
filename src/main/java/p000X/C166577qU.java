package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.7qU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166577qU {
    public InterfaceC880948m A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06 = C273318u.A00(99692);
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C7rN A0B;

    public C166577qU(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A02 = fbUserSession;
        C273318u.A00(66607).get();
        this.A0B = new C7rN(fbUserSession, context);
        this.A0A = C273318u.A00(67013);
        this.A09 = C273318u.A00(67012);
        this.A08 = C273318u.A00(67011);
        this.A07 = C273318u.A00(68551);
        this.A05 = C273318u.A00(67010);
        this.A04 = C273318u.A00(66606);
        this.A03 = C273318u.A00(99693);
    }

    public final void A00(EnumC32507FNb enumC32507FNb, C186298pl c186298pl, Long l, String str, String str2, String str3, int i, long j, long j2) {
        AbstractC93764aE.A0j(0, str, str2, str3);
        C7rN c7rN = this.A0B;
        C02M.A05("SafetyInterventionsPersistence.markSafetyInterventionAsSeenForThread", 1212952241);
        try {
            C140216hF c140216hF = (C140216hF) C273418w.A0D(c7rN.A00);
            Long lValueOf = Long.valueOf(c186298pl.A00);
            Long l2 = (Long) c186298pl.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c140216hF.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new NsF(c140216hF, mailboxFutureImplA04, l2, lValueOf, str, 1), false);
            mailboxFutureImplA04.addResultCallback(new C190828ye(c186298pl, c7rN, str2, str3, i));
            C02M.A00(-2070999650);
            C7s6 c7s6 = (C7s6) C273418w.A0D(this.A07);
            String strValueOf = String.valueOf(j);
            String strValueOf2 = String.valueOf(l);
            C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c7s6.A00), C18M.A00(2095)), 207);
            if (C0JZ.A00(c56332fO)) {
                c56332fO.A0C("client_evaluation_ts", strValueOf);
                c56332fO.A0C("expiration_ts", strValueOf2);
                c56332fO.A0C("client_session_id", str2);
                c56332fO.A0B("graphql_ttl_min", Long.valueOf(j2));
                c56332fO.A0B("other_user_id", lValueOf);
                c56332fO.A0C("safety_intervention_type", str);
                c56332fO.A0C("server_evaluation_id", str3);
                c56332fO.A08(enumC32507FNb, "safety_intervention_impression_trigger_action");
                C7s6.A01(c56332fO, l2, i);
            }
            C273418w.A0G(this.A08);
            C210229zX.A00(this.A02, c186298pl, C0RG.A00, str);
        } catch (Throwable th) {
            C02M.A00(97161162);
            throw th;
        }
    }
}
