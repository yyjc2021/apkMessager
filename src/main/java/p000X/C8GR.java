package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.ActiveDrawerContainer;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8GR */
/* loaded from: classes5.dex */
public final class C8GR implements InterfaceC22289Aj9 {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public C4EB A07;
    public InterfaceC22286Aj6 A08;
    public InterfaceC22286Aj6 A09;
    public WeakReference A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public InterfaceC22286Aj6 A0F;
    public final FbUserSession A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final Set A0d;
    public final C0K4 A0e;
    public final C0K4 A0f;
    public final Context A0g;
    public final AbstractC200829fv A0h;

    public C8GR(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0G = fbUserSession;
        this.A0H = C273318u.A00(81930);
        this.A0U = C273318u.A00(69352);
        this.A0a = C273318u.A00(98476);
        this.A0Y = C273318u.A00(66499);
        this.A0R = C273318u.A00(83232);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0Q = C273318u.A01(contextA00, 82475);
        this.A0L = C273318u.A00(66497);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0X = C273318u.A01(contextA002, 82142);
        this.A0c = C273318u.A00(81991);
        this.A0P = C273318u.A00(66498);
        this.A0S = C273318u.A00(81929);
        this.A0Z = C273318u.A00(69221);
        this.A0O = C273318u.A00(66292);
        this.A0W = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A0K = C273318u.A00(66854);
        this.A0V = AbstractC29061Hl.A02(fbUserSession, 68177);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A0g = contextA003;
        this.A0M = AbstractC29061Hl.A02(fbUserSession, 67894);
        this.A0N = C27791Ba.A00(contextA003, 65621);
        this.A0B = true;
        this.A0T = AbstractC29061Hl.A02(fbUserSession, 66483);
        this.A0b = AbstractC29061Hl.A02(fbUserSession, 66479);
        this.A0d = new CopyOnWriteArraySet();
        this.A0J = C273518x.A00(65617);
        this.A0I = C273518x.A00(16424);
        this.A0h = new C1916291d(this, 1);
        this.A0e = AnonymousClass016.A01(new C186548qD(this, 12));
        this.A0f = AnonymousClass016.A01(new C186548qD(this, 13));
        this.A0C = true;
        this.A0A = new WeakReference(null);
        this.A00 = -1.0f;
    }

    @NeverInline
    private final C8QY A00() {
        Context context = (Context) this.A0A.get();
        if (context != null) {
            return (C8QY) AbstractC272018e.A07(context, 66427);
        }
        C78343kV.A03.A08("ActiveDrawerSharedStateImpl", "No activity context, cannot check device lock", C18N.A1Z());
        return null;
    }

