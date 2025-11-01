package p000X;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.6aV */
/* loaded from: classes4.dex */
public final class C136426aV extends C62082rd implements InterfaceC44599KzJ, C4CL, CallerContextable {
    public static final C53F A0Z;
    public static final C29T A0a = C29T.A0C;
    public static final String __redex_internal_original_name = "ExtensionContainerFragment";
    public int A00;
    public int A01;
    public int A02;
    public Uri A04;
    public View.OnLayoutChangeListener A05;
    public View A06;
    public View A07;
    public View A08;
    public View A09;
    public FbUserSession A0A;
    public LithoView A0B;
    public InterfaceC162367ic A0C;
    public C7XV A0D;
    public C206839rS A0E;
    public G50 A0F;
    public C202509j4 A0G;
    public ExtensionParams A0H;
    public ThreadViewColorScheme A0I;
    public String A0J;
    public WeakReference A0K;
    public boolean A0L;
    public View A0N;
    public C4CL A0O;
    public C41161r5 A0P;
    public C126485xT A0Q;
    public boolean A0R;
    public final C273418w A0V = C273518x.A00(16710);
    public final C273418w A0S = C273518x.A00(49248);
    public final C273418w A0W = C273318u.A00(65802);
    public final C273418w A0U = C27791Ba.A01(this, 131209);
    public final C273418w A0T = C273518x.A00(65727);
    public final Set A0X = AnonymousClass001.A0x();
    public final Set A0Y = AnonymousClass001.A0x();
    public int A0M = 2;
    public int A03 = -1;

    static {
        C53G c53gA00 = C53T.A00(C53F.A0P);
        ((HTF) c53gA00).A05 = C53V.A05;
        A0Z = new C53F(c53gA00);
    }

