package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.plugins.threadviewbutton.joincall.implementation.JoinCallButtonImplementation;
import com.facebook.messaging.rtc.plugins.threadviewbutton.videocalling.implementation.VideoCallingButtonImplementation;
import com.facebook.messaging.rtc.plugins.threadviewbutton.voip.implementation.VoipButtonImplementation;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;

/* renamed from: X.ANv */
/* loaded from: classes5.dex */
public final class C21467ANv implements EA0 {

    /* renamed from: $t */
    public final int f824$t;
    public final Object A00;
    public final Object A01;

    public C21467ANv(Object obj, Object obj2, int i) {
        this.f824$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00dd  */
    @Override // p000X.EA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BsJ(View view, String str, int i) {
        String str2;
        FbUserSession fbUserSession;
        NavigationTrigger navigationTrigger;
        long j;
        boolean z;
        boolean z2;
        switch (this.f824$t) {
            case 0:
                C24750yX.A0G(view, 1);
                AbstractC1072652a.A01(view);
                JoinCallButtonImplementation joinCallButtonImplementation = (JoinCallButtonImplementation) this.A01;
                if (i != 16) {
                    if (i == 25) {
                        ((C208489vQ) C273418w.A0D(joinCallButtonImplementation.A03)).A00("Thread", C0RG.A1G, joinCallButtonImplementation.A0C);
                        if (!joinCallButtonImplementation.A08.A1L()) {
                            ((AnonymousClass463) C273418w.A0D(joinCallButtonImplementation.A05)).A0K(joinCallButtonImplementation.A01, false, AnonymousClass993.A08.sourceName);
                            break;
                        } else {
                            JoinCallButtonImplementation.A00(joinCallButtonImplementation, true);
                            break;
                        }
                    }
                } else if (joinCallButtonImplementation.A08.A1L()) {
                    JoinCallButtonImplementation.A00(joinCallButtonImplementation, false);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(view, 1);
                AbstractC1072652a.A01(view);
                VideoCallingButtonImplementation videoCallingButtonImplementation = (VideoCallingButtonImplementation) this.A01;
                if (i == 10) {
                    A2P a2p = (A2P) C273418w.A0D(videoCallingButtonImplementation.A06);
                    ThreadKey threadKey = videoCallingButtonImplementation.A0B;
                    FbUserSession fbUserSession2 = videoCallingButtonImplementation.A01;
                    a2p.A02(fbUserSession2, threadKey);
                    String strA00 = AbstractC201819hw.A00(C0RG.A1G);
                    C2N6.A07(strA00, "callTrigger");
                    CallSurfaceLoggingParams callSurfaceLoggingParams = new CallSurfaceLoggingParams(strA00, videoCallingButtonImplementation.A0E);
                    Context context = videoCallingButtonImplementation.A00;
                    if (!AbstractC31971Xk.A00(context)) {
                        boolean z3 = AbstractC40721qH.A00(context);
                        String strA02 = ((A20) C273418w.A0D(videoCallingButtonImplementation.A05)).A02(fbUserSession2, threadKey, z3, false);
                        ((C40371pX) C273418w.A0D(videoCallingButtonImplementation.A02)).A00("Click on video call button", C0RG.A15);
                        AnonymousClass463 anonymousClass463 = (AnonymousClass463) AbstractC29061Hl.A06(fbUserSession2, 66124);
                        long j2 = threadKey.A02;
                        NavigationTrigger navigationTrigger2 = videoCallingButtonImplementation.A0C;
                        anonymousClass463.A0F(context, fbUserSession2, new C9UY(threadKey, callSurfaceLoggingParams, C18O.A0e(), strA02, AbstractC93754aD.A0s(navigationTrigger2), "thread_nav_bar_icon", null, j2, true, true, false, false));
                        ((C1Z9) C272118f.A01(16644)).A09();
                        C273418w.A0G(videoCallingButtonImplementation.A03);
                        C8BB.A00(fbUserSession2, navigationTrigger2, j2, false, true);
                        break;
                    }
                } else if (i == 25) {
                    ((C208489vQ) C273418w.A0D(videoCallingButtonImplementation.A04)).A00("Thread", C0RG.A1G, videoCallingButtonImplementation.A0E);
                    ThreadKey threadKey2 = videoCallingButtonImplementation.A0B;
                    if (threadKey2.A1L()) {
                        ThreadSummary threadSummary = videoCallingButtonImplementation.A0D.A03;
                        if (threadSummary == null || threadSummary.A1B == null) {
                            str2 = "VideoCallingButtonImplementation";
                            C18960nH.A0E(str2, "Incomplete thread summary information, unable to start or join multiway call");
                            break;
                        } else {
                            Context context2 = videoCallingButtonImplementation.A00;
                            if (!AbstractC31971Xk.A00(context2)) {
                                boolean z4 = AbstractC40721qH.A00(context2);
                                boolean zA01 = AbstractC118605iD.A01(threadSummary);
                                C273418w.A0G(videoCallingButtonImplementation.A05);
                                C2PF c2pf = (C2PF) C273418w.A0D(videoCallingButtonImplementation.A09);
                                FbUserSession fbUserSession3 = videoCallingButtonImplementation.A01;
                                String strA002 = A20.A00(c2pf.A01(fbUserSession3, threadSummary), true, z4, zA01);
                                C34209GCn c34209GCn = (C34209GCn) C273418w.A0D(videoCallingButtonImplementation.A08);
                                NavigationTrigger navigationTrigger3 = videoCallingButtonImplementation.A0C;
                                c34209GCn.A01(context2, fbUserSession3, threadKey2, threadSummary, null, strA002, navigationTrigger3 != null ? navigationTrigger3.toString() : null, true);
                                C273418w.A0G(videoCallingButtonImplementation.A03);
                                fbUserSession = fbUserSession3;
                                navigationTrigger = navigationTrigger3;
                                j = threadKey2.A02;
                                z = true;
                                z2 = true;
                                C8BB.A00(fbUserSession, navigationTrigger, j, z, z2);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                C24750yX.A0G(view, 1);
                VoipButtonImplementation voipButtonImplementation = (VoipButtonImplementation) this.A01;
                ((C208489vQ) C273418w.A0D(voipButtonImplementation.A05)).A00("Thread", C0RG.A15, voipButtonImplementation.A0H);
                AbstractC1072652a.A01(view);
                ThreadKey threadKey3 = voipButtonImplementation.A0E;
                if (threadKey3.A1L()) {
                    ThreadSummary threadSummary2 = voipButtonImplementation.A0G.A03;
                    if (threadSummary2 == null || threadSummary2.A1B == null) {
                        str2 = "VoipButtonImplementation";
                        C18960nH.A0E(str2, "Incomplete thread summary information, unable to start or join multiway call");
                        break;
                    } else {
                        Context context3 = voipButtonImplementation.A00;
                        if (!AbstractC31971Xk.A00(context3)) {
                            boolean z5 = AbstractC40721qH.A00(context3);
                            boolean zA012 = AbstractC118605iD.A01(threadSummary2);
                            C273418w.A0G(voipButtonImplementation.A06);
                            C2PF c2pf2 = (C2PF) C273418w.A0D(voipButtonImplementation.A0C);
                            FbUserSession fbUserSession4 = voipButtonImplementation.A02;
                            String strA003 = A20.A00(c2pf2.A01(fbUserSession4, threadSummary2), false, z5, zA012);
                            C34209GCn c34209GCn2 = (C34209GCn) C273418w.A0D(voipButtonImplementation.A0A);
                            NavigationTrigger navigationTrigger4 = voipButtonImplementation.A0F;
                            c34209GCn2.A01(context3, fbUserSession4, threadKey3, threadSummary2, null, strA003, AbstractC93754aD.A0s(navigationTrigger4), false);
                            C273418w.A0G(voipButtonImplementation.A04);
                            fbUserSession = fbUserSession4;
                            z = true;
                            z2 = false;
                            navigationTrigger = navigationTrigger4;
                            j = threadKey3.A02;
                            C8BB.A00(fbUserSession, navigationTrigger, j, z, z2);
                            break;
                        }
                    }
                }
                break;
        }
        ((EA0) this.A00).BsJ(view, str, i);
    }

    @Override // p000X.EA0
    public void CDQ(int i) {
    }
}