    public static final void A01(InterfaceC22286Aj6 interfaceC22286Aj6, C8GR c8gr) {
        InterfaceC22286Aj6 interfaceC22286Aj62;
        InterfaceC22286Aj6 interfaceC22286Aj63 = c8gr.A08;
        if (interfaceC22286Aj63 != interfaceC22286Aj6) {
            c8gr.A09 = interfaceC22286Aj63;
            c8gr.A08 = interfaceC22286Aj6;
            if (interfaceC22286Aj6 != null) {
                C0M4 c0m4 = c8gr.A0W.A00;
                InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) c0m4.get();
                InterfaceC22286Aj6 interfaceC22286Aj64 = c8gr.A08;
                String strB1W = interfaceC22286Aj64 != null ? interfaceC22286Aj64.B1W() : null;
                C191188zH c191188zH = (C191188zH) interfaceC22288Aj8;
                if (strB1W != null) {
                    C191188zH.A03(c191188zH, "ENGINE", "DRAWER_PLUGIN_SHOWN", AbstractC185028n2.A00("name", strB1W));
                }
                InterfaceC22286Aj6 interfaceC22286Aj65 = c8gr.A08;
                if (interfaceC22286Aj65 != null && interfaceC22286Aj65.getType() == 1) {
                    ((InterfaceC22288Aj8) c0m4.get()).BfP("SHOW_SCRIM");
                }
                InterfaceC22286Aj6 interfaceC22286Aj66 = c8gr.A08;
                if (interfaceC22286Aj66 != null && interfaceC22286Aj66.BY1() && ((interfaceC22286Aj62 = c8gr.A08) == null || interfaceC22286Aj62.getType() != 21)) {
                    c8gr.A0F = interfaceC22286Aj62;
                }
            }
            Iterator it = c8gr.A0d.iterator();
            while (it.hasNext()) {
                ((InterfaceC22214Ahr) it.next()).C28();
            }
            A02(c8gr);
            c8gr.DJ0();
            A03(c8gr);
        }
    }

    @NeverInline
    public static final void A02(C8GR c8gr) {
        ((C40561pr) c8gr.A0V.A00.get()).A04(EnumC175668Hv.A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C8GR c8gr) {
        boolean z;
        InterfaceC22286Aj6 interfaceC22286Aj6;
        if ((c8gr.A02 == 2 || FbInjector.A00().getResources().getBoolean(R.bool._name_removed__res_0x7f050006) || (((C8HR) c8gr.A0T.A00.get()).A00 instanceof C8HS)) && !c8gr.A06()) {
            z = false;
        } else {
            InterfaceC22286Aj6 interfaceC22286Aj62 = c8gr.A08;
            z = true;
            if ((interfaceC22286Aj62 != null && (interfaceC22286Aj62 instanceof C9R8)) || ((interfaceC22286Aj6 = c8gr.A09) != null && (interfaceC22286Aj6 instanceof C9R8) && interfaceC22286Aj62 == null)) {
            }
        }
        if (c8gr.A0B != z) {
            c8gr.A0B = z;
            for (InterfaceC22214Ahr interfaceC22214Ahr : c8gr.A0d) {
                if (interfaceC22214Ahr instanceof C1916791i) {
                    C1916791i c1916791i = (C1916791i) interfaceC22214Ahr;
                    switch (c1916791i.f625$t) {
                        case 11:
                            C8HQ.A02(c1916791i.A00);
                            break;
                        case 13:
                            c1916791i.A00();
                            break;
                    }
                }
            }
            A02(c8gr);
        }
    }

    public void A04(int i) {
        if (this.A05 != i) {
            this.A05 = i;
            for (InterfaceC22214Ahr interfaceC22214Ahr : this.A0d) {
                interfaceC22214Ahr.BpJ();
                interfaceC22214Ahr.CSW();
            }
            A02(this);
        }
    }

    public final void A05(int i) {
        if (i != this.A03) {
            this.A03 = i;
            for (InterfaceC22214Ahr interfaceC22214Ahr : this.A0d) {
                if (interfaceC22214Ahr instanceof C1916791i) {
                    C1916791i c1916791i = (C1916791i) interfaceC22214Ahr;
                    switch (c1916791i.f625$t) {
                        case 0:
                            C8GI c8gi = (C8GI) c1916791i.A00;
                            C8KV c8kvA06 = C8GI.A06(c8gi);
                            c8kvA06.A0L = C8GI.A0H(c8gi);
                            c8kvA06.A03 = C8GI.A01(c8gi);
                            c8kvA06.A04 = C8GI.A02(c8gi);
                            c8kvA06.A0Y = C8GI.A0K(c8gi);
                            c8gi.A0a(new C8KW(c8kvA06));
                            break;
                        case 4:
                            FbUserSession fbUserSession = ((ActiveDrawerContainer) c1916791i.A00).A0B;
                            C9u7 c9u7 = (C9u7) AbstractC29061Hl.A06(fbUserSession, 67463);
                            if (((C8GR) ((InterfaceC22289Aj9) AbstractC29061Hl.A06(fbUserSession, 68165))).A03 != 3 || !((C189598wT) C273418w.A0D(c9u7.A00)).A03() || C8R2.A00(C8QN.A01(AbstractC165637oT.A0k(c9u7.A02))) < 2) {
                                break;
                            } else {
                                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c9u7.A01);
                                C28051Cd c28051Cd = AbstractC103204s7.A06;
                                if (fbSharedPreferencesA0B.Atr(c28051Cd, 0) >= 3 || c9u7.A05 || AbstractC165617oR.A0V(c9u7.A03).Afz() <= C9u7.A06) {
                                    break;
                                } else {
                                    c9u7.A05 = true;
                                    C18O.A1H(C273418w.A0A(c9u7.A01), c28051Cd, C273418w.A0B(c9u7.A01).Atr(c28051Cd, 0));
                                    C191188zH.A03(AbstractC165627oS.A0l(c9u7.A04), "CALL_UI", "DRAWER_HINT_SHOWN", null);
                                    break;
                                }
                            }
                            break;
                        case 9:
                            C8Q7 c8q7 = (C8Q7) c1916791i.A00;
                            if (((C8GR) ((InterfaceC22289Aj9) c8q7.A04.A00.get())).A03 == 4) {
                                C207349sk c207349sk = (C207349sk) C273418w.A0D(c8q7.A06);
                                FbUserSession fbUserSession2 = c8q7.A03;
                                c207349sk.A00 = C18O.A0e();
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c207349sk.A02), "rtc_active_drawer_open");
                                if (c62112rgA0A.isSampled()) {
                                    String str = c207349sk.A00;
                                    if (str == null) {
                                        str = "";
                                    }
                                    c62112rgA0A.A7f("sid", str);
                                    c62112rgA0A.A0E(AbstractC50862Ofx.A00(272));
                                    c62112rgA0A.A7f("call_id", ((JB7) c207349sk.A01.get()).A03());
                                    c62112rgA0A.Beo();
                                }
                                C0M4 c0m4 = c8q7.A07.A00;
                                if (C18N.A1X(C177168Rh.A00((C177168Rh) C273418w.A0D(((FfD) c0m4.get()).A02)), 36315984303106553L)) {
                                    ((FfD) c0m4.get()).A00(fbUserSession2, "drawer_open");
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
                interfaceC22214Ahr.BpJ();
            }
            A02(this);
        }
    }

    public final boolean A06() {
        if (this.A02 != 2 || !(((C8HR) C273418w.A0D(this.A0T)).A00 instanceof C8HS)) {
            return false;
        }
        List list = (List) this.A0e.getValue();
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AXR() == ((InterfaceC22286Aj6) it.next()).getType()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22289Aj9
    public void A6M(InterfaceC22214Ahr interfaceC22214Ahr) {
        C24750yX.A0G(interfaceC22214Ahr, 0);
        Set set = this.A0d;
        if (set.isEmpty()) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A0N.A00.get()));
            c1Dq.A05(new C30203ECw(interfaceC90164IoA08, this, 6), "android.intent.action.SCREEN_OFF");
            if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36320871975306166L)) {
                c1Dq.A04(AbstractC93754aD.A0I(this.A0J));
            }
            C28301Dr c28301DrA02 = c1Dq.A02();
            this.A07 = c28301DrA02;
            c28301DrA02.Cm1();
            A03(this);
            ((C8HR) this.A0T.A00.get()).A00(this.A0h);
        }
        set.add(interfaceC22214Ahr);
    }

    @Override // p000X.InterfaceC22289Aj9
    public boolean A9Q() {
        int i;
        int i2;
        int i3;
        boolean z = false;
        if (this.A0B) {
            if (this.A0E && ((i2 = this.A03) == 1 || i2 == 2 || ((i2 == 0 || i2 == 3) && ((i3 = this.A05) == 1 || i3 == 2)))) {
                return true;
            }
            if (this.A03 == 4 || (i = this.A05) == 4 || ((i == 1 || i == 2) && this.A00 >= 1.0d)) {
                z = true;
            }
        }
        this.A0E = z;
        return z;
    }

    @Override // p000X.InterfaceC22289Aj9
    public boolean A9S() {
        int i;
        if (!this.A0B) {
            return false;
        }
        int i2 = this.A03;
        if (i2 != 2 && i2 != 1 && i2 != 4 && (i = this.A05) != 2 && i != 1 && i != 4) {
            return false;
        }
        float f = this.A00;
        return f != 0.0f && ((double) Math.max(0.0f, f)) > 0.3d && this.A02 == 1;
    }

    @Override // p000X.InterfaceC22289Aj9
    @NeverInline
    public void AFp() {
        DAQ(0);
        this.A09 = null;
        this.A0F = null;
    }

    @Override // p000X.InterfaceC22289Aj9
    public int AXR() {
        InterfaceC22286Aj6 interfaceC22286Aj6 = this.A08;
        if (interfaceC22286Aj6 != null) {
            return interfaceC22286Aj6.getType();
        }
        return 0;
    }

    @Override // p000X.InterfaceC22289Aj9
    public ArrayList Aqr() {
        VideoChatLink videoChatLink = ((C40611px) this.A0b.A00.get()).A01;
        List list = (List) ((videoChatLink == null || !videoChatLink.A0b) ? this.A0e : this.A0f).getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            InterfaceC22286Aj6 interfaceC22286Aj6 = (InterfaceC22286Aj6) obj;
            if (interfaceC22286Aj6 == null) {
                C24750yX.A0K(interfaceC22286Aj6, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.api.HaloEnabledDrawerPlugin");
                throw C0RU.createAndThrow();
            }
            if (((InterfaceC22106Afo) interfaceC22286Aj6).BXV(this.A0G)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p000X.InterfaceC22289Aj9
    public InterfaceC22286Aj6 B6Q(int i) {
        C273418w c273418w;
        if (i == 1) {
            c273418w = this.A0H;
        } else if (i == 2) {
            c273418w = this.A0U;
        } else if (i == 5) {
            c273418w = this.A0Y;
        } else if (i == 6) {
            c273418w = this.A0a;
        } else if (i == 7) {
            c273418w = this.A0Q;
        } else if (i == 10) {
            c273418w = this.A0R;
        } else if (i == 11) {
            c273418w = this.A0L;
        } else if (i == 13) {
            c273418w = this.A0c;
        } else if (i == 21) {
            c273418w = this.A0X;
        } else if (i != 24) {
            switch (i) {
                case 34:
                    c273418w = this.A0O;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    c273418w = this.A0S;
                    break;
                case 36:
                    c273418w = this.A0Z;
                    break;
                default:
                    return null;
            }
        } else {
            c273418w = this.A0P;
        }
        return (InterfaceC22286Aj6) c273418w.A00.get();
    }

    @Override // p000X.InterfaceC22289Aj9
    public boolean Ba7(int i) {
        InterfaceC22286Aj6 interfaceC22286Aj6B6Q = B6Q(i);
        return interfaceC22286Aj6B6Q != null && interfaceC22286Aj6B6Q.BY1();
    }

    @Override // p000X.InterfaceC22289Aj9
    public void BpI() {
        for (InterfaceC22214Ahr interfaceC22214Ahr : this.A0d) {
            if (interfaceC22214Ahr instanceof C1916791i) {
                C1916791i c1916791i = (C1916791i) interfaceC22214Ahr;
                if (c1916791i.f625$t == 0) {
                    ((C8GI) c1916791i.A00).A0e();
                }
            }
        }
    }

    @Override // p000X.InterfaceC22289Aj9
    public void CSX() {
        InterfaceC22286Aj6 interfaceC22286Aj6 = this.A08;
        if (interfaceC22286Aj6 != null) {
            if (!interfaceC22286Aj6.D7q(this.A0G)) {
                Crs("cross");
                return;
            }
            Iterator it = this.A0d.iterator();
            while (it.hasNext()) {
                ((InterfaceC22214Ahr) it.next()).CSX();
            }
        }
    }

    @Override // p000X.InterfaceC22289Aj9
    public void Cfm(boolean z) {
        int type;
        if (z || Aqr().isEmpty()) {
            type = 21;
        } else {
            InterfaceC22286Aj6 interfaceC22286Aj6 = this.A0F;
            if (interfaceC22286Aj6 == null) {
                C273418w.A0G(this.A0K);
                ArrayList arrayListAqr = Aqr();
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListAqr);
                Iterator it = arrayListAqr.iterator();
                while (it.hasNext()) {
                    AnonymousClass001.A1J(arrayListA1R, ((InterfaceC22286Aj6) it.next()).getType());
                }
                int iIndexOf = arrayListA1R.indexOf(5);
                ArrayList arrayListAqr2 = Aqr();
                interfaceC22286Aj6 = (InterfaceC22286Aj6) (iIndexOf < 0 ? arrayListAqr2.get(0) : arrayListAqr2.get(iIndexOf));
                this.A0F = interfaceC22286Aj6;
                if (interfaceC22286Aj6 == null) {
                    return;
                }
            }
            if (C24750yX.areEqual(this.A08, interfaceC22286Aj6)) {
                return;
            } else {
                type = interfaceC22286Aj6.getType();
            }
        }
        DAQ(type);
    }

    @Override // p000X.InterfaceC22289Aj9
    public void Cov(InterfaceC22214Ahr interfaceC22214Ahr) {
        C24750yX.A0G(interfaceC22214Ahr, 0);
        Set set = this.A0d;
        set.remove(interfaceC22214Ahr);
        if (set.isEmpty()) {
            C4EB c4eb = this.A07;
            if (c4eb != null) {
                c4eb.DGl();
                this.A07 = null;
            }
            ((C8HR) this.A0T.A00.get()).A01(this.A0h);
        }
    }

    @Override // p000X.InterfaceC22289Aj9
    public void CrE() {
        if (this.A05 != 0) {
            Crs("chiclet-click");
        }
        if (this.A03 != 0) {
            Iterator it = this.A0d.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    @Override // p000X.InterfaceC22289Aj9
    public void CrG() {
        if (this.A03 != 4) {
            for (InterfaceC22214Ahr interfaceC22214Ahr : this.A0d) {
                if (interfaceC22214Ahr instanceof C1916791i) {
                    C1916791i c1916791i = (C1916791i) interfaceC22214Ahr;
                    if (5 - c1916791i.f625$t == 0) {
                        C176168Kf c176168Kf = (C176168Kf) c1916791i.A00;
                        c176168Kf.A0a(C176168Kf.A01(c176168Kf, null, 4));
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC22289Aj9
    public void Crs(String str) {
        if ("none".equals(str)) {
            str = null;
        }
        C78343kV.A03.A05("ActiveDrawerSharedStateImpl", "(T98623567) resetActivePlugin: Main drawer state: %d | Secondary drawer state: %d | Are chiclets showing? %b", Integer.valueOf(this.A03), Integer.valueOf(this.A05), Boolean.valueOf(A9Q()));
        InterfaceC22288Aj8 interfaceC22288Aj8A0m = AbstractC165627oS.A0m(this.A0W);
        InterfaceC22286Aj6 interfaceC22286Aj6 = this.A08;
        String strB1W = interfaceC22286Aj6 == null ? null : interfaceC22286Aj6.B1W();
        C191188zH c191188zH = (C191188zH) interfaceC22288Aj8A0m;
        if (strB1W != null) {
            C191188zH.A02(c191188zH, "DRAWER_PLUGIN_DISMISSED", str, null, AbstractC185028n2.A00("name", strB1W));
        }
        this.A09 = this.A08;
        this.A08 = null;
        Iterator it = this.A0d.iterator();
        while (it.hasNext()) {
            ((InterfaceC22214Ahr) it.next()).C28();
        }
        A02(this);
        DJ0();
        A03(this);
    }

    @Override // p000X.InterfaceC22289Aj9
    public void DAQ(int i) {
        C8QY c8qyA00;
        InterfaceC22286Aj6 interfaceC22286Aj6B6Q = B6Q(i);
        if (interfaceC22286Aj6B6Q == null || interfaceC22286Aj6B6Q.BVB() || (c8qyA00 = A00()) == null || !c8qyA00.A02()) {
            A01(interfaceC22286Aj6B6Q, this);
            return;
        }
        C8QY c8qyA002 = A00();
        if (c8qyA002 != null) {
            c8qyA002.A01(new AGB(interfaceC22286Aj6B6Q, this));
        }
    }

    @Override // p000X.InterfaceC22289Aj9
    public void DJ0() {
        InterfaceC22286Aj6 interfaceC22286Aj6 = this.A08;
        if (!(interfaceC22286Aj6 instanceof InterfaceC22106Afo) || interfaceC22286Aj6 == null) {
            return;
        }
        if (interfaceC22286Aj6.BY1()) {
            InterfaceC22106Afo interfaceC22106Afo = (InterfaceC22106Afo) this.A08;
            boolean z = interfaceC22106Afo != null && interfaceC22106Afo.D9S(this.A0G);
            if (z != this.A0C) {
                this.A0C = z;
                for (InterfaceC22214Ahr interfaceC22214Ahr : this.A0d) {
                    if (interfaceC22214Ahr instanceof C1916791i) {
                        C1916791i c1916791i = (C1916791i) interfaceC22214Ahr;
                        if (6 - c1916791i.f625$t == 0) {
                            C176218Ko.A01((C176218Ko) c1916791i.A00);
                        }
                    }
                }
            }
        }
    }
}
