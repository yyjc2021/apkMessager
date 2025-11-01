package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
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
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.HxR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37785HxR extends C62082rd implements InterfaceC44573Kyt, InterfaceC30063E7a, L0H {
    public static final String __redex_internal_original_name = "LocationSharingMapFragment";
    public View A00;
    public View A01;
    public View A02;
    public TextView A03;
    public FbUserSession A04;
    public C0M4 A05;
    public C37744Hvw A06;
    public InterfaceC44599KzJ A07;
    public KAX A08;
    public C42524KAw A09;
    public KAW A0A;
    public WeakReference A0B;
    public InterfaceC12750aj A0C;
    public boolean A0D;
    public boolean A0E;
    public C0M4 A0F;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x007b  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        boolean z;
        KAV kav;
        this.A04 = ECJ.A09(this);
        this.A0C = new C43226KbD(this, 4);
        this.A05 = C271918d.A00(99755);
        this.A0F = C271918d.A00(82532);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        ThreadKey threadKey = (ThreadKey) bundle2.getParcelable("thread_key");
        AnonymousClass066.A00(threadKey);
        String string = bundle2.getString(Property.SYMBOL_Z_ORDER_SOURCE);
        this.A0E = true;
        AbstractC272018e.A05(68277);
        FbUserSession fbUserSession = this.A04;
        AnonymousClass066.A00(fbUserSession);
        UserKey userKeyA0R = ThreadKey.A0R(threadKey);
        C24750yX.A0G(fbUserSession, 0);
        User userA00 = ((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(userKeyA0R);
        if (!AbstractC36437HSs.A1b(userA00 != null ? userA00.A2B : false)) {
            AnonymousClass066.A00(this.A04);
            z = C18N.A1X(C1CO.A08(), 36323663703724588L) ? false : true;
        }
        this.A0D = AbstractC36437HSs.A1b(z);
        AbstractC272018e.A05(115525);
        FbUserSession fbUserSession2 = this.A04;
        AnonymousClass066.A00(fbUserSession2);
        C79553mp c79553mp = (C79553mp) C1C7.A04(fbUserSession2, 68591);
        C24750yX.A0G(threadKey, 0);
        String strA0z = threadKey.A0z();
        C24750yX.A0C(strA0z);
        FbUserSession fbUserSession3 = this.A04;
        AnonymousClass066.A00(fbUserSession3);
        InterfaceC44599KzJ interfaceC44599KzJ = this.A07;
        try {
            if (((C54182bI) C41175JdP.A00.get()).A00(threadKey) && (ThreadKey.A0r(threadKey) || ThreadKey.A0a(threadKey))) {
                C4MP c4mp = (C4MP) AbstractC272018e.A05(463);
                Context contextRequireContext = requireContext();
                AbstractC272018e.A0F(c4mp);
                KAU kau = new KAU();
                kau.A00 = contextRequireContext;
                kau.A02 = fbUserSession3;
                kau.A01 = this;
                kau.A03 = interfaceC44599KzJ;
                kav = kau;
            } else {
                C4MP c4mp2 = (C4MP) AbstractC272018e.A05(462);
                Context contextRequireContext2 = requireContext();
                AbstractC272018e.A0F(c4mp2);
                KAV kav2 = new KAV();
                kav2.A03 = C271918d.A00(100932);
                kav2.A00 = contextRequireContext2;
                kav2.A02 = fbUserSession3;
                kav2.A01 = this;
                kav2.A04 = interfaceC44599KzJ;
                kav = kav2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            InterfaceC12750aj interfaceC12750aj = this.A0C;
            AnonymousClass066.A00(interfaceC12750aj);
            String str = ((UserKey) interfaceC12750aj.get()).f3830id;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c79553mp.A00;
            this.A06 = JDH.A00(kav, this, strA0z, string, "M_THREAD", __redex_internal_original_name, str, mobileConfigUnsafeContext.AxI(72624714405381836L), mobileConfigUnsafeContext.AxI(72624714405185225L), mobileConfigUnsafeContext.AxI(72624714405316299L), mobileConfigUnsafeContext.AxI(72624714405250762L), true);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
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
        C38760IXx c38760IXx;
        InterfaceC44599KzJ interfaceC44599KzJ;
        JB2 jb2 = this.A06.A0E;
        if (!(jb2 instanceof C38760IXx) || (interfaceC44599KzJ = (c38760IXx = (C38760IXx) jb2).A03) == null) {
            return;
        }
        interfaceC44599KzJ.D5a(c38760IXx.A00.getString(2132024742));
        interfaceC44599KzJ.Czt();
        interfaceC44599KzJ.D5u(false);
        if (c38760IXx.A01 != null) {
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c38760IXx.A00);
            c0a7A0L.A0L(c38760IXx.A01);
            c0a7A0L.A06();
            c38760IXx.A01 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
    @Override // p000X.InterfaceC44212Ksu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpr(JZ9 jz9) throws Resources.NotFoundException {
        String strA00;
        JYM jym = (JYM) JZ9.A00(jz9);
        boolean z = !jz9.A03;
        C24750yX.A0G(jym, 0);
        int i = jym.A04;
        int i2 = (i > 0 || i == -1) ? 1 : 0;
        boolean z2 = jym.A0B;
        if (i == -1) {
            strA00 = "";
        } else {
            C0M4 c0m4 = this.A05;
            AnonymousClass066.A00(c0m4);
            strA00 = ((JVJ) c0m4.get()).A00(TimeUnit.MINUTES.toMillis(i));
        }
        this.A01.setEnabled(z);
        this.A01.setClickable(z);
        this.A00.setEnabled(z);
        this.A00.setClickable(z);
        this.A02.setEnabled(z);
        this.A02.setClickable(z);
        if (z2) {
            this.A01.setVisibility(8);
            this.A02.setVisibility(8);
        } else {
            if (!this.A0D) {
                this.A01.setVisibility(8);
                this.A02.setVisibility(8);
                View view = this.A00;
                if (this.A0E) {
                    AnonymousClass066.A00(this.A04);
                    int i3 = C18N.A1X(C1CO.A08(), 36323663703724588L) ? 8 : 0;
                    view.setVisibility(i3);
                }
                this.A03.setVisibility(strA00.isEmpty() ? 8 : 0);
                this.A03.setText(strA00);
                this.A09.Cpr(jz9);
                this.A08.Cpr(jz9);
                this.A0A.Cpr(jz9);
            }
            this.A01.setVisibility(AbstractC36437HSs.A04(i2));
            this.A02.setVisibility(AbstractC165627oS.A01(i2));
        }
        this.A00.setVisibility(8);
        this.A03.setVisibility(strA00.isEmpty() ? 8 : 0);
        this.A03.setText(strA00);
        this.A09.Cpr(jz9);
        this.A08.Cpr(jz9);
        this.A0A.Cpr(jz9);
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        this.A07 = interfaceC44599KzJ;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A04;
        AnonymousClass066.A00(fbUserSession);
        AbstractC47207MeG.A00(fragmentActivityRequireActivity, intent, fbUserSession, i);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(33542695);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0392);
        C0DX.A08(-2136693962, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1199885532);
        this.A06.A08();
        C42524KAw c42524KAw = this.A09;
        AnonymousClass066.A00(this.A04);
        Map map = c42524KAw.A0P;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            ((JY2) itA0u.next()).A01();
        }
        map.clear();
        ViewPager2 viewPager2 = c42524KAw.A09;
        viewPager2.A05.A00.remove(c42524KAw.A0K);
        c42524KAw.A0E.A01();
        KAW kaw = this.A0A;
        ViewPager2 viewPager22 = kaw.A03;
        viewPager22.A05.A00.remove(kaw.A05);
        super.onDestroy();
        C0DX.A08(722545090, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-1596238329);
        ReqContext reqContextA04 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("ui_components"));
        try {
            this.A06.A0E();
            if (this.A09.A0E.A02 != null) {
                C0SN c0sn = QBX.A00;
                MapboxTTRC.cancel("maps_perf_logger_on_pause");
            }
            super.onPause();
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
            C0DX.A08(180964993, iA02);
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
            }
            C0DX.A08(1846519440, iA02);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-1330646411);
        ReqContext reqContextA04 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("ui_components"));
        try {
            super.onResume();
            this.A06.A0B();
            this.A09.A0E.A02();
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
            C0DX.A08(988697679, iA02);
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
            }
            C0DX.A08(-154948423, iA02);
            throw th;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        C37744Hvw c37744Hvw = this.A06;
        c37744Hvw.A0A("onSaveInstanceState", C18N.A1Z());
        bundle.putParcelable("location_sharing_presenter_state", C37744Hvw.A00(c37744Hvw));
        this.A09.A0E.A05(bundle);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0073  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i;
        super.onViewCreated(view, bundle);
        C0M4 c0m4 = this.A0F;
        AnonymousClass066.A00(c0m4);
        c0m4.get();
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b1526);
        viewRequireViewById.setVisibility(AbstractC165627oS.A01(this.A0D ? 1 : 0));
        Integer num = C0RG.A01;
        C2KC.A01(viewRequireViewById, num);
        view.requireViewById(R.id._name_removed__res_0x7f0b1527).setVisibility(0);
        View viewRequireViewById2 = view.requireViewById(R.id._name_removed__res_0x7f0b1525);
        this.A01 = viewRequireViewById2;
        viewRequireViewById2.setVisibility(AbstractC165627oS.A01(this.A0D ? 1 : 0));
        this.A01.setOnClickListener(new K09(this, 63));
        View viewRequireViewById3 = view.requireViewById(R.id._name_removed__res_0x7f0b143d);
        this.A00 = viewRequireViewById3;
        if (!this.A0D) {
            AnonymousClass066.A00(this.A04);
            i = C18N.A1X(C1CO.A08(), 36323663703724588L) ? 8 : 0;
        }
        viewRequireViewById3.setVisibility(i);
        this.A00.setOnClickListener(new K09(this, 64));
        TextView textViewA0B = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b158c);
        this.A03 = textViewA0B;
        textViewA0B.setVisibility(AbstractC165627oS.A01(this.A0D ? 1 : 0));
        C2KC.A01(this.A03, num);
        View viewRequireViewById4 = view.requireViewById(R.id._name_removed__res_0x7f0b158a);
        this.A02 = viewRequireViewById4;
        viewRequireViewById4.setVisibility(AbstractC165627oS.A01(this.A0D ? 1 : 0));
        this.A02.setOnClickListener(new K09(this, 65));
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b1535);
        AnonymousClass066.A00(viewFindViewById);
        viewFindViewById.setVisibility(AbstractC165627oS.A01(this.A0E ? 1 : 0));
        LithoView lithoView = (LithoView) view.requireViewById(R.id._name_removed__res_0x7f0b1536);
        C2KC.A01(lithoView, num);
        AnonymousClass066.A00(lithoView);
        lithoView.setVisibility(this.A0E ? 0 : 8);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        TextView textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b1187);
        if (textViewA0D != null) {
            AbstractC22355AkG.A16(textViewA0D, migColorScheme);
        }
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        AbstractC165617oR.A11(viewFindViewById, migColorScheme.AeB());
        C480129k c480129kA05 = C29h.A05(c41681s6A0I);
        FbUserSession fbUserSession = this.A04;
        AnonymousClass066.A00(fbUserSession);
        c480129kA05.A2P(fbUserSession);
        c480129kA05.A2R(new C479829g(migColorScheme));
        c480129kA05.A2Q(new C42603KDx(this, 1));
        c480129kA05.A01.A0A = AbstractC93744aC.A05(this).getString(2132024747);
        AbstractC165627oS.A1J(ComponentTree.A01(c480129kA05.A2N(), c41681s6A0I), lithoView, false);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(465);
        FbUserSession fbUserSession2 = this.A04;
        AnonymousClass066.A00(fbUserSession2);
        C40617JLl c40617JLl = new C40617JLl(this);
        AbstractC272018e.A0F(c4mp);
        try {
            C42524KAw c42524KAw = new C42524KAw();
            c42524KAw.A0F = new C42508KAg(c42524KAw);
            C271818c c271818cA0a = AbstractC36436HSr.A0a();
            c42524KAw.A0D = C271918d.A00(114886);
            c42524KAw.A0C = AbstractC93734aB.A0b();
            c42524KAw.A0P = AnonymousClass001.A0w();
            c42524KAw.A0O = C18N.A11();
            c42524KAw.A00 = -1;
            c42524KAw.A0M = true;
            c42524KAw.A0B = fbUserSession2;
            Context context = view.getContext();
            c42524KAw.A01 = context;
            C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 66203);
            C271918d c271918dA0J2 = AbstractC22352AkD.A0J(context, 115420);
            c42524KAw.A02 = context.getResources();
            c42524KAw.A0I = c40617JLl;
            c42524KAw.A0Q = bundle == null;
            View viewRequireViewById5 = view.requireViewById(R.id._name_removed__res_0x7f0b0421);
            c42524KAw.A07 = viewRequireViewById5;
            C2KC.A01(viewRequireViewById5, num);
            K09.A01(viewRequireViewById5, c42524KAw, 66);
            C45761zk c45761zk = (C45761zk) c271818cA0a.get();
            MigColorScheme migColorScheme2 = (MigColorScheme) c271918dA0J.get();
            C42537KBj c42537KBj = new C42537KBj();
            c42537KBj.A00 = c40617JLl;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C38767IYe c38767IYe = new C38767IYe();
            c38767IYe.A04 = ImmutableList.m410of();
            ((AbstractC37502Hrx) c38767IYe).A00 = context;
            ((AbstractC37502Hrx) c38767IYe).A01 = c45761zk;
            c38767IYe.A03 = migColorScheme2;
            c38767IYe.A02 = c42537KBj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42524KAw.A0J = c38767IYe;
            C37630Hu4 c37630Hu4 = new C37630Hu4();
            c37630Hu4.A00 = c40617JLl;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42524KAw.A0K = c37630Hu4;
            ViewPager2 viewPager2 = (ViewPager2) view.requireViewById(R.id._name_removed__res_0x7f0b1476);
            c42524KAw.A09 = viewPager2;
            viewPager2.A07(c37630Hu4);
            viewPager2.A06(c38767IYe);
            viewPager2.A01 = 1;
            viewPager2.A04.requestLayout();
            int iA0A = AbstractC36436HSr.A0A(context.getResources());
            K39 k39 = new K39();
            if (iA0A < 0) {
                throw AnonymousClass001.A0L("Margin must be non-negative");
            }
            k39.A00 = iA0A;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            viewPager2.A08(k39);
            View viewRequireViewById6 = view.requireViewById(R.id._name_removed__res_0x7f0b1538);
            c42524KAw.A04 = viewRequireViewById6;
            C2KC.A01(viewRequireViewById6, num);
            K09.A01(viewRequireViewById6, c42524KAw, 67);
            c42524KAw.A06 = view.findViewById(R.id._name_removed__res_0x7f0b0ca6);
            c42524KAw.A05 = view.requireViewById(R.id._name_removed__res_0x7f0b0729);
            c42524KAw.A08 = AbstractC36435HSq.A0k(view, R.id._name_removed__res_0x7f0b0422);
            c42524KAw.A03 = AbstractC22356AkH.A09(EnumC34131dQ.A4m, (C45761zk) c271818cA0a.get(), (MigColorScheme) c271918dA0J.get());
            ((J7E) c271918dA0J2.get()).A00();
            FbMapViewDelegate fbMapViewDelegateA00 = AbstractC40411JDg.A00(context, (FrameLayout) view.findViewById(R.id._name_removed__res_0x7f0b0d3c), fbUserSession2, "msgr_location_sharing_map_expanded");
            c42524KAw.A0E = fbMapViewDelegateA00;
            fbMapViewDelegateA00.A04(bundle);
            fbMapViewDelegateA00.A06(c42524KAw);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A09 = c42524KAw;
            HTL htlA0H = AbstractC22355AkG.A0H(464);
            AnonymousClass066.A00(this.A04);
            this.A08 = htlA0H.A0Y(requireContext(), bundle, view, new C42540KBm(this), this.A0B);
            this.A0A = AbstractC36435HSq.A0s(466).A0Z(view, new C42542KBo(this));
            ReqContext reqContextA04 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("ui_components"));
            try {
                this.A06.A09(bundle);
                if (reqContextA04 != null) {
                    reqContextA04.close();
                }
            } catch (Throwable th) {
                if (reqContextA04 != null) {
                    try {
                        reqContextA04.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            AbstractC272018e.A0D();
            throw th3;
        }
    }
}
