package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.threadview.events.OnNewLoaderResult;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;

/* renamed from: X.6jr */
/* loaded from: classes4.dex */
public final class C141586jr implements InterfaceC30531Og {
    public boolean A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public C141586jr(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        Integer num;
        String strA00;
        ThreadParticipant threadParticipantA02;
        Integer num2;
        C56332fO c56332fO;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode != -1991585123) {
            if (iHashCode != -1976370007) {
                if (iHashCode == 1956440992 && str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    C1722382p c1722382p = (C1722382p) C272118f.A01(68486);
                    C1722382p.A00(c1722382p).markerAnnotate(421072671, "action", "closed_with_null_crs");
                    C1722382p.A00(c1722382p).markerEnd(421072671, (short) 4);
                    ((C1722382p) C272118f.A01(68486)).A01(C0RG.A0Y);
                    return;
                }
            } else if (str.equals("com.facebook.orca.threadview.events.OnNewLoaderResult")) {
                OnNewLoaderResult onNewLoaderResult = (OnNewLoaderResult) interfaceC872644c;
                C24750yX.A0G(onNewLoaderResult, 0);
                ThreadSummary threadSummary = onNewLoaderResult.A00.A03;
                if (threadSummary == null || (threadParticipantA02 = C2P5.A02(threadSummary)) == null || this.A00) {
                    return;
                }
                ParticipantInfo participantInfo = threadParticipantA02.A05;
                String str2 = participantInfo.A0G.f3830id;
                Long lA0g = str2 != null ? AbstractC18180ln.A0g(str2) : null;
                C2LD c2ldA01 = threadParticipantA02.A01();
                C24750yX.A0C(c2ldA01);
                if (c2ldA01 == C2LD.A0L) {
                    return;
                }
                if (!AbstractC69413Fq.A01.contains(c2ldA01) || lA0g == null) {
                    C1722382p.A00((C1722382p) C272118f.A01(68486)).markerDrop(421072671);
                    return;
                }
                this.A00 = true;
                AbstractC68823Df abstractC68823Df = AbstractC68823Df.$redex_init_class;
                int iOrdinal = c2ldA01.ordinal();
                if (iOrdinal == 14) {
                    num2 = C0RG.A00;
                } else if (iOrdinal == 15) {
                    num2 = C0RG.A0N;
                } else if (iOrdinal == 16) {
                    num2 = C0RG.A0C;
                } else {
                    if (iOrdinal != 17) {
                        C1722382p.A00((C1722382p) C272118f.A01(68486)).markerDrop(421072671);
                        C134926Uo c134926Uo = (C134926Uo) C272118f.A01(68487);
                        long jLongValue = lA0g.longValue();
                        c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c134926Uo.A00), C18M.A00(1198)), 43);
                        if (C0JZ.A00(c56332fO)) {
                            return;
                        }
                        c56332fO.A0B("recipient_id", Long.valueOf(jLongValue));
                        c56332fO.Beo();
                        return;
                    }
                    num2 = C0RG.A01;
                }
                Integer num3 = participantInfo.A08 == C1CR.A08 ? C0RG.A00 : C0RG.A01;
                C1722382p c1722382p2 = (C1722382p) C272118f.A01(68486);
                C24750yX.A0G(num3, 0);
                C24750yX.A0G(num2, 1);
                QuickPerformanceLogger quickPerformanceLoggerA00 = C1722382p.A00(c1722382p2);
                String strA002 = C7VV.A00(num2);
                Locale locale = Locale.ROOT;
                quickPerformanceLoggerA00.markerAnnotate(421072671, "landing_screen", AbstractC93734aB.A1B(locale, strA002));
                C1722382p.A00(c1722382p2).markerAnnotate(421072671, AbstractC22351AkC.A00(31), AbstractC93734aB.A1B(locale, AbstractC204139mY.A00(num3)));
                C1722382p.A00(c1722382p2).markerEnd(421072671, (short) 2);
                C134926Uo c134926Uo2 = (C134926Uo) C272118f.A01(68487);
                long jLongValue2 = lA0g.longValue();
                c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c134926Uo2.A00), C18M.A00(1198)), 43);
                if (C0JZ.A00(c56332fO)) {
                }
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
            C24750yX.A0G(onThreadOpened, 0);
            this.A00 = false;
            ThreadKey threadKey = onThreadOpened.A01;
            if (ThreadKey.A0q(threadKey)) {
                EnumC28021Bz enumC28021Bz = (EnumC28021Bz) onThreadOpened.A02.A02(null, EnumC28021Bz.class);
                if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                    C1722382p c1722382p3 = (C1722382p) C272118f.A01(68486);
                    if (enumC28021Bz == null) {
                        strA00 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    } else {
                        AbstractC68823Df abstractC68823Df2 = AbstractC68823Df.$redex_init_class;
                        int iOrdinal2 = enumC28021Bz.ordinal();
                        if (iOrdinal2 == 80) {
                            num = C0RG.A0Y;
                        } else if (iOrdinal2 == 93) {
                            num = C0RG.A15;
                        } else if (iOrdinal2 != 114) {
                            strA00 = AbstractC10760Rg.A0Z("thread_view_source:", enumC28021Bz.name());
                        } else {
                            num = C0RG.A00;
                        }
                        strA00 = C7VU.A00(num);
                    }
                    String strA04 = C24750yX.A04(strA00);
                    C1722382p.A00(c1722382p3).markerStart(421072671);
                    C1722382p.A00(c1722382p3).markerAnnotate(421072671, "entry_point", strA04);
                }
                ((C5Rw) C273318u.A05(this.A01, 99300)).A02(threadKey).A03(new C21184ABo(enumC28021Bz, this, 1));
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
