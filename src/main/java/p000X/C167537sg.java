package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;

/* renamed from: X.7sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167537sg implements InterfaceC22130AgG {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final InterfaceC36410HRk A06;
    public final Context A07;
    public final C148706wT A08;
    public final HeterogeneousMap A09;

    public C167537sg(Context context, FbUserSession fbUserSession, C148706wT c148706wT, InterfaceC36410HRk interfaceC36410HRk, HeterogeneousMap heterogeneousMap) {
        C24750yX.A0G(context, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(interfaceC36410HRk, 4);
        C24750yX.A0G(heterogeneousMap, 5);
        this.A08 = c148706wT;
        this.A07 = context;
        this.A00 = fbUserSession;
        this.A06 = interfaceC36410HRk;
        this.A09 = heterogeneousMap;
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A03 = C273518x.A00(68564);
        this.A01 = C273318u.A01(context, 68563);
        this.A04 = C273318u.A01(context, 66038);
        this.A05 = C273518x.A00(147513);
    }

    @Override // p000X.InterfaceC22130AgG
    public void A7R(Capabilities capabilities, Reaction reaction, Long l, Long l2, String str) {
        C24750yX.A0G(str, 0);
        String strA00 = ((C105094wT) this.A04.A00.get()).A00(319);
        if (l != null) {
            InterfaceC36410HRk interfaceC36410HRk = this.A06;
            int iLongValue = (int) l.longValue();
            AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", iLongValue);
            Integer numValueOf = Integer.valueOf(iLongValue);
            FbUserSession fbUserSession = this.A00;
            AbstractC142176kw.A06(fbUserSession, numValueOf, true);
            AbstractC142176kw.A00(fbUserSession, iLongValue, this.A08.A00.A19());
            C02M.A05("FBNTextS2STracingHelper.maybeLogSdkApi", 717918656);
            try {
                FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, numValueOf);
                if (fBFOAMessagingSendToSentLoggerA00 != null) {
                    fBFOAMessagingSendToSentLoggerA00.onLogSDKApi("reactToMessageWithThreadIdentifier");
                }
                C02M.A00(1145450756);
                AbstractC142176kw.A03(fbUserSession, "MailboxSDKReactionsSendBinder", iLongValue);
            } catch (Throwable th) {
                C02M.A00(226053837);
                throw th;
            }
        }
        C877146l c877146l = (C877146l) this.A02.A00.get();
        String strA01 = ((C112785Qg) this.A03.A00.get()).A01(this.A08.A00);
        String str2 = reaction.A01;
        Long lValueOf = Long.valueOf(reaction.A00.intValue());
        Long lValueOf2 = Long.valueOf(l2 != null ? l2.longValue() : -1L);
        Integer numValueOf2 = l != null ? Integer.valueOf((int) l.longValue()) : null;
        this.A01.A00.get();
        LoggingOption loggingOptionA00 = C112735Qb.A00(null, null, 319, l, numValueOf2, strA00, null, null);
        this.A05.A00.get();
        c877146l.A01(loggingOptionA00, lValueOf, lValueOf2, Long.valueOf(Long.parseLong(((FbUserSessionImpl) this.A00).A00)), strA01, str2, str).addResultCallback(new C8t1(this, l, strA00, 2));
    }

    @Override // p000X.InterfaceC22130AgG
    public void CpV(Capabilities capabilities, Long l, String str, String str2) {
        C24750yX.A0G(str, 0);
        String strA00 = ((C105094wT) C273418w.A0D(this.A04)).A00(319);
        C877146l c877146l = (C877146l) C273418w.A0D(this.A02);
        String strA01 = ((C112785Qg) C273418w.A0D(this.A03)).A01(this.A08.A00);
        C273418w.A0G(this.A01);
        LoggingOption loggingOptionA01 = C112735Qb.A01(null, 319, null, strA00, null, null);
        C273418w.A0G(this.A05);
        c877146l.A01(loggingOptionA01, null, -1, C18O.A0c(((FbUserSessionImpl) this.A00).A00), strA01, null, str).addResultCallback(new C64692wR(strA00, this, 1));
    }
}
