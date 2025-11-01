package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class LDW extends C62082rd implements InterfaceC83863v3, InterfaceC876245z, InterfaceC48512Bs, C4AH, InterfaceC50440OSt, InterfaceC50499OVq, C4CL {
    public static final String __redex_internal_original_name = "MSGBloksScreenFragment";
    public int A00;
    public FrameLayout A01;
    public FrameLayout A02;
    public LD4 A03;
    public LD7 A04;
    public MigColorScheme A05;
    public AbstractC36771Hd1 A06;
    public C118825ig A07;
    public HTZ A08;
    public HTZ A09;
    public HTZ A0A;
    public boolean A0B;
    public boolean A0C;
    public FbUserSession A0D;
    public OZE A0E;
    public C1071251k A0F;
    public String A0G;
    public boolean A0H;
    public final C273418w A0L = AbstractC165607oQ.A0K();
    public final C273418w A0J = C273318u.A00(66311);
    public final C273418w A0M = C273318u.A02(this, 66203);
    public final C273418w A0I = C273518x.A00(16710);
    public final C273418w A0K = C273518x.A00(16618);
    public final LDL A0N = new LDL();

    public static final void A01(LDW ldw) {
        FrameLayout frameLayout = ldw.A01;
        if (frameLayout == null) {
            throw AnonymousClass001.A0O();
        }
        if (frameLayout.getChildCount() == 1 && AbstractC36436HSr.A0N(frameLayout) == ldw.A06) {
            return;
        }
        frameLayout.removeAllViews();
        frameLayout.addView(ldw.A06);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A19() {
        super.A19();
        LD4 ld4 = this.A03;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        C4D5 c4d5 = ld4.A01;
        if (c4d5 != null) {
            c4d5.Bdj("BloksSurfaceController_onPause");
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        super.A1A();
        C1SJ c1sj = (C1SJ) C273418w.A0D(this.A0K);
        FbUserSession fbUserSession = this.A0D;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c1sj.A09(null, this, fbUserSession);
        if (this.A06 == null || this.A01 == null) {
            return;
        }
        A01(this);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1N(bundle, layoutInflater, view, viewGroup);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        LDL ldl = this.A0N;
        if (z && ldl.A00) {
            ldl.A01();
        } else {
            ldl.A02();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        HTZ htzA08;
        HTZ htzB0l;
        int i;
        HTZ htz;
        this.A0D = C18P.A0L(this);
        Bundle bundleRequireArguments = requireArguments();
        C49946O5f c49946O5fA00 = N4M.A00(bundleRequireArguments);
        MigColorScheme migColorSchemeA0o = c49946O5fA00.A03;
        if (migColorSchemeA0o == null) {
            migColorSchemeA0o = AbstractC165627oS.A0o(this.A0M);
        }
        this.A05 = migColorSchemeA0o;
        this.A0B = bundleRequireArguments.getBoolean("MSGBloksScreenFragment:is_elevated", false);
        this.A0H = bundleRequireArguments.getBoolean("MSGBloksScreenFragment:transparent_background", false);
        this.A00 = bundleRequireArguments.getInt("MSGBloksScreenFragment:default_height_pct", 100);
        this.A0F = C1071251k.A00();
        C47653Mly c47653Mly = (C47653Mly) C273418w.A0D(this.A0J);
        MigColorScheme migColorScheme = this.A05;
        if (migColorScheme == null) {
            str = "migColorScheme";
        } else {
            C1071251k c1071251k = this.A0F;
            if (c1071251k == null) {
                str = "viewpointManager";
            } else {
                this.A04 = LGQ.A00(this, c47653Mly, migColorScheme, null, c1071251k, 24);
                if (bundle != null) {
                    bundleRequireArguments = bundle;
                }
                LGO lgoA02 = LGO.A02(bundleRequireArguments);
                Context contextRequireContext = requireContext();
                LD7 ld7 = this.A04;
                if (ld7 != null) {
                    HYD hyd = c49946O5fA00.A04;
                    if (hyd == null) {
                        HTZ htz2 = c49946O5fA00.A05;
                        if (htz2 == null || (htz = (HTZ) HTZ.A01(htz2, 36)) == null) {
                            hyd = null;
                        } else {
                            List list = Collections.EMPTY_LIST;
                            Map map = Collections.EMPTY_MAP;
                            hyd = new HYD(null, htz, HYO.A00(map), null, list, list, list, list, null, map, null);
                        }
                    }
                    LD4 ld4A00 = LD4.A00(contextRequireContext, AbstractC36435HSq.A0f(), lgoA02, hyd, ld7, c49946O5fA00);
                    this.A03 = ld4A00;
                    str = "bloksSurfaceController";
                    ld4A00.A07(requireContext(), this);
                    this.A0G = lgoA02 != null ? lgoA02.A09 : null;
                    HTZ htz3 = c49946O5fA00.A05;
                    this.A09 = htz3;
                    HTZ htz4 = c49946O5fA00.A06;
                    this.A0A = htz4;
                    this.A0E = c49946O5fA00.A01;
                    this.A0C = c49946O5fA00.A0B;
                    if (htz4 != null) {
                        if (htz4.A05 != 13647) {
                            if (!LFN.A07(htz4)) {
                                throw AnonymousClass001.A0L("screen should be an instance of BloksScreenData or BloksScreenV2Data");
                            }
                            htzA08 = htz4.B0l(51);
                            i = htzA08 == null ? 41 : 38;
                        }
                        htzA08 = htz4.B0l(i);
                    } else {
                        htzA08 = null;
                        if (htz3 != null && htz3.B0l(41) != null && (htzB0l = htz3.B0l(41)) != null) {
                            htzA08 = htzB0l.A08();
                        }
                    }
                    this.A08 = htzA08;
                    LD4 ld4 = this.A03;
                    if (ld4 != null) {
                        C4D5 c4d5 = ld4.A01;
                        if (c4d5 != null) {
                            c4d5.markerPoint("fragment_create");
                            new LDJ(bundle, this, this);
                            return;
                        }
                        C06D.A02(c4d5);
                    }
                    throw C0RU.createAndThrow();
                }
                str = "bloksHost";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A1X(C118825ig c118825ig, HTZ htz) {
        boolean zA0V = C24750yX.A0V(c118825ig, htz);
        Context context = getContext();
        if (context != null) {
            this.A07 = c118825ig;
            this.A08 = htz;
            FrameLayout frameLayout = this.A02;
            String str = "navBarFrameLayout";
            if (frameLayout != null) {
                frameLayout.removeAllViews();
                if (this.A0C || AbstractC22882AtE.A01(htz)) {
                    return;
                }
                LithoView lithoView = new LithoView(context);
                C41681s6 c41681s6 = lithoView.A0A;
                C24750yX.A0C(c41681s6);
                MigColorScheme migColorScheme = this.A05;
                if (migColorScheme == null) {
                    str = "migColorScheme";
                } else {
                    boolean z = this.A0B;
                    C45761zk c45761zk = (C45761zk) C273418w.A0D(this.A0I);
                    LFS lfs = new LFS(this, zA0V ? 1 : 0);
                    LD4 ld4 = this.A03;
                    if (ld4 == null) {
                        str = "bloksSurfaceController";
                    } else {
                        lithoView.A10(AbstractC22883AtF.A00(new LE1(ld4, c118825ig), c45761zk, c41681s6, migColorScheme, lfs, htz, z));
                        FrameLayout frameLayout2 = this.A02;
                        if (frameLayout2 != null) {
                            frameLayout2.addView(lithoView);
                            return;
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        String strA03;
        HTZ htz = this.A0A;
        if (htz != null) {
            strA03 = LFN.A03(htz);
            String str = this.A0G;
            if (TextUtils.isEmpty(strA03)) {
                strA03 = !TextUtils.isEmpty(str) ? str : "bloks_unknown";
            }
            C24750yX.A0C(strA03);
        } else {
            strA03 = this.A0G;
            if (strA03 == null) {
                return XplatRemoteAsset.UNKNOWN;
            }
        }
        return strA03;
    }

    @Override // p000X.C44B
    public Map Ail() {
        String str = this.A0G;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        return C18O.A0x("bloks_app_id", str);
    }

    @Override // p000X.InterfaceC48512Bs
    public String B0w() {
        String str = this.A0G;
        if (TextUtils.isEmpty(str)) {
            str = "bloks_unknown_class";
        }
        C24750yX.A0C(str);
        return str;
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        int i;
        HTZ htzA00;
        HTZ htz = this.A08;
        if (htz != null && (htz.A05 == 13675 || !AbstractC22881AtD.A00(htz) || (htzA00 = AbstractC22882AtE.A00(htz)) == null || htzA00.getBoolean(50, true))) {
            HTZ htzA002 = htz;
            if (htz.A05 != 13675) {
                i = (AbstractC22881AtD.A00(htz) && (htzA002 = AbstractC22882AtE.A00(htz)) != null) ? 41 : 42;
            }
            InterfaceC44543KyP interfaceC44543KyPAnO = htzA002.AnO(i);
            if (interfaceC44543KyPAnO != null) {
                C118825ig c118825ig = this.A07;
                if (c118825ig != null) {
                    C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
                    c36443HSzA0k.A03(c118825ig);
                    AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyPAnO);
                    return true;
                }
                LD4 ld4 = this.A03;
                if (ld4 == null) {
                    C24750yX.A0O("bloksSurfaceController");
                    throw C0RU.createAndThrow();
                }
                C44871L9k c44871L9kA0x = AbstractC44812L6r.A0x(htz);
                C36768Hcy c36768Hcy = ld4.A07.A01;
                if (c36768Hcy == null) {
                    return true;
                }
                AbstractC36766Hcw.A01(htz, c36768Hcy.A02(), c44871L9kA0x, interfaceC44543KyPAnO);
                return true;
            }
        }
        OZE oze = this.A0E;
        if (oze == null) {
            return false;
        }
        C49033NfO c49033NfO = (C49033NfO) oze;
        synchronized (c49033NfO) {
            if (!c49033NfO.A00) {
                C48625NCy.A00(EnumC46650MKc.FETCHING_CANCELLED, (C48625NCy) C273418w.A0D(c49033NfO.A01));
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC50499OVq
    public void C33() {
        LD4 ld4 = this.A03;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        Integer num = ld4.A02;
        Integer num2 = C0RG.A01;
        if (num != num2) {
            ld4.A02 = num2;
            if (ld4.Abs() != null) {
                ld4.A04 = true;
                C36687Hba.A03.A06(ld4);
            }
        }
    }

    @Override // p000X.InterfaceC50499OVq
    public void C3y(Integer num) {
        C24750yX.A0G(num, 0);
        LD4 ld4 = this.A03;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        if (ld4.A02 == C0RG.A01) {
            ld4.A02 = C0RG.A0C;
        }
    }

    @Override // p000X.InterfaceC50440OSt
    public void CPG(int i) {
        Executor executorA0E;
        Runnable runnableC22850Asi;
        String message;
        if (i != 0) {
            if (i != 1) {
                if (i == 4) {
                    LD4 ld4 = this.A03;
                    if (ld4 != null) {
                        C4D5 c4d5 = ld4.A01;
                        if (c4d5 != null) {
                            c4d5.markerPoint("bind_network_content_start");
                            LD4 ld42 = this.A03;
                            if (ld42 != null) {
                                if (Pair.create(ld42.A0D.get(), ld42.A06).first == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                OZE oze = this.A0E;
                                if (oze != null) {
                                    C49033NfO c49033NfO = (C49033NfO) oze;
                                    synchronized (c49033NfO) {
                                        if (!c49033NfO.A00) {
                                            c49033NfO.A00 = true;
                                            C48625NCy.A00(EnumC46650MKc.FETCHING_DONE, (C48625NCy) C273418w.A0D(c49033NfO.A01));
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        } else {
                            C06D.A02(c4d5);
                        }
                    }
                    throw C0RU.createAndThrow();
                }
                if (i == 5) {
                    OZE oze2 = this.A0E;
                    if (oze2 != null) {
                        C49033NfO c49033NfO2 = (C49033NfO) oze2;
                        synchronized (c49033NfO2) {
                            if (!c49033NfO2.A00) {
                                C48625NCy.A00(EnumC46650MKc.FETCHING_FAILED, (C48625NCy) C273418w.A0D(c49033NfO2.A01));
                            }
                        }
                    }
                    LD4 ld43 = this.A03;
                    if (ld43 != null) {
                        AbstractC36793HdN abstractC36793HdN = (AbstractC36793HdN) ld43.A0D.get();
                        Throwable th = abstractC36793HdN instanceof C37005Hgu ? ((C37005Hgu) abstractC36793HdN).A00 : null;
                        C273418w.A0E(this.A0L).execute(new RunnableC22993Av4(this));
                        if (th == null || (message = th.getMessage()) == null) {
                            message = "Bloks payload was fetched and parsed successfully, but response was not a component";
                        }
                        C18960nH.A0N(__redex_internal_original_name, "Failed to initFetch bloks payload from server: %s", message);
                        return;
                    }
                } else if (i != 6) {
                    return;
                }
                C24750yX.A0O("bloksSurfaceController");
                throw C0RU.createAndThrow();
            }
            executorA0E = C273418w.A0E(this.A0L);
            runnableC22850Asi = new RunnableC44940LDk(this);
        } else {
            executorA0E = C273418w.A0E(this.A0L);
            runnableC22850Asi = new RunnableC22850Asi(this);
        }
        executorA0E.execute(runnableC22850Asi);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        String str;
        int iA02 = C0DX.A02(-1965370267);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e00a8, viewGroup, false);
        this.A01 = (FrameLayout) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0528);
        LD4 ld4 = this.A03;
        if (ld4 != null) {
            Object obj = ld4.A04(requireContext()).first;
            if (obj != null) {
                this.A06 = (AbstractC36771Hd1) obj;
                this.A02 = (FrameLayout) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f46);
                viewInflate.setClickable(true);
                Lifecycle lifecycle = getLifecycle();
                LDL ldl = this.A0N;
                lifecycle.addObserver(ldl);
                C1071251k c1071251k = this.A0F;
                if (c1071251k == null) {
                    str = "viewpointManager";
                } else {
                    FrameLayout frameLayout = this.A01;
                    if (frameLayout != null) {
                        C1071251k.A01(new HUF(frameLayout, c1071251k.A00), ldl, c1071251k, new HUH(true, false));
                        if (!this.A0H && !this.A0B) {
                            MigColorScheme migColorScheme = this.A05;
                            if (migColorScheme == null) {
                                str = "migColorScheme";
                            } else {
                                C18P.A11(viewInflate, migColorScheme);
                            }
                        }
                        C0DX.A08(1410026695, iA02);
                        return viewInflate;
                    }
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 1613566888;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -1445145441;
            }
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        str = "bloksSurfaceController";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroy() {
        LD4 ld4;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        int iA02 = C0DX.A02(1686219409);
        HTZ htz = this.A09;
        if (htz == null) {
            ld4 = this.A03;
            if (ld4 != null) {
                ld4.A05();
                this.A06 = null;
                this.A09 = null;
                this.A0A = null;
                this.A0E = null;
                super.onDestroy();
                C0DX.A08(-1637271579, iA02);
                return;
            }
        } else {
            LD4 ld42 = this.A03;
            if (ld42 != null) {
                HTZ htzB0l = htz.B0l(41);
                if (htzB0l != null && (interfaceC44543KyPAnO = htzB0l.AnO(44)) != null) {
                    C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    LD5 ld5 = ld42.A07;
                    C36768Hcy c36768Hcy = ld5.A01;
                    C44871L9k c44871L9kA0Z = AbstractC44810L6p.A0Z(c36443HSzA0Y, c36768Hcy != null ? c36768Hcy.A02() : null);
                    C36768Hcy c36768Hcy2 = ld5.A01;
                    if (c36768Hcy2 != null) {
                        AbstractC36766Hcw.A01(htzB0l, c36768Hcy2.A02(), c44871L9kA0Z, interfaceC44543KyPAnO);
                    }
                }
                ld4 = this.A03;
                if (ld4 != null) {
                }
            }
        }
        C24750yX.A0O("bloksSurfaceController");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-93881947);
        getLifecycle().removeObserver(this.A0N);
        LD4 ld4 = this.A03;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        ld4.A06();
        super.onDestroyView();
        C0DX.A08(1643289269, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        LD4 ld4 = this.A03;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        LGO lgo = ld4.A08;
        bundle.putString("__nav_data_type", "legacy_screen");
        bundle.putBundle("BloksSurfaceProps", LGO.A00(lgo, true));
    }
}
