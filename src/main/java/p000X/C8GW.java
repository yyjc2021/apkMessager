package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Map;

/* renamed from: X.8GW */
/* loaded from: classes5.dex */
public final class C8GW extends AbstractC90684La implements C4AN {
    public int A00;
    public C8G4 A01;
    public CallModel A02;
    public Integer A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final FbUserSession A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final InterfaceC22200AhY A0N;
    public final C0K4 A0O;
    public final boolean A0P;
    public final Context A0Q;
    public final InterfaceC22214Ahr A0R;
    public final AbstractC190188xX A0S;
    public final AbstractC201719hh A0T;
    public final AbstractC89654Ge A0U;
    public final AbstractC190198xY A0V;
    public final AbstractC200829fv A0W;
    public final C8GX A0X;
    public final C188478uY A0Y;
    public final AbstractC191298zS A0Z;

    /* JADX WARN: Type inference failed for: r0v36, types: [X.8GX] */
    public C8GW(Context context, Resources resources, FbUserSession fbUserSession, C8G4 c8g4, InterfaceC22200AhY interfaceC22200AhY) {
        int i;
        C24750yX.A0G(resources, 5);
        this.A0Q = context;
        this.A08 = fbUserSession;
        this.A01 = c8g4;
        this.A0N = interfaceC22200AhY;
        this.A0B = C273518x.A00(32776);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 67469);
        this.A0L = AbstractC29061Hl.A02(fbUserSession, 68218);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A0G = C273518x.A00(68440);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 68165);
        this.A0J = AbstractC29061Hl.A02(fbUserSession, 66483);
        this.A0M = AbstractC29061Hl.A02(fbUserSession, 66479);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 66071);
        this.A0I = AbstractC29061Hl.A02(fbUserSession, 66477);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 66451);
        this.A0K = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0H = C273518x.A00(66143);
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884891375240766L);
        C24750yX.A0C(strBGD);
        if (strBGD.equals("v3")) {
            i = R.bool._name_removed__res_0x7f050007;
        } else {
            boolean zEquals = strBGD.equals("v2");
            i = R.bool._name_removed__res_0x7f050005;
            if (zEquals) {
                i = R.bool._name_removed__res_0x7f050006;
            }
        }
        this.A0P = resources.getBoolean(i);
        this.A0W = new C1916291d(this, 2);
        this.A0Z = new C191408zd(this, 12);
        this.A0X = new InterfaceC21969AdS() { // from class: X.8GX
            @Override // p000X.InterfaceC21969AdS
            public void onRotationChanged(int i2) {
                C8BY c8byA0v = AbstractC165627oS.A0v(this.A00.A0C);
                C78343kV.A03.A05("MessengerWebrtcUiHandler", "updateRotationChange: %d", AnonymousClass001.A1Z(i2));
                InterfaceC22250AiV interfaceC22250AiV = ((C8QT) c8byA0v.A0S.get()).A01;
                if (interfaceC22250AiV != null) {
                    interfaceC22250AiV.DIz(i2);
                }
                C8BY.A0L(c8byA0v, i2);
            }
        };
        this.A0R = new C1916791i(this, 17);
        this.A0T = new AnonymousClass921(this, 3);
        this.A0U = new C191448zo(this, 5);
        this.A0S = new C1916691h(this, 7);
        this.A0V = new C1916391e(this, 4);
        this.A0Y = new C188478uY(this, 15);
        this.A0O = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 34));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        int i;
        PowerManager.WakeLock wakeLock;
        int i2 = this.A00;
        if (i2 != 4) {
            i = i2 == 3 ? 1 : 0;
        }
        C8CD c8cd = (C8CD) this.A0G.A00.get();
        if (c8cd != null) {
            synchronized (c8cd) {
                PowerManager.WakeLock wakeLock2 = c8cd.A02;
                if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = c8cd.A02) != null) {
                    wakeLock.release(i ^ 1);
                    C0HQ.A00(wakeLock);
                }
                c8cd.A02 = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C8GW c8gw, CallModel callModel) {
        Integer num;
        boolean z;
        boolean z2;
        int i;
        if (c8gw.A01 != null) {
            C0M4 c0m4 = c8gw.A0G.A00;
            if (c0m4.get() != null) {
                C0M4 c0m42 = c8gw.A0J.A00;
                AbstractC198729aC abstractC198729aC = ((C8HR) c0m42.get()).A00;
                C0M4 c0m43 = c8gw.A0D.A00;
                boolean z3 = AbstractC185248nT.A00((C80023nd) AbstractC79973nY.A01(null, ((C40531pn) ((C49W) c0m43.get())).A0j, false).AqB().invoke()) instanceof C8CP;
                c8gw.A0H.A00.get();
                boolean z4 = true;
                if (z3) {
                    num = C0RG.A01;
                } else if (abstractC198729aC instanceof C8HS) {
                    C40811qQ c40811qQ = ((C21101A8i) ((C8HS) abstractC198729aC).A00).A00;
                    boolean zAreEqual = C24750yX.areEqual(c40811qQ.A02 - c40811qQ.A01 > c40811qQ.A00 - c40811qQ.A03 ? C208839wB.A01 : C208839wB.A02, C208839wB.A01);
                    C8G4 c8g4 = c8gw.A01;
                    if (!zAreEqual ? !(c8g4 == null || AbstractC165637oT.A04(c8g4.A00) != 1) : !(c8g4 != null && AbstractC165637oT.A04(c8g4.A00) == 1)) {
                        num = C0RG.A00;
                    }
                } else {
                    C0M4 c0m44 = c8gw.A0F.A00;
                    if (!((C8QA) c0m44.get()).A09() || c8gw.A0P) {
                        if (!((C8QA) c0m44.get()).A08 || ((C8QA) c0m44.get()).A09() || c8gw.A0P) {
                            if (!c8gw.A0P && (!c8gw.A02(callModel, false) || ((callModel != null && callModel.inCallState == 2) || ((C8I6) C273418w.A0D(c8gw.A0L)).A00() || AbstractC165627oS.A0j(c8gw.A0M).A0H()))) {
                                z4 = false;
                            }
                            c8gw.A04 = z4;
                            if (z4) {
                                num = C0RG.A0C;
                            }
                        }
                    }
                }
                if (c8gw.A03 != num) {
                    c8gw.A03 = num;
                    if (num == C0RG.A0C || (((C8HR) c0m42.get()).A00 instanceof C8HS)) {
                        c8gw.A0N.enable();
                    } else {
                        c8gw.A0N.disable();
                    }
                    int iIntValue = num.intValue();
                    if (iIntValue == 0) {
                        C8G4 c8g42 = c8gw.A01;
                        if (c8g42 != null) {
                            InterfaceC22020AeI interfaceC22020AeI = c8g42.A00.A0L;
                            if (interfaceC22020AeI == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ((C8JE) ((InCallActivity) interfaceC22020AeI).A0X.getValue()).A00.setRequestedOrientation(0);
                        }
                    } else if (iIntValue != 1) {
                        C8G4 c8g43 = c8gw.A01;
                        if (c8g43 != null) {
                            c8g43.A00();
                        }
                    } else {
                        C8G4 c8g44 = c8gw.A01;
                        if (c8g44 != null) {
                            InterfaceC22020AeI interfaceC22020AeI2 = c8g44.A00.A0L;
                            if (interfaceC22020AeI2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ((C8JE) ((InCallActivity) interfaceC22020AeI2).A0X.getValue()).A00.setRequestedOrientation(1);
                        }
                    }
                }
                if (callModel != null) {
                    z = true;
                    if (!c8gw.A02(callModel, true) && callModel.inCallState != 2 && !AbstractC165617oR.A0N(c8gw.A09).A09) {
                        z = false;
                    }
                }
                c8gw.A05 = z;
                C8G4 c8g45 = c8gw.A01;
                if (z) {
                    if (c8g45 != null) {
                        Object obj = c8g45.A00.A0L;
                        if (obj == null) {
                            throw AnonymousClass001.A0O();
                        }
                        Window window = ((FbFragmentActivity) obj).getWindow();
                        if (window == null) {
                            throw AnonymousClass001.A0O();
                        }
                        window.addFlags(128);
                    }
                } else if (c8g45 != null) {
                    c8g45.A01();
                }
                if (callModel != null) {
                    z2 = true;
                    if (c8gw.A02(callModel, true) || (i = callModel.inCallState) == 0 || i == 2 || AbstractC165627oS.A0u(c0m43).A0O) {
                        z2 = false;
                    } else {
                        C0M4 c0m45 = c8gw.A0A.A00;
                        int i2 = AbstractC165627oS.A0e(c0m45).A03;
                        int i3 = AbstractC165627oS.A0e(c0m45).A05;
                        if (i2 == 1 || i3 == 1 || i2 == 4 || i3 == 4 || !c8gw.A07 || AbstractC165617oR.A0N(c8gw.A09).A09 || AbstractC165627oS.A0j(c8gw.A0M).A0H()) {
                        }
                    }
                }
                c8gw.A06 = z2;
                if (!z2) {
                    c8gw.A00();
                    return;
                }
                C8CD c8cd = (C8CD) c0m4.get();
                if (c8cd != null) {
                    c8cd.A04("InCallSensorManager");
                }
            }
        }
    }

    private final boolean A02(CallModel callModel, boolean z) {
        return C8R2.A0M(callModel, z) || ((C8HQ) ((InterfaceC22287Aj7) this.A0I.A00.get())).A02 == 4;
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void C05(Fragment fragment) {
        this.A01 = null;
        this.A00 = 0;
        this.A02 = null;
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CVk(Fragment fragment) {
        ((C49W) this.A0D.A00.get()).A7U(this.A0Z);
        ((C8HR) this.A0J.A00.get()).A00(this.A0W);
        this.A0N.D0s(new Handler(Looper.getMainLooper()), this.A0X);
        ((InterfaceC22289Aj9) this.A0A.A00.get()).A6M(this.A0R);
        ((C8QA) this.A0F.A00.get()).A05(this.A0T);
        ((C4N0) this.A0B.A00.get()).A03(this);
        ((C40611px) this.A0M.A00.get()).A0C(this.A0U);
        ((C8J7) this.A09.A00.get()).A08(this.A0S);
        ((InterfaceC22287Aj7) this.A0I.A00.get()).A6N(this.A0V);
        C0M4 c0m4 = this.A0K.A00;
        C40561pr c40561pr = (C40561pr) c0m4.get();
        C188478uY c188478uY = this.A0Y;
        c40561pr.A03(c188478uY, C18170lm.A00);
        this.A0H.A00.get();
        c188478uY.CFc(((C40561pr) c0m4.get()).A01());
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
        ((C8QA) this.A0F.A00.get()).A06(this.A0T);
        ((C49W) this.A0D.A00.get()).CpX(this.A0Z);
        ((C8HR) this.A0J.A00.get()).A01(this.A0W);
        InterfaceC22200AhY interfaceC22200AhY = this.A0N;
        interfaceC22200AhY.DHC();
        ((InterfaceC22289Aj9) this.A0A.A00.get()).Cov(this.A0R);
        ((C4N0) this.A0B.A00.get()).A04(this);
        ((C40611px) this.A0M.A00.get()).A0D(this.A0U);
        ((C8J7) this.A09.A00.get()).A09(this.A0S);
        ((InterfaceC22287Aj7) this.A0I.A00.get()).Cow(this.A0V);
        ((C40561pr) this.A0K.A00.get()).A02(this.A0Y);
        this.A0H.A00.get();
        C8G4 c8g4 = this.A01;
        if (c8g4 != null) {
            c8g4.A00();
        }
        C8G4 c8g42 = this.A01;
        if (c8g42 != null) {
            c8g42.A01();
        }
        A00();
        interfaceC22200AhY.disable();
        this.A04 = true;
        this.A05 = false;
        this.A06 = false;
        this.A03 = null;
    }

    @Override // p000X.C4AN
    public Map Cih() {
        String str;
        C06A c06a = new C06A(5);
        c06a.put("always allow rotation", String.valueOf(this.A0P));
        c06a.put("allow rotation", String.valueOf(this.A04));
        Integer num = this.A03;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "LOCK_PORTRAIT";
                    break;
                case 2:
                    str = "ALLOW_ORIENTATION";
                    break;
                default:
                    str = "LOCK_LANDSCAPE";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        c06a.put("last updated orientation settings", str);
        c06a.put("force screen on", String.valueOf(this.A05));
        c06a.put("proximity sensor", String.valueOf(this.A06));
        return c06a;
    }
}
