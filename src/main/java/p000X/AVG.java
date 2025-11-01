package p000X;

import android.content.Context;
import androidx.media.AudioAttributesCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.launch.model.CollisionContext;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AVG implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onUserStateUpdate$1";
    public final /* synthetic */ InterfaceC22266Aim A00;
    public final /* synthetic */ C8BY A01;
    public final /* synthetic */ int[] A02;
    public final /* synthetic */ String[] A03;
    public final /* synthetic */ byte[][] A04;

    @NeverInline
    public AVG(InterfaceC22266Aim interfaceC22266Aim, C8BY c8by, int[] iArr, String[] strArr, byte[][] bArr) {
        this.A03 = strArr;
        this.A02 = iArr;
        this.A04 = bArr;
        this.A01 = c8by;
        this.A00 = interfaceC22266Aim;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        C1q6 c1q6A00;
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("MessengerWebrtcUiHandler", "onUserStateUpdate", new Object[0]);
        String[] strArr = this.A03;
        int length = strArr.length;
        int[] iArr = this.A02;
        if (length == iArr.length) {
            byte[][] bArr = this.A04;
            if (length == bArr.length) {
                C8BY c8by = this.A01;
                InterfaceC22266Aim interfaceC22266Aim = this.A00;
                C40531pn c40531pn = c8by.A1W;
                if (c40531pn.A07 == null) {
                    c78353kW.A06("MessengerWebrtcUiHandler", "Conference call has already ended - ignoring onUserStateUpdate call", new Object[0]);
                } else {
                    InterfaceC88954Cv interfaceC88954Cv = c8by.A1X;
                    C8p8 c8p8Cd8 = interfaceC88954Cv.Cd8(iArr, strArr, bArr);
                    interfaceC88954Cv.ATQ(false);
                    C8JU c8ju = (C8JU) c8by.A0Z.get();
                    C03G c03g = new C03G();
                    C4GG c4ggA0e = C18N.A0e(((C4FH) C273418w.A0D(c8ju.A06)).AdI());
                    while (c4ggA0e.hasNext()) {
                        C8MA c8ma = ((C8MC) c4ggA0e.next()).A03;
                        C1q6 c1q6A002 = c8ma.A00();
                        if (c1q6A002 == C1q6.UNREACHABLE || c1q6A002 == C1q6.RING_TYPE_UNSUPPORTED) {
                            UserKey userKeyA0a = C18N.A0a(c8ma.A03);
                            if (!c8ju.A0D.contains(userKeyA0a) && !c8ju.A0A.containsKey(userKeyA0a)) {
                                Context contextA00 = FbInjector.A00();
                                C2BR c2brA0L = AbstractC165617oR.A0L(c8ju.A04);
                                FbUserSession fbUserSession = c8ju.A02;
                                C24750yX.A0F(contextA00);
                                C24750yX.A0F(userKeyA0a);
                                c2brA0L.A00(contextA00, fbUserSession, userKeyA0a).A01(new C21192ABw(1, userKeyA0a, c03g, c8ju));
                            }
                        }
                    }
                    Iterable iterable = (Iterable) c03g.element;
                    Set setA0x = iterable != null ? AbstractC12100Xa.A0x(iterable) : null;
                    for (C8MC c8mc : c8p8Cd8.A06) {
                        if (setA0x != null && !setA0x.contains(C18N.A0a(c8mc.A03.A03))) {
                            C4GG c4ggA0e2 = C18N.A0e(C8BY.A06(c8by));
                            while (c4ggA0e2.hasNext()) {
                                ((C4I1) C18N.A0o(c4ggA0e2)).A0A(c8mc);
                            }
                        }
                    }
                    CallModel callModelA00 = C8QN.A00(c8by.A0X);
                    C8MC c8mcAkI = c40531pn.AkI();
                    if (c8mcAkI != null) {
                        C8MA c8ma2 = c8mcAkI.A03;
                        String str2 = c8ma2.A03;
                        C24750yX.A0C(str2);
                        if (interfaceC88954Cv.B4a(str2) == null || ((c1q6A00 = c8ma2.A00()) != C1q6.CONNECTED && c1q6A00 != C1q6.CONNECTING)) {
                            c40531pn.A08(null);
                            c40531pn.A0M = false;
                        }
                    }
                    if (setA0x != null) {
                        AbstractC165637oT.A0n().A04(((C191188zH) c8by.A1R).A01, "SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_SCENARIO_OCCURRED", "CALL_UI");
                        C4GG c4ggA0e3 = C18N.A0e(C8BY.A06(c8by));
                        while (c4ggA0e3.hasNext()) {
                            ((C4I1) C18N.A0o(c4ggA0e3)).A00();
                        }
                    }
                    C4GG c4ggA0e4 = C18N.A0e(C8BY.A06(c8by));
                    while (c4ggA0e4.hasNext()) {
                        ((C4I1) C18N.A0o(c4ggA0e4)).A06();
                    }
                    if (c8by.A0H) {
                        c8by.A0H = false;
                    } else {
                        C8BY.A0N(c8by, c8p8Cd8);
                    }
                    C207729tT c207729tT = (C207729tT) C273418w.A0D(c8by.A17);
                    FbUserSession fbUserSession2 = c8by.A0O;
                    C24750yX.A0G(fbUserSession2, 0);
                    CallModel callModelA01 = C8QN.A01(((C40561pr) C1C7.A02(null, fbUserSession2, 68177)).A01());
                    C29931Lm c29931Lm = new C29931Lm(fbUserSession2, 65713);
                    if (C8R2.A0L(callModelA01) || ((C40531pn) ((C49W) c29931Lm.get())).A0Q) {
                        C185568o1 c185568o1 = AbstractC165607oQ.A1b(c8p8Cd8.A02) ? ((C8o0) C273418w.A0D(c207729tT.A01)).A00 : AbstractC165607oQ.A1b(c8p8Cd8.A05) ? ((C8o0) C273418w.A0D(c207729tT.A01)).A01 : null;
                        C40531pn c40531pn2 = (C40531pn) ((C49W) C1C7.A02(null, fbUserSession2, 65713));
                        if (c40531pn2.A00 == 4) {
                            boolean z = c40531pn2.A0Q;
                            C185568o1 c185568o12 = null;
                            if (!z) {
                                C40561pr c40561pr = (C40561pr) C1C7.A02(null, fbUserSession2, 68177);
                                CallModel callModelA012 = C8QN.A01(c40561pr.A01());
                                if (!C8R2.A0D(C8QN.A01(c40561pr.A01()))) {
                                    if (C8R2.A0J(callModelA012)) {
                                        c185568o12 = c207729tT.A02;
                                    } else if (C8R2.A0I(callModelA012)) {
                                        c185568o12 = c207729tT.A03;
                                    }
                                }
                            }
                            C273418w c273418w = c207729tT.A00;
                            if (c185568o1 != null) {
                                C176398Lm c176398Lm = (C176398Lm) C273418w.A0D(c273418w);
                                if (c185568o12 != null) {
                                    c176398Lm.A0C(c185568o1, c185568o12);
                                } else {
                                    AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
                                    c176398Lm.A09(c185568o1, true);
                                }
                            } else {
                                C0M4 c0m4 = c273418w.A00;
                                C176398Lm c176398Lm2 = (C176398Lm) c0m4.get();
                                if (c185568o12 != null) {
                                    synchronized (c176398Lm2) {
                                        String strA00 = C176398Lm.A00(c185568o12, c176398Lm2);
                                        if (strA00 != null) {
                                            c176398Lm2.A03.AMZ("RtcAudioHandler", "Request play RtcTone %s if different", strA00);
                                        }
                                        if (c176398Lm2.A0D(c185568o12)) {
                                            c176398Lm2.A03.AMZ("RtcAudioHandler", "RtcTone is not different", new Object[0]);
                                        } else {
                                            c176398Lm2.A09(c185568o12, true);
                                        }
                                    }
                                } else if (c176398Lm2.A0D(c207729tT.A02) || ((C176398Lm) c0m4.get()).A0D(c207729tT.A03)) {
                                    ((C176398Lm) c0m4.get()).A07();
                                }
                            }
                            if (C8R2.A0G(callModelA00) && c8p8Cd8.A00 > 0 && c40531pn.A02 == 0) {
                                long jA01 = C273418w.A01(c8by.A12);
                                if (c40531pn.A02 != jA01) {
                                    c40531pn.A02 = jA01;
                                    C40531pn.A00(AnonymousClass938.A00, c40531pn);
                                }
                            }
                            InterfaceC22250AiV interfaceC22250AiV = ((C8QT) c8by.A0S.get()).A01;
                            if (interfaceC22250AiV != null) {
                                interfaceC22250AiV.DHn(C8R2.A00(callModelA00));
                            }
                            CollisionContext collisionContextA01 = C8BY.A01(interfaceC22266Aim, c8by);
                            if (collisionContextA01 != null && (str = collisionContextA01.A00) != null) {
                                if (c40531pn.A0N) {
                                    C8BY.A0B(null, c8by, null, str, c40531pn.A03, true);
                                } else {
                                    ThreadKey threadKey = c40531pn.A05;
                                    if (!str.equals(threadKey != null ? AbstractC165617oR.A0j(threadKey).toString() : null)) {
                                        c40531pn.A04(ThreadKey.A0A(Long.parseLong(str)));
                                        c78353kW.A05("MessengerWebrtcUiHandler", "Updated group thread id for call to %s", str);
                                    }
                                }
                            }
                        }
                    }
                }
                C8oM.A03(c40531pn, c8by).Bip("WebrtcUiHandler_onUserStateUpdate", null);
                return;
            }
        }
        throw C18N.A0k();
    }
}
