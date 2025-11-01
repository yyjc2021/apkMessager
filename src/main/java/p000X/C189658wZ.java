package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import java.util.Collection;
import java.util.List;

/* renamed from: X.8wZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189658wZ implements UB5 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C80113nm A0I;
    public final Context A0J;

    public C189658wZ(Context context, FbUserSession fbUserSession, C80113nm c80113nm) {
        C18Q.A0W(fbUserSession, context, c80113nm);
        this.A00 = fbUserSession;
        this.A0J = context;
        this.A0I = c80113nm;
        this.A08 = C273318u.A01(context, 66848);
        this.A0D = C273518x.A00(66853);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A03 = AbstractC165607oQ.A0R(context, fbUserSession);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0H = AbstractC29061Hl.A00(context, fbUserSession, 68443);
        this.A0B = C273318u.A01(context, 66460);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66073);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A0C = AbstractC29061Hl.A00(context, fbUserSession, 66079);
        this.A0E = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A0F = C273318u.A01(context, 68627);
        this.A09 = C273318u.A01(context, 66849);
        this.A0A = C273518x.A00(83171);
        this.A0G = C273518x.A00(68241);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00() {
        VideoChatLink videoChatLink;
        C273418w c273418wA01 = C273318u.A01(this.A0J, 68186);
        C8GR c8gr = (C8GR) ((InterfaceC22289Aj9) this.A02.A00.get());
        VideoChatLink videoChatLink2 = ((C40611px) c8gr.A0b.A00.get()).A01;
        boolean z = true;
        List<InterfaceC22286Aj6> list = (List) ((videoChatLink2 == null || !videoChatLink2.A0b) ? c8gr.A0e : c8gr.A0f).getValue();
        boolean z2 = list instanceof Collection;
        if (!z2 || !list.isEmpty()) {
            for (InterfaceC22286Aj6 interfaceC22286Aj6 : list) {
                if (interfaceC22286Aj6.getType() == 5 && (interfaceC22286Aj6 instanceof InterfaceC22106Afo) && ((InterfaceC22106Afo) interfaceC22286Aj6).BXV(c8gr.A0G)) {
                    break;
                }
            }
            if (z2 || !list.isEmpty()) {
                for (InterfaceC22286Aj6 interfaceC22286Aj62 : list) {
                    if (interfaceC22286Aj62.getType() != 5 && (interfaceC22286Aj62 instanceof InterfaceC22106Afo) && ((InterfaceC22106Afo) interfaceC22286Aj62).BXV(c8gr.A0G)) {
                        break;
                    }
                }
                z = false;
            } else {
                z = false;
            }
        } else if (z2) {
            while (r2.hasNext()) {
            }
            z = false;
        }
        this.A08.A00.get();
        if (!z || ((C8ID) c273418wA01.A00.get()).A00(this.A00)) {
            return false;
        }
        if (!C8R2.A0E(C8QN.A01(((C40561pr) this.A03.A00.get()).A01()))) {
            C40611px c40611px = (C40611px) this.A0E.A00.get();
            if (c40611px.A01 == null || !c40611px.A0F() || (videoChatLink = c40611px.A01) == null || !videoChatLink.A0b) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        if (p000X.GS8.A02(r3) != false) goto L16;
     */
    @Override // p000X.UB5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer AXl() {
        State stateA0j = AbstractC165637oT.A0j(this.A0I);
        if (stateA0j != null && stateA0j.callState == 2) {
            C0M4 c0m4 = this.A06.A00;
            if (!AbstractC165627oS.A0u(c0m4).A0O && (AbstractC165627oS.A0u(c0m4).A0Q || ((C174138Be) C273418w.A0D(this.A0H)).A02())) {
                C273418w.A0G(this.A09);
                FbUserSession fbUserSession = this.A00;
                if (C18N.A1X(C1CO.A08(), 36315108129514958L)) {
                    C273418w.A0G(this.A0F);
                }
                return C0RG.A00;
            }
        }
        return C0RG.A0C;
    }

    @Override // p000X.UB5
    public Integer Aa5() {
        C8C9 c8c9AhZ;
        State stateA02 = AbstractC186988qx.A02(AbstractC165637oT.A0k(this.A03));
        if (C174148Bf.A00(this.A0D)) {
            C9U0 c9u0 = (C9U0) C273318u.A05(this.A0J, 66759);
            if (c9u0 == null || (c8c9AhZ = InterfaceC186898qn.A00(c9u0)) == null) {
                c8c9AhZ = C8C9.A03;
            }
        } else {
            C8BY c8byA0v = AbstractC165627oS.A0v(this.A05);
            InterfaceC186898qn interfaceC186898qnA0Y = c8byA0v.A06;
            if (interfaceC186898qnA0Y == null) {
                interfaceC186898qnA0Y = c8byA0v.A0Y();
            }
            c8c9AhZ = interfaceC186898qnA0Y.AhZ();
        }
        return stateA02.callState != 2 ? C0RG.A0C : (c8c9AhZ == C8C9.A02 || c8c9AhZ == C8C9.A05) ? C0RG.A01 : C0RG.A00;
    }

    @Override // p000X.UB5
    public Integer Ajz() {
        State stateA02 = AbstractC186988qx.A02(AbstractC165637oT.A0k(this.A03));
        boolean zA0B = C8R2.A0B(AbstractC165637oT.A0i(this.A0I));
        if (zA0B) {
            QuickPerformanceLogger quickPerformanceLogger = AbstractC204719nZ.A00;
            if (!quickPerformanceLogger.isMarkerOn(696387499)) {
                if (!quickPerformanceLogger.isMarkerOn(696387499)) {
                    quickPerformanceLogger.markerStart(696387499);
                }
                if (quickPerformanceLogger.isMarkerOn(696387499)) {
                    quickPerformanceLogger.markerPoint(696387499, "DIALPAD_BUTTON_VISIBLE_AND_ACTIVE");
                }
            }
        }
        if (stateA02.callState == 4) {
            QuickPerformanceLogger quickPerformanceLogger2 = AbstractC204719nZ.A00;
            if (quickPerformanceLogger2.isMarkerOn(696387499)) {
                quickPerformanceLogger2.markerEnd(696387499, (short) 2);
            }
        }
        return (stateA02.callState == 2 && zA0B) ? !AbstractC165617oR.A0N(this.A01).A08 ? C0RG.A00 : C0RG.A01 : C0RG.A0C;
    }

    @Override // p000X.UB5
    public Integer Am9() {
        return C0RG.A00;
    }

    @Override // p000X.UB5
    public Integer Aqq() {
        return A00() ? C0RG.A00 : C0RG.A0C;
    }

    @Override // p000X.UB5
    public Integer B1Q() {
        C0M4 c0m4 = this.A03.A00;
        if (AbstractC186988qx.A03(c0m4.get()).callState != 2) {
            return C0RG.A0C;
        }
        CallModel callModelA00 = AbstractC186988qx.A00(c0m4);
        return (callModelA00 == null || C8R2.A0F(callModelA00)) ? C0RG.A00 : C0RG.A01;
    }

    @Override // p000X.UB5
    public Integer B57() {
        return C0RG.A00;
    }

    @Override // p000X.UB5
    public Integer B8c() {
        return AbstractC186988qx.A02(AbstractC165637oT.A0k(this.A03)).callState == 2 ? C0RG.A00 : C0RG.A0C;
    }

    @Override // p000X.UB5
    public boolean BDn() {
        C0M4 c0m4 = this.A01.A00;
        return ((C8J7) c0m4.get()).A07 == C0RG.A01 || ((C8J7) c0m4.get()).A07 == C0RG.A0N;
    }

    @Override // p000X.UB5
    public Integer BHR() {
        int iOrdinal;
        C51176Olb c51176OlbA00;
        IHeraHost iHeraHostA02;
        IHeraCallManager callManager;
        C273418w.A0G(this.A0B);
        if (C8R2.A0H(AbstractC165637oT.A0i(this.A0I)) && AbstractC165627oS.A0v(this.A05).A1T.A01() && !C8I7.A05(this.A04)) {
            C273418w.A0G(((C175548Hi) C273418w.A0D(this.A0A)).A01);
            C95764e4 c95764e4 = (C95764e4) C273418w.A0D(this.A0G);
            if (c95764e4 == null || (c51176OlbA00 = c95764e4.A00()) == null || !c51176OlbA00.A07() || !c51176OlbA00.A06() || (iHeraHostA02 = c51176OlbA00.A02()) == null || (callManager = iHeraHostA02.getCallManager()) == null || !callManager.isWearableCameraActive()) {
                EnumC174368Cd enumC174368Cd = ((C175338Gh) C273418w.A0D(this.A07)).A00;
                return (enumC174368Cd == null || (iOrdinal = enumC174368Cd.ordinal()) == 0 || iOrdinal != 1) ? C0RG.A00 : C0RG.A01;
            }
        }
        return C0RG.A0C;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        if (r4 == false) goto L20;
     */
    @Override // p000X.UB5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer BNg() {
        C0M4 c0m4 = this.A03.A00;
        CallModel callModelA00 = AbstractC186988qx.A00(c0m4);
        boolean zA0H = callModelA00 != null ? C8R2.A0H(callModelA00) : true;
        if (AbstractC186988qx.A03(c0m4.get()).callState == 2) {
            if (!((C8GT) C273418w.A0D(this.A0C)).A05(this.A0I.A04)) {
                if (!AbstractC165637oT.A0m(this.A06).A0V) {
                    C273418w.A0G(this.A09);
                    FbUserSession fbUserSession = this.A00;
                    if (C18N.A1X(C1CO.A08(), 36315108129449421L)) {
                        C273418w.A0G(this.A0F);
                        if (GS8.A02(fbUserSession)) {
                        }
                        return C0RG.A00;
                    }
                }
                if (!zA0H) {
                    return C0RG.A01;
                }
                return C0RG.A00;
            }
        }
        return C0RG.A0C;
    }

    @Override // p000X.UB5
    public /* synthetic */ BTS DEy(AGS ags, Integer num) {
        return new BTS(ags, num);
    }
}