    private final C24664BjR A01(MigColorScheme migColorScheme) throws Resources.NotFoundException {
        String strA0k = this.A0J;
        if (strA0k == null) {
            strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(this), A1X().A02);
        }
        C29T c29t = A0a;
        C29V c29v = C29V.A09;
        FbUserSession fbUserSession = this.A0A;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        int i = this.A0M;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        C24750yX.A0G(c29t, 3);
        C24664BjR c24664BjR = new C24664BjR();
        c24664BjR.A05 = migColorScheme;
        c24664BjR.A06 = strA0k;
        c24664BjR.A04 = c29t;
        c24664BjR.A03 = c29v;
        c24664BjR.A02 = fbUserSession;
        c24664BjR.A01 = truncateAt;
        c24664BjR.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24664BjR;
    }

    private final void A02() throws Resources.NotFoundException {
        C41681s6 c41681s6;
        LithoView lithoView = this.A0B;
        if (lithoView == null || (c41681s6 = lithoView.A0A) == null) {
            return;
        }
        A03(c41681s6);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A03(C41681s6 c41681s6) throws Resources.NotFoundException {
        MigColorScheme migColorSchemeA00;
        C1GB c1gbA2N;
        Integer numValueOf;
        MigColorScheme migColorSchemeA002;
        MigColorScheme migColorSchemeA003;
        ThreadViewColorScheme threadViewColorScheme;
        InterfaceC36401HRb kee;
        ThreadViewColorScheme threadViewColorScheme2 = this.A0I;
        if (threadViewColorScheme2 == null || (migColorSchemeA00 = threadViewColorScheme2.A0E) == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        FbUserSession fbUserSession = this.A0A;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        c93994adA05.A2P(fbUserSession);
        c93994adA05.A2R(migColorSchemeA00);
        C93974ab c93974ab = c93994adA05.A01;
        c93974ab.A0G = false;
        if (this.A0R) {
            c93994adA05.A2Q(A01(migColorSchemeA00));
            c93994adA05.A2S(EnumC34121dP.A02);
            c93974ab.A0G = true;
            kee = new KEE(this);
        } else {
            Uri uriA00 = this.A04;
            if (uriA00 == null) {
                int i = this.A03;
                if (i != -1) {
                    uriA00 = C0CP.A00(i);
                } else if (A1X().A01 != -1) {
                    i = A1X().A01;
                    uriA00 = C0CP.A00(i);
                } else {
                    uriA00 = null;
                }
            }
            ExtensionIconModel extensionIconModel = A1X().A04;
            if (uriA00 != null) {
                C53E c53eA06 = C53C.A06(c41681s6);
                c53eA06.A2T(AbstractC93744aC.A0C(this));
                c53eA06.A2P(uriA00);
                c53eA06.A2R(A0Z);
                c53eA06.A0a(28.0f);
                c53eA06.A0p(28.0f);
                c53eA06.A1s(AnonymousClass277.RIGHT, 12.0f);
                c53eA06.A1s(AnonymousClass277.LEFT, 8.0f);
                Resources resourcesA05 = AbstractC93744aC.A05(this);
                String strA0k = this.A0J;
                if (strA0k == null) {
                    strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(this), A1X().A02);
                }
                String strA0l = AbstractC93744aC.A0l(resourcesA05, strA0k, 2132022442);
                C24750yX.A0C(strA0l);
                c53eA06.A2L(strA0l);
                c53eA06.A0D();
                c1gbA2N = c53eA06.A00;
            } else if (extensionIconModel != null) {
                EnumC84673wg enumC84673wg = extensionIconModel.A02;
                if (enumC84673wg != null) {
                    ThreadViewColorScheme threadViewColorScheme3 = this.A0I;
                    if (threadViewColorScheme3 == null || (migColorSchemeA003 = threadViewColorScheme3.A0E) == null) {
                        migColorSchemeA003 = LightColorScheme.A00();
                    }
                    numValueOf = Integer.valueOf(migColorSchemeA003.CsG(enumC84673wg));
                } else {
                    int i2 = extensionIconModel.A00;
                    numValueOf = Integer.valueOf(i2);
                    if (i2 == 0) {
                        numValueOf = null;
                    }
                }
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                C45761zk c45761zk = (C45761zk) C273418w.A0D(this.A0V);
                if (this.A0A == null) {
                    throw AnonymousClass001.A0O();
                }
                EnumC34141dR enumC34141dR = extensionIconModel.A01;
                C2JK c2jk = C2JK.SIZE_32;
                ThreadViewColorScheme threadViewColorScheme4 = this.A0I;
                if (threadViewColorScheme4 == null || (migColorSchemeA002 = threadViewColorScheme4.A0E) == null) {
                    migColorSchemeA002 = LightColorScheme.A00();
                }
                c49312FhA05.A2S(c45761zk.A08(enumC34141dR, c2jk, migColorSchemeA002.AYk()));
                c49312FhA05.A1Q(numValueOf != null ? AbstractC50172Iv.A05(C0CS.A03(C18N.A0F(c41681s6.A0C), 14.0f), numValueOf.intValue()) : null);
                c49312FhA05.A0a(28.0f);
                c49312FhA05.A0p(28.0f);
                c49312FhA05.A1s(AnonymousClass277.RIGHT, 12.0f);
                c49312FhA05.A1s(AnonymousClass277.LEFT, 8.0f);
                Resources resourcesA052 = AbstractC93744aC.A05(this);
                String strA0k2 = this.A0J;
                if (strA0k2 == null) {
                    strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A05(this), A1X().A02);
                }
                String strA0l2 = AbstractC93744aC.A0l(resourcesA052, strA0k2, 2132022442);
                C24750yX.A0C(strA0l2);
                c49312FhA05.A2L(strA0l2);
                c1gbA2N = c49312FhA05.A2N();
            } else {
                C0NH c0nhA06 = C273418w.A06(this.A0T);
                EnumC32538FOo enumC32538FOo = A1X().A06;
                c1gbA2N = null;
                c0nhA06.DBR(__redex_internal_original_name, AbstractC10760Rg.A0Z("Title icon not specified for extension: ", enumC32538FOo != null ? enumC32538FOo._name : null));
                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A00.A2U();
                anonymousClass273A00.A2P(c1gbA2N);
                threadViewColorScheme = this.A0I;
                if (threadViewColorScheme != null || (migColorSchemeA00 = threadViewColorScheme.A0E) == null) {
                    MigColorScheme migColorSchemeA004 = LightColorScheme.A00();
                }
                anonymousClass273A00.A2P(A01(migColorSchemeA004));
                c93994adA05.A2Q(anonymousClass273A00.A00);
                c93994adA05.A2S(EnumC34121dP.A06);
                kee = InterfaceC36401HRb.A01;
            }
            C24750yX.A0C(c1gbA2N);
            AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A002.A2U();
            anonymousClass273A002.A2P(c1gbA2N);
            threadViewColorScheme = this.A0I;
            if (threadViewColorScheme != null) {
                MigColorScheme migColorSchemeA0042 = LightColorScheme.A00();
                anonymousClass273A002.A2P(A01(migColorSchemeA0042));
                c93994adA05.A2Q(anonymousClass273A002.A00);
                c93994adA05.A2S(EnumC34121dP.A06);
                kee = InterfaceC36401HRb.A01;
            }
        }
        c93994adA05.A2T(kee);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float dimensionPixelSize = AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
        gradientDrawable.setCornerRadii(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(migColorSchemeA00.AlR());
        c93994adA05.A1Q(gradientDrawable);
        c93974ab.A02 = migColorSchemeA00.BCP();
        c93994adA05.A2W(false);
        int i3 = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ(c41681s6.A0P(2132022443));
        c141436jZ.A06 = migColorSchemeA00;
        c141436jZ.A0A = !this.A0R;
        c141436jZ.A00 = A1X().A00 == -1 ? ((C45761zk) C273418w.A0D(this.A0V)).A04(EnumC34131dQ.A2K) : A1X().A00;
        c141436jZ.A04 = new Gw2(this, 0);
        c93994adA05.A2U(new C114015Wm(c141436jZ));
        LithoView lithoView = this.A0B;
        if (lithoView != null) {
            lithoView.A11(c93994adA05.A2N());
        }
        View view = this.A0N;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final boolean A04() {
        return A1X().A0A && A1X().A07 != null && A1Z();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A0A = C18P.A0L(this);
        this.A0E = (C206839rS) AbstractC272018e.A05(67125);
        this.A0G = (C202509j4) AbstractC272018e.A05(67126);
        this.A0Q = (C126485xT) AbstractC272018e.A05(67558);
    }

    public final ExtensionParams A1X() {
        ExtensionParams extensionParams = this.A0H;
        if (extensionParams != null) {
            return extensionParams;
        }
        C24750yX.A0O("extensionParams");
        throw C0RU.createAndThrow();
    }

    public final void A1Y(InterfaceC36288HMo interfaceC36288HMo) {
        getChildFragmentManager().A0a("extension_content_container");
        View view = this.A08;
        int translationY = view != null ? (int) view.getTranslationY() : 0;
        Object systemService = requireContext().getSystemService("window");
        C24750yX.A0K(systemService, AbstractC165597oP.A00(25));
        Point point = new Point();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getSize(point);
        }
        int i = point.y;
        HVz hVz = new HVz(this, interfaceC36288HMo, 0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(translationY, i);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addUpdateListener(new C42056Juh(this, translationY, i));
        valueAnimatorOfInt.addListener(hVz);
        C0ID.A00(valueAnimatorOfInt);
    }

    @NeverInline
    public final boolean A1Z() {
        return A1X().A05 == EnumC32436FKd.A02 || A1X().A05 == EnumC32436FKd.A03;
    }

    public final boolean A1a() {
        C41161r5 c41161r5 = this.A0P;
        if (c41161r5 != null && c41161r5.A07()) {
            return true;
        }
        Set set = this.A0X;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((InterfaceC44573Kyt) it.next()).Bqr()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC44599KzJ
    public void AOh(InterfaceC36288HMo interfaceC36288HMo, Integer num) {
        InterfaceC44599KzJ interfaceC44599KzJAnR;
        C24750yX.A0G(num, 0);
        InterfaceC162367ic interfaceC162367ic = this.A0C;
        if (interfaceC162367ic == null || (interfaceC44599KzJAnR = interfaceC162367ic.AnR()) == null) {
            return;
        }
        interfaceC44599KzJAnR.AOh(interfaceC36288HMo, num);
    }

    @Override // p000X.C44B
    public Map Ail() {
        String strName;
        HashMap mapA0w = AnonymousClass001.A0w();
        C4CL c4cl = this.A0O;
        if (c4cl != null) {
            Map mapAil = c4cl.Ail();
            if (mapAil != null) {
                return mapAil;
            }
        } else {
            EnumC32538FOo enumC32538FOo = A1X().A06;
            if (enumC32538FOo == null || (strName = enumC32538FOo.name()) == null) {
                strName = "";
            }
            mapA0w.put(__redex_internal_original_name, AbstractC10760Rg.A0Z("no debug info data for current extension ", strName));
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC44599KzJ
    public void CvE(C5QV c5qv, Message message, boolean z) {
        InterfaceC44599KzJ interfaceC44599KzJAnR;
        C24750yX.A0G(c5qv, 1);
        InterfaceC162367ic interfaceC162367ic = this.A0C;
        if (interfaceC162367ic == null || (interfaceC44599KzJAnR = interfaceC162367ic.AnR()) == null) {
            return;
        }
        interfaceC44599KzJAnR.CvE(c5qv, message, z);
    }

    @Override // p000X.InterfaceC44599KzJ
    public void Czr(Uri uri) throws Resources.NotFoundException {
        if (uri.equals(this.A04) && this.A03 == -1) {
            return;
        }
        this.A04 = uri;
        this.A03 = -1;
        A02();
    }

    @Override // p000X.InterfaceC44599KzJ
    public void Czt() throws Resources.NotFoundException {
        if (2132412412 == this.A03 && this.A04 == null) {
            return;
        }
        this.A03 = C01892.msgr_ic_menu_location_s;
        this.A04 = null;
        A02();
    }

    @Override // p000X.InterfaceC44599KzJ
    public void D5a(String str) throws Resources.NotFoundException {
        C24750yX.A0G(str, 0);
        if (str.equals(this.A0J)) {
            return;
        }
        this.A0J = str;
        A02();
    }

    @Override // p000X.InterfaceC44599KzJ
    public void D5c() throws Resources.NotFoundException {
        if (1 != this.A0M) {
            this.A0M = 1;
            A02();
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void D5u(boolean z) throws Resources.NotFoundException {
        if (z != this.A0R) {
            this.A0R = z;
            A02();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (fragment instanceof InterfaceC30063E7a) {
            ((InterfaceC30063E7a) fragment).Cwr(this);
        }
        if (fragment instanceof InterfaceC44573Kyt) {
            this.A0X.add(fragment);
        }
        if (fragment instanceof C4CL) {
            this.A0O = (C4CL) fragment;
        }
        if (fragment instanceof InterfaceC30064E7b) {
            InterfaceC30064E7b interfaceC30064E7b = (InterfaceC30064E7b) fragment;
            this.A0Y.add(interfaceC30064E7b);
            ThreadViewColorScheme threadViewColorScheme = this.A0I;
            if (threadViewColorScheme != null) {
                interfaceC30064E7b.Ca3(threadViewColorScheme);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1417008598);
        C24750yX.A0G(layoutInflater, 0);
        Object obj = requireArguments().get("params");
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.extensions.common.ExtensionParams");
        ExtensionParams extensionParams = (ExtensionParams) obj;
        C24750yX.A0G(extensionParams, 0);
        this.A0H = extensionParams;
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01e7, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C0DX.A08(-1847564093, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1218436983);
        this.A0X.clear();
        View view = this.A06;
        if (view != null) {
            View.OnLayoutChangeListener onLayoutChangeListener = this.A05;
            if (onLayoutChangeListener == null) {
                C24750yX.A0O("containerOnLayoutChangeListener");
                throw C0RU.createAndThrow();
            }
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        this.A0C = null;
        super.onDestroy();
        C0DX.A08(1987791281, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ViewParent parent;
        int iA02 = C0DX.A02(-1271115692);
        View view = this.mView;
        if (view != null && (parent = view.getParent()) != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(view);
        }
        C41161r5 c41161r5 = this.A0P;
        if (c41161r5 != null) {
            c41161r5.A06();
        }
        this.A0N = null;
        this.A06 = null;
        this.A08 = null;
        this.A07 = null;
        this.A09 = null;
        super.onDestroyView();
        C0DX.A08(810246969, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int i;
        int iA02 = C0DX.A02(656895865);
        super.onPause();
        if (A04()) {
            if (this.A0Q != null) {
                FbUserSession fbUserSession = this.A0A;
                if (fbUserSession == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A08(514115179, iA02);
                    throw illegalStateExceptionA0O;
                }
                ((C4uf) C1C7.A05(fbUserSession, 49198)).A05(AbstractC104354uk.A05, false);
            }
            C7XV c7xv = this.A0D;
            if (c7xv != null) {
                ((C1073852p) C273418w.A0D(this.A0S)).A00.remove(c7xv);
            }
            i = -1043175912;
        } else {
            i = -1209216203;
        }
        C0DX.A08(i, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        int iA02 = C0DX.A02(1980093049);
        super.onResume();
        if (A04()) {
            if (this.A0Q != null) {
                FbUserSession fbUserSession = this.A0A;
                if (fbUserSession == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A08(1702672730, iA02);
                    throw illegalStateExceptionA0O;
                }
                ((C4uf) C1C7.A05(fbUserSession, 49198)).A05(AbstractC104354uk.A05, true);
            }
            C7XV c7xv = this.A0D;
            if (c7xv != null) {
                ((C1073852p) C273418w.A0D(this.A0S)).A00.add(c7xv);
            }
            i = -1754403049;
        } else {
            i = 159636811;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("color_scheme", this.A0I);
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x0224, code lost:
    
        AOh(null, p000X.C0RG.A0C);
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x024a  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ThreadViewColorScheme threadViewColorScheme;
        MigColorScheme migColorSchemeA00;
        Display defaultDisplay;
        C62082rd c62082rdAnQ;
        String str;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("color_scheme");
            C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme");
            threadViewColorScheme = (ThreadViewColorScheme) parcelable;
        } else {
            threadViewColorScheme = A1X().A08;
        }
        if (threadViewColorScheme != null && !C24750yX.areEqual(this.A0I, threadViewColorScheme)) {
            this.A0I = threadViewColorScheme;
            Iterator it = this.A0Y.iterator();
            while (it.hasNext()) {
                ((InterfaceC30064E7b) it.next()).Ca3(threadViewColorScheme);
            }
            LithoView lithoView = this.A0B;
            if (lithoView != null) {
                C41681s6 c41681s6 = lithoView.A0A;
                C24750yX.A0C(c41681s6);
                A03(c41681s6);
            }
        }
        this.A0N = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b07f0);
        this.A0B = (LithoView) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b07ef);
        A02();
        View viewA02 = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b07f8);
        this.A08 = viewA02;
        viewA02.setImportantForAccessibility(2);
        View viewA022 = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b07f2);
        this.A09 = viewA022;
        AbstractC93744aC.A18(viewA022, this, 3);
        View viewA023 = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b07f1);
        this.A07 = viewA023;
        ThreadViewColorScheme threadViewColorScheme2 = this.A0I;
        if (threadViewColorScheme2 == null || (migColorSchemeA00 = threadViewColorScheme2.A0E) == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        viewA023.setBackground(new ColorDrawable(migColorSchemeA00.AlR()));
        View viewA024 = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b07f7);
        this.A06 = viewA024;
        C24750yX.A0K(viewA024, AbstractC165597oP.A00(54));
        this.A0P = C41161r5.A02((ViewGroup) viewA024, getChildFragmentManager(), null);
        TypedValue typedValue = new TypedValue();
        this.A00 = requireContext().getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040014, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, C18O.A08(requireContext())) : 0;
        this.A02 = AbstractC93744aC.A05(this).getDimensionPixelOffset(C01882._name_removed__res_0x7f190085);
        this.A01 = AbstractC93744aC.A05(this).getDimensionPixelOffset(R.dimen._name_removed__res_0x7f070013);
        int i = A1Z() ? -1 : -2;
        View view2 = this.A08;
        if (view2 != null && (layoutParams2 = view2.getLayoutParams()) != null) {
            layoutParams2.height = i;
        }
        View view3 = this.A07;
        if (view3 != null && (layoutParams = view3.getLayoutParams()) != null) {
            layoutParams.height = i;
        }
        ViewOnLayoutChangeListenerC36489HVh viewOnLayoutChangeListenerC36489HVh = new ViewOnLayoutChangeListenerC36489HVh(this, 0);
        this.A05 = viewOnLayoutChangeListenerC36489HVh;
        viewA024.addOnLayoutChangeListener(viewOnLayoutChangeListenerC36489HVh);
        View viewA025 = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b07f4);
        C24750yX.A0K(viewA025, "null cannot be cast to non-null type android.view.ViewStub");
        C43961wV c43961wVA00 = C43961wV.A00((ViewStub) viewA025);
        if (!A04()) {
            if (bundle == null) {
            }
            Object systemService = requireContext().getSystemService("window");
            C24750yX.A0K(systemService, AbstractC165597oP.A00(25));
            Point point = new Point();
            defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
            }
            int i2 = point.y;
            HW4 hw4 = new HW4(i2, 0, this);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, 0);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.addUpdateListener(new C42056Juh(this, i2, 0));
            valueAnimatorOfInt.addListener(hw4);
            C0ID.A00(valueAnimatorOfInt);
            return;
        }
        View viewA026 = c43961wVA00.A02();
        ViewGroup.LayoutParams layoutParams3 = viewA026.getLayoutParams();
        C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
        int iMax = 0;
        if (A1W()) {
            marginLayoutParams.topMargin = iMax;
            viewA026.setLayoutParams(marginLayoutParams);
            if (this.A0G != null) {
                FbUserSession fbUserSession = this.A0A;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0O();
                }
                Fv6 fv6 = new Fv6(this);
                G50 g50 = new G50();
                g50.A01 = fbUserSession;
                g50.A04 = c43961wVA00;
                g50.A02 = fv6;
                g50.A00 = new ViewOnClickListenerC34479Ga9(g50, 4);
                g50.A06 = (ExecutorService) C272118f.A01(16421);
                g50.A05 = new RunnableC35971H9r(g50);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0F = g50;
                this.A0D = new C7XV(this);
                if (bundle == null) {
                    C206839rS c206839rS = this.A0E;
                    if (c206839rS == null) {
                        str = "extensionFactory";
                    } else {
                        if (this.A0A == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ExtensionParams extensionParamsA1X = A1X();
                        WeakReference weakReference = this.A0K;
                        EnumC32538FOo enumC32538FOo = extensionParamsA1X.A06;
                        Iterator it2 = ((Set) c206839rS.A00.getValue()).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                ((C0NH) c206839rS.A01.getValue()).DBR("ExtensionFactory", AnonymousClass001.A0Z(enumC32538FOo, "Could not find ExtensionCreator for type ", AnonymousClass001.A0k()));
                                break;
                            }
                            InterfaceC164217lm interfaceC164217lm = (InterfaceC164217lm) it2.next();
                            if (enumC32538FOo == interfaceC164217lm.AnS()) {
                                Parcelable parcelable2 = extensionParamsA1X.A03;
                                if ((weakReference == null || (c62082rdAnQ = interfaceC164217lm.AnT(parcelable2, weakReference)) == null) && (c62082rdAnQ = interfaceC164217lm.AnQ(parcelable2)) == null) {
                                    break;
                                }
                                C0A7 c0a7 = new C0A7(getChildFragmentManager());
                                c0a7.A0T(c62082rdAnQ, "extension_content_container", R.id._name_removed__res_0x7f0b07f1);
                                c0a7.A06();
                            }
                        }
                    }
                }
                Object systemService2 = requireContext().getSystemService("window");
                C24750yX.A0K(systemService2, AbstractC165597oP.A00(25));
                Point point2 = new Point();
                defaultDisplay = ((WindowManager) systemService2).getDefaultDisplay();
                if (defaultDisplay != null) {
                    defaultDisplay.getSize(point2);
                }
                int i22 = point2.y;
                HW4 hw42 = new HW4(i22, 0, this);
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i22, 0);
                valueAnimatorOfInt2.setDuration(250L);
                valueAnimatorOfInt2.addUpdateListener(new C42056Juh(this, i22, 0));
                valueAnimatorOfInt2.addListener(hw42);
                C0ID.A00(valueAnimatorOfInt2);
                return;
            }
            str = "extensionNotificationControllerProvider";
        } else if (AbstractC93744aC.A05(this).getConfiguration().orientation == 2) {
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.rightMargin = this.A01;
            viewA026.setLayoutParams(marginLayoutParams);
            if (this.A0G != null) {
            }
        } else {
            iMax = (int) Math.max(this.A02 - AbstractC93744aC.A05(this).getDimensionPixelOffset(C01882._name_removed__res_0x7f190039), 0.0d);
            marginLayoutParams.topMargin = iMax;
            viewA026.setLayoutParams(marginLayoutParams);
            if (this.A0G != null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
