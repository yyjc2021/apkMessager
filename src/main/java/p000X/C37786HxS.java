package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.maps.ttrc.common.MapboxTTRC;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.HxS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37786HxS extends C62082rd implements InterfaceC44573Kyt, InterfaceC30063E7a, L0H {
    public static final String __redex_internal_original_name = "EncryptedLocationShareMapFragment";
    public View A00;
    public View A01;
    public View A02;
    public TextView A03;
    public FbUserSession A04;
    public C37744Hvw A05;
    public InterfaceC44599KzJ A06;
    public C42523KAv A07;
    public KAX A08;
    public KAW A09;
    public JNP A0A;
    public final C273418w A0D = C273518x.A00(147793);
    public final C273418w A0E = AbstractC22354AkF.A0V(this);
    public final C1CI A0B = AbstractC165627oS.A0N();
    public final C273418w A0C = C273318u.A00(99755);

    public static boolean A01() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320502608052673L);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C119495kE c119495kE;
        C1737989p c1737989p;
        C32129EzT c32129EzT;
        C32127EzR c32127EzR;
        this.A04 = C18P.A0L(this);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("thread_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0L(AbstractC22351AkC.A00(418));
        }
        ThreadKey threadKey = (ThreadKey) parcelable;
        String string = bundleRequireArguments.getString(Property.SYMBOL_Z_ORDER_SOURCE);
        UserKey userKey = (UserKey) AbstractC272018e.A05(66272);
        FbUserSession fbUserSession = this.A04;
        if (fbUserSession != null) {
            C79553mp c79553mp = (C79553mp) C1C7.A05(fbUserSession, 68591);
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession2 = this.A04;
            if (fbUserSession2 != null) {
                InterfaceC44599KzJ interfaceC44599KzJ = this.A06;
                C119495kE c119495kEA01 = null;
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 100963);
                C273418w c273418wA00 = C273518x.A00(68201);
                C273418w c273418wA002 = C273318u.A00(66272);
                C273418w c273418wA003 = C273518x.A00(16959);
                C273418w c273418wA0K = AbstractC165607oQ.A0K();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0G(threadKey, 0);
                String strA0z = threadKey.A0z();
                C24750yX.A0C(strA0z);
                String str = userKey.f3830id;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c79553mp.A00;
                long jAxI = mobileConfigUnsafeContext.AxI(72624714405381836L);
                long jAxI2 = mobileConfigUnsafeContext.AxI(72624714405185225L);
                long jAxI3 = mobileConfigUnsafeContext.AxI(72624714405250762L);
                long jAxI4 = mobileConfigUnsafeContext.AxI(72624714405316299L);
                if (TextUtils.isEmpty(strA0z)) {
                    throw AnonymousClass001.A0L("\"groupishId\" must not be null or empty");
                }
                if (TextUtils.isEmpty(str)) {
                    throw AnonymousClass001.A0L("\"userId\" must not be null or empty");
                }
                C41844JqP c41844JqP = new C41844JqP();
                c41844JqP.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                HTL htlA0H = AbstractC22355AkG.A0H(467);
                C42333K3m c42333K3m = new C42333K3m((InterfaceC44211Kst) AbstractC36440HSv.A0e(), new C42334K3n(fbUserSession2));
                C0M4 c0m4 = c273418wA002.A00;
                C38757IXu c38757IXuA0a = htlA0H.A0a(c42333K3m, fbUserSession2, ((UserKey) c0m4.get()).f3830id, string, "M_ARMADILLO_THREAD");
                String strA0b = TextUtils.isEmpty(__redex_internal_original_name) ? "LocationSharingPresenter" : AbstractC10760Rg.A0b(__redex_internal_original_name, "LocationSharingPresenter", '.');
                C37744Hvw c37744Hvw = new C37744Hvw();
                ((AbstractC40147J2l) c37744Hvw).A00 = this;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((AbstractC37745Hvx) c37744Hvw).A05 = AnonymousClass001.A0t();
                ((AbstractC37745Hvx) c37744Hvw).A03 = c41844JqP;
                ((AbstractC37745Hvx) c37744Hvw).A00 = c38757IXuA0a;
                ((AbstractC37745Hvx) c37744Hvw).A01 = c42333K3m;
                if (TextUtils.isEmpty(strA0b)) {
                    strA0b = "PresenterBase";
                }
                ((AbstractC37745Hvx) c37744Hvw).A04 = strA0b;
                RunnableC43189KaX.A00(c37744Hvw);
                c37744Hvw.A06 = new C42330K3j(c37744Hvw, 1);
                c37744Hvw.A05 = new C37742Hvu(c37744Hvw);
                c37744Hvw.A07 = new C42330K3j(c37744Hvw, 2);
                c37744Hvw.A04 = new Handler();
                c37744Hvw.A0L = strA0z;
                c37744Hvw.A0O = str;
                c37744Hvw.A0M = string;
                c37744Hvw.A0N = "M_ARMADILLO_THREAD";
                c37744Hvw.A0D = (AbstractC40987JaH) C272118f.A01(132864);
                c37744Hvw.A0G = (InterfaceC44516Kxy) AbstractC29061Hl.A06(fbUserSession2, 100924);
                c37744Hvw.A0F = new KAZ();
                c37744Hvw.A09 = (C34964GiH) AbstractC29061Hl.A06(fbUserSession2, 100930);
                C0M4 c0m42 = c273418wA00.A00;
                c0m42.get();
                if (C31351Sk.A04(fbUserSession2)) {
                    c119495kE = ((JB5) C273418w.A0D(c273418wA02)).A00(contextRequireContext);
                } else {
                    Executor executorA0E = C273418w.A0E(c273418wA003);
                    Executor executorA0E2 = C273418w.A0E(c273418wA0K);
                    c0m42.get();
                    if (C31351Sk.A04(fbUserSession2)) {
                        c119495kE = ((JB5) C273418w.A0D(c273418wA02)).A01(contextRequireContext, executorA0E, executorA0E2);
                    } else {
                        c119495kE = new C119495kE((C119485kD) AbstractC29061Hl.A06(fbUserSession2, 82893), executorA0E, executorA0E2);
                        c119495kEA01 = c119495kE;
                    }
                }
                c37744Hvw.A0A = c119495kE;
                c37744Hvw.A08 = new KAP();
                c0m42.get();
                if (C31351Sk.A04(fbUserSession2)) {
                    c32129EzT = ((JB5) C273418w.A0D(c273418wA02)).A03(contextRequireContext, strA0z);
                } else {
                    c0m42.get();
                    if (C31351Sk.A04(fbUserSession2)) {
                        JB5 jb5 = (JB5) C273418w.A0D(c273418wA02);
                        c1737989p = jb5.A04;
                        if (c1737989p == null) {
                            c1737989p = new C1737989p(new KAS(), C273418w.A0E(jb5.A01), C273418w.A0E(jb5.A03));
                            jb5.A04 = c1737989p;
                        }
                    } else {
                        c1737989p = new C1737989p(new KAS(), C273418w.A0E(c273418wA003), C273418w.A0E(c273418wA0K));
                    }
                    c32129EzT = new C32129EzT(contextRequireContext, fbUserSession2, c1737989p, strA0z);
                }
                c37744Hvw.A0C = c32129EzT;
                c0m42.get();
                if (C31351Sk.A04(fbUserSession2)) {
                    c32127EzR = ((JB5) C273418w.A0D(c273418wA02)).A02(contextRequireContext, strA0z);
                } else {
                    String str2 = ((UserKey) c0m4.get()).f3830id;
                    C24750yX.A0C(str2);
                    c0m42.get();
                    if (C31351Sk.A04(fbUserSession2)) {
                        c119495kEA01 = ((JB5) C273418w.A0D(c273418wA02)).A00(contextRequireContext);
                    } else if (c119495kEA01 == null) {
                        Executor executorA0E3 = C273418w.A0E(c273418wA003);
                        Executor executorA0E4 = C273418w.A0E(c273418wA0K);
                        c0m42.get();
                        c119495kEA01 = C31351Sk.A04(fbUserSession2) ? ((JB5) C273418w.A0D(c273418wA02)).A01(contextRequireContext, executorA0E3, executorA0E4) : new C119495kE((C119485kD) AbstractC29061Hl.A06(fbUserSession2, 82893), executorA0E3, executorA0E4);
                    }
                    c32127EzR = new C32127EzR(fbUserSession2, c119495kEA01, strA0z, str2);
                }
                c37744Hvw.A0B = c32127EzR;
                c37744Hvw.A0E = AbstractC22355AkG.A0H(468).A0b(this, fbUserSession2, interfaceC44599KzJ);
                c37744Hvw.A0P = true;
                c37744Hvw.A00 = jAxI;
                c37744Hvw.A01 = jAxI2;
                c37744Hvw.A03 = jAxI3;
                c37744Hvw.A02 = jAxI4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A05 = c37744Hvw;
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Boa() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Bob() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.InterfaceC44573Kyt
    public void BrT() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public void CcE() {
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6  */
    @Override // p000X.InterfaceC44212Ksu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpr(JZ9 jz9) {
        C24750yX.A0G(jz9, 0);
        C273418w.A0G(this.A0D);
        if (this.A04 != null) {
            if (A01()) {
                Object objA00 = JZ9.A00(jz9);
                C24750yX.A0C(objA00);
                JYM jym = (JYM) objA00;
                C24750yX.A0G(jym, 0);
                int i = jym.A04;
                boolean z = i > 0 || i == -1;
                int i2 = ((JYM) JZ9.A00(jz9)).A04;
                TextView textView = this.A03;
                if (i2 != -1) {
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    TextView textView2 = this.A03;
                    if (textView2 != null) {
                        textView2.setText(((JVJ) C273418w.A0D(this.A0C)).A00(TimeUnit.MINUTES.toMillis(i2)));
                    }
                } else if (textView != null) {
                    textView.setVisibility(8);
                }
                if (!jym.A0B) {
                    C273418w.A0G(this.A0D);
                    if (this.A04 != null) {
                        if (C18N.A1X(C1CO.A08(), 36323663703790125L)) {
                            View view = this.A01;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            View view2 = this.A02;
                            if (view2 != null) {
                                view2.setVisibility(8);
                            }
                        } else {
                            View view3 = this.A01;
                            if (view3 != null) {
                                view3.setVisibility(z ? 8 : 0);
                            }
                            View view4 = this.A02;
                            if (view4 != null) {
                                view4.setVisibility(z ? 0 : 8);
                            }
                        }
                        View view5 = this.A01;
                        if (view5 != null) {
                            view5.setEnabled(!jz9.A03);
                        }
                        View view6 = this.A01;
                        if (view6 != null) {
                            view6.setClickable(!jz9.A03);
                        }
                        View view7 = this.A02;
                        if (view7 != null) {
                            view7.setEnabled(!jz9.A03);
                        }
                        View view8 = this.A02;
                        if (view8 != null) {
                            view8.setClickable(!jz9.A03);
                        }
                    }
                }
            } else {
                View view9 = this.A00;
                if (view9 != null) {
                    boolean z2 = !jz9.A03;
                    view9.setEnabled(z2);
                    view9.setClickable(z2);
                    view9.setVisibility(AbstractC36437HSs.A04(((JYM) JZ9.A00(jz9)).A0B ? 1 : 0));
                }
            }
            this.A0B.A06(new KUU(jz9, this));
            return;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A06 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(338591859);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e01d1, false);
        C0DX.A08(-1564438002, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String str;
        int iA02 = C0DX.A02(1744215020);
        C37744Hvw c37744Hvw = this.A05;
        if (c37744Hvw != null) {
            c37744Hvw.A08();
            C42523KAv c42523KAv = this.A07;
            if (c42523KAv != null) {
                if (this.A04 == null) {
                    str = "fbUserSession";
                } else {
                    c42523KAv.A08.A01();
                }
            }
            KAW kaw = this.A09;
            if (kaw != null) {
                ViewPager2 viewPager2 = kaw.A03;
                viewPager2.A05.A00.remove(kaw.A05);
            }
            this.A00 = null;
            this.A01 = null;
            this.A02 = null;
            this.A03 = null;
            super.onDestroy();
            C0DX.A08(2012535743, iA02);
            return;
        }
        str = "locationSharingPresenter";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        String str;
        int iA02 = C0DX.A02(-602062681);
        C37744Hvw c37744Hvw = this.A05;
        if (c37744Hvw != null) {
            c37744Hvw.A0E();
            C42523KAv c42523KAv = this.A07;
            if (c42523KAv != null) {
                if (this.A04 == null) {
                    str = "fbUserSession";
                } else if (c42523KAv.A08.A02 != null) {
                    C0SN c0sn = QBX.A00;
                    MapboxTTRC.cancel("maps_perf_logger_on_pause");
                }
            }
            super.onPause();
            C0DX.A08(1972693079, iA02);
            return;
        }
        str = "locationSharingPresenter";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(385275808);
        super.onResume();
        C37744Hvw c37744Hvw = this.A05;
        if (c37744Hvw == null) {
            C24750yX.A0O("locationSharingPresenter");
            throw C0RU.createAndThrow();
        }
        c37744Hvw.A0B();
        C42523KAv c42523KAv = this.A07;
        if (c42523KAv != null) {
            c42523KAv.A08.A02();
        }
        C0DX.A08(-1113423089, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        C37744Hvw c37744Hvw = this.A05;
        if (c37744Hvw == null) {
            C24750yX.A0O("locationSharingPresenter");
            throw C0RU.createAndThrow();
        }
        c37744Hvw.A0A("onSaveInstanceState", new Object[0]);
        bundle.putParcelable("location_sharing_presenter_state", C37744Hvw.A00(c37744Hvw));
        C42523KAv c42523KAv = this.A07;
        if (c42523KAv != null) {
            c42523KAv.A08.A05(bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ad  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        FbUserSession fbUserSession;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b1525);
        C273418w.A0G(this.A0D);
        if (this.A04 != null) {
            if (!C18N.A1X(C1CO.A08(), 36323663703790125L)) {
                C273418w.A0G(this.A0D);
                if (this.A04 != null) {
                    int i = A01() ? 0 : 8;
                    viewFindViewById.setVisibility(i);
                    K09.A01(viewFindViewById, this, 59);
                    this.A01 = viewFindViewById;
                    View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b158a);
                    C273418w.A0G(this.A0D);
                    if (this.A04 != null) {
                        if (!C1CO.A0C(36323663703790125L)) {
                            C273418w.A0G(this.A0D);
                            if (this.A04 != null) {
                                int i2 = A01() ? 0 : 8;
                                viewFindViewById2.setVisibility(i2);
                                K09.A01(viewFindViewById2, this, 60);
                                this.A02 = viewFindViewById2;
                                TextView textView = (TextView) view.findViewById(R.id._name_removed__res_0x7f0b158c);
                                C273418w.A0G(this.A0D);
                                if (this.A04 != null) {
                                    if (!C1CO.A0C(36323663703790125L)) {
                                        C273418w.A0G(this.A0D);
                                        if (this.A04 != null) {
                                            int i3 = A01() ? 0 : 8;
                                            textView.setVisibility(i3);
                                            this.A03 = textView;
                                            View viewFindViewById3 = view.findViewById(R.id._name_removed__res_0x7f0b143d);
                                            C273418w.A0G(this.A0D);
                                            if (this.A04 != null) {
                                                if (!C1CO.A0C(36323663703790125L)) {
                                                    C273418w.A0G(this.A0D);
                                                    if (this.A04 != null) {
                                                        int i4 = A01() ? 8 : 0;
                                                        viewFindViewById3.setVisibility(i4);
                                                        K09.A01(viewFindViewById3, this, 61);
                                                        this.A00 = viewFindViewById3;
                                                        C34331dm c34331dm = (C34331dm) C272118f.A01(67365);
                                                        FbUserSession fbUserSession2 = this.A04;
                                                        if (fbUserSession2 != null) {
                                                            if (c34331dm.A03(fbUserSession2, 51)) {
                                                                C273418w.A0G(this.A0D);
                                                                if (this.A04 != null) {
                                                                    boolean z = C18N.A1X(C1CO.A08(), 36320502607856063L);
                                                                    View viewA0G = AbstractC22353AkE.A0G(view, R.id._name_removed__res_0x7f0b1535);
                                                                    viewA0G.setVisibility(z ? 0 : 8);
                                                                    LithoView lithoView = (LithoView) AbstractC22353AkE.A0G(view, R.id._name_removed__res_0x7f0b1536);
                                                                    Integer num = C0RG.A01;
                                                                    C2KC.A01(lithoView, num);
                                                                    lithoView.setVisibility(z ? 0 : 8);
                                                                    TextView textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b1187);
                                                                    if (textViewA0D != null) {
                                                                        AbstractC22355AkG.A16(textViewA0D, AbstractC165627oS.A0o(this.A0E));
                                                                    }
                                                                    if (z) {
                                                                        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
                                                                        C0M4 c0m4 = this.A0E.A00;
                                                                        AbstractC165617oR.A11(viewA0G, AbstractC22354AkF.A0i(c0m4).AeB());
                                                                        C480129k c480129kA05 = C29h.A05(c41681s6A0I);
                                                                        FbUserSession fbUserSession3 = this.A04;
                                                                        if (fbUserSession3 != null) {
                                                                            c480129kA05.A2P(fbUserSession3);
                                                                            MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
                                                                            C24750yX.A0G(migColorSchemeA0i, 0);
                                                                            c480129kA05.A2R(new C479829g(migColorSchemeA0i));
                                                                            c480129kA05.A2Q(new C42603KDx(this, 0));
                                                                            c480129kA05.A01.A0A = view.getResources().getString(2132024747);
                                                                            AbstractC165627oS.A1J(ComponentTree.A01(c480129kA05.A2N(), c41681s6A0I), lithoView, false);
                                                                            this.A09 = AbstractC22355AkG.A0H(466).A0Z(view, new C42541KBn(this));
                                                                            AbstractC272018e.A05(100923);
                                                                            fbUserSession = this.A04;
                                                                            if (fbUserSession != null) {
                                                                                C40616JLk c40616JLk = new C40616JLk(this);
                                                                                C42523KAv c42523KAv = new C42523KAv();
                                                                                c42523KAv.A05 = fbUserSession;
                                                                                c42523KAv.A0B = c40616JLk;
                                                                                c42523KAv.A07 = C273318u.A00(114886);
                                                                                c42523KAv.A0E = AnonymousClass001.A0t();
                                                                                c42523KAv.A0F = C18N.A10();
                                                                                c42523KAv.A06 = AbstractC93734aB.A0b();
                                                                                c42523KAv.A09 = new C42506KAe();
                                                                                Context context = view.getContext();
                                                                                c42523KAv.A00 = context;
                                                                                View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b0729);
                                                                                c42523KAv.A02 = viewRequireViewById;
                                                                                if (C18N.A1X(AbstractC93744aC.A0L(c42523KAv.A06), 36323663703790125L)) {
                                                                                    viewRequireViewById.setVisibility(8);
                                                                                }
                                                                                View viewA0M = AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b0421);
                                                                                C2KC.A01(viewA0M, num);
                                                                                K09.A01(viewA0M, c42523KAv, 62);
                                                                                c42523KAv.A03 = AbstractC36435HSq.A0k(view, R.id._name_removed__res_0x7f0b0422);
                                                                                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                                                                                MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
                                                                                c42523KAv.A0D = migColorScheme;
                                                                                c42523KAv.A01 = AbstractC22356AkH.A09(EnumC34131dQ.A4m, c45761zkA0O, migColorScheme);
                                                                                c42523KAv.A0G = AnonymousClass001.A1T(bundle);
                                                                                FbMapViewDelegate fbMapViewDelegateA00 = AbstractC40411JDg.A00(context, (FrameLayout) view.findViewById(R.id._name_removed__res_0x7f0b0d3c), fbUserSession, "msgr_location_sharing_map_e2ee");
                                                                                c42523KAv.A08 = fbMapViewDelegateA00;
                                                                                fbMapViewDelegateA00.A04(bundle);
                                                                                fbMapViewDelegateA00.A06(c42523KAv);
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                this.A07 = c42523KAv;
                                                                                HTL htlA0H = AbstractC22355AkG.A0H(464);
                                                                                if (this.A04 != null) {
                                                                                    this.A08 = htlA0H.A0Y(requireContext(), bundle, view, new C42539KBl(this), AbstractC93734aB.A1C(this.A0A));
                                                                                    ReqContext reqContextA04 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("ui_components"));
                                                                                    try {
                                                                                        C37744Hvw c37744Hvw = this.A05;
                                                                                        if (c37744Hvw == null) {
                                                                                            C24750yX.A0O("locationSharingPresenter");
                                                                                            throw C0RU.createAndThrow();
                                                                                        }
                                                                                        c37744Hvw.A09(bundle);
                                                                                        if (reqContextA04 != null) {
                                                                                            reqContextA04.close();
                                                                                            return;
                                                                                        }
                                                                                        return;
                                                                                    } catch (Throwable th) {
                                                                                        try {
                                                                                            throw th;
                                                                                        } catch (Throwable th2) {
                                                                                            C0GM.A00(reqContextA04, th);
                                                                                            throw th2;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        AbstractC272018e.A05(100923);
                                                                        fbUserSession = this.A04;
                                                                        if (fbUserSession != null) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
