package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* renamed from: X.2rd */
/* loaded from: classes2.dex */
public class C62082rd extends AbstractC883449r implements InterfaceC879547v, C4Le, InterfaceC872444a, C0N3 {
    public static final String __redex_internal_original_name = "FbFragment";
    public ViewModelProvider.Factory mDefaultFactory;
    public FbUserSession mFbUserSession;
    public C40091ox mFragmentVisibilityDetector;
    public InterfaceC75283cn mListenerDispatcher;
    public final C33871cv mContextInjectionHelper = new C33871cv();
    public final C0M4 mNavigationObserver = C271818c.A00(65952);
    public final C0M4 mBundleSizeChecker = C271818c.A00(115371);
    public final C0M4 mFragmentVisibilityDetectorProvider = C271918d.A00(67677);
    public final C0M4 mPermalinkDialogActivityResultListener = new C27801Bb(this, 68407);

    public static Resources A0S(Fragment fragment) {
        return fragment.requireContext().getResources();
    }

    public static Drawable A0T(EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl, C45761zk c45761zk, C0K4 c0k4) {
        return c45761zk.A0B(enumC34131dQ, enumC45771zl, ((MigColorScheme) c0k4.getValue()).AYk());
    }

    public static View A0U(Fragment fragment, int i) {
        return AbstractC07540Bh.A02(fragment.mView, i);
    }

    @NeverInline
    public static Iterator A0V(C1d7 c1d7) {
        return c1d7.A02.iterator();
    }

    public static void A0W(View view, final Object obj, final int i) {
        view.setOnClickListener(new View.OnClickListener(obj, i) { // from class: X.3N7

            /* renamed from: $t */
            public final int f299$t;
            public final Object A00;

            {
                this.f299$t = i;
                this.A00 = obj;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int iA05;
                int i2;
                switch (this.f299$t) {
                    case 0:
                        iA05 = C0DX.A05(498692398);
                        C2C0 c2c0 = (C2C0) this.A00;
                        C41799Jnm c41799JnmA0B = C18Q.A0B(c2c0.A08);
                        c41799JnmA0B.A04 = !c41799JnmA0B.A04;
                        R7L r7l = c41799JnmA0B.A01;
                        if (r7l != null) {
                            r7l.A06();
                            C2C0.A02(c2c0);
                            i2 = 1082083166;
                            C0DX.A0B(i2, iA05);
                            return;
                        }
                        break;
                    case 1:
                        iA05 = C0DX.A05(-1125339785);
                        C2C0 c2c02 = (C2C0) this.A00;
                        C0K4 c0k4 = c2c02.A08;
                        if (!C18Q.A0B(c0k4).A04) {
                            C18Q.A0B(c0k4).A00();
                            C2C0.A02(c2c02);
                        }
                        i2 = 74900138;
                        C0DX.A0B(i2, iA05);
                        return;
                    case 2:
                        iA05 = C0DX.A05(1917299411);
                        C2C0 c2c03 = (C2C0) this.A00;
                        C18Q.A0B(c2c03.A08).A01();
                        C2C0.A03(c2c03);
                        i2 = 831228380;
                        C0DX.A0B(i2, iA05);
                        return;
                    case 3:
                        iA05 = C0DX.A05(796580238);
                        C48562By c48562By = (C48562By) this.A00;
                        C41799Jnm c41799JnmA0B2 = C18Q.A0B(c48562By.A09);
                        c41799JnmA0B2.A04 = !c41799JnmA0B2.A04;
                        R7L r7l2 = c41799JnmA0B2.A01;
                        if (r7l2 != null) {
                            r7l2.A06();
                            C48562By.A02(c48562By);
                            i2 = -654844610;
                            C0DX.A0B(i2, iA05);
                            return;
                        }
                        break;
                    case 4:
                        iA05 = C0DX.A05(-1881450198);
                        C48562By c48562By2 = (C48562By) this.A00;
                        C0K4 c0k42 = c48562By2.A09;
                        if (!C18Q.A0B(c0k42).A04) {
                            C18Q.A0B(c0k42).A00();
                            C48562By.A02(c48562By2);
                        }
                        i2 = -370015823;
                        C0DX.A0B(i2, iA05);
                        return;
                    case 5:
                        iA05 = C0DX.A05(-637054909);
                        C48562By c48562By3 = (C48562By) this.A00;
                        C18Q.A0B(c48562By3.A09).A01();
                        C48562By.A03(c48562By3);
                        i2 = -228174731;
                        C0DX.A0B(i2, iA05);
                        return;
                    default:
                        iA05 = C0DX.A05(-326311630);
                        C45411z9 c45411z9 = (C45411z9) this.A00;
                        ((Handler) C273418w.A0D(c45411z9.A02)).post(new KSN(c45411z9));
                        i2 = 113158026;
                        C0DX.A0B(i2, iA05);
                        return;
                }
                C24750yX.A0O("liteCameraController");
                throw C0RU.createAndThrow();
            }
        });
    }

    @Override // p000X.AbstractC883449r
    public void A17() {
        try {
            C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), -1224123435);
                            c4gk.C05(c1d7.A00);
                            C02M.A00(-1982028942);
                        } catch (Throwable th) {
                            C02M.A00(-1596069663);
                            throw th;
                        }
                    }
                    c1d7.A01 = true;
                }
            }
            C02M.A00(-19207192);
        } catch (Throwable th2) {
            C02M.A00(547620585);
            throw th2;
        }
    }

    @Override // p000X.AbstractC883449r
    public void A18() {
        try {
            C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), 1680316162);
                            c4gk.Bon(c1d7.A00);
                            C02M.A00(949217015);
                        } finally {
                        }
                    }
                }
            }
            C02M.A00(1801962505);
        } catch (Throwable th) {
            C02M.A00(-335802921);
            throw th;
        }
    }

    @Override // p000X.AbstractC883449r
    public void A19() {
        try {
            C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    for (C4GK c4gk : c1d7.A02) {
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), -250984060);
                            c4gk.CJL(c1d7.A00);
                            C02M.A00(2020434297);
                        } finally {
                        }
                    }
                }
            }
            C40091ox c40091ox = this.mFragmentVisibilityDetector;
            if (c40091ox != null) {
                c40091ox.A00();
            }
            C02M.A00(2132537714);
        } catch (Throwable th) {
            C02M.A00(1644876778);
            throw th;
        }
    }

    @Override // p000X.AbstractC883449r
    public void A1A() {
        try {
            C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), 2066915234);
                            c4gk.CQa(c1d7.A00);
                            C02M.A00(1682926694);
                        } finally {
                        }
                    }
                }
            }
            C40091ox c40091ox = this.mFragmentVisibilityDetector;
            if (c40091ox != null) {
                c40091ox.A00();
            }
            C02M.A00(-540164819);
        } catch (Throwable th) {
            C02M.A00(518041576);
            throw th;
        }
    }

    @Override // p000X.AbstractC883449r
    public void A1B() {
        try {
            C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), -1450645283);
                            c4gk.CVk(c1d7.A00);
                            C02M.A00(648095559);
                        } finally {
                        }
                    }
                }
            }
            C02M.A00(1341449629);
        } catch (Throwable th) {
            C02M.A00(-173455984);
            throw th;
        }
    }

    @Override // p000X.AbstractC883449r
    public void A1C() {
        try {
            C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    for (C4GK c4gk : c1d7.A02) {
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), 1701994519);
                            c4gk.CWv(c1d7.A00);
                            C02M.A00(-315227914);
                        } finally {
                        }
                    }
                }
            }
            C02M.A00(1178012668);
        } catch (Throwable th) {
            C02M.A00(586431970);
            throw th;
        }
    }

    @Override // p000X.AbstractC883449r
    public void A1D() {
        C02M.A07("%s.onActivityCreated", AbstractC34521e6.A01(this), -1456222182);
        C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
        synchronized (c1d7) {
            if (c1d7.A00 != null) {
                Iterator itA0V = A0V(c1d7);
                while (itA0V.hasNext()) {
                    C4GK c4gk = (C4GK) itA0V.next();
                    try {
                        C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), 1948460673);
                        c4gk.BrK(c1d7.A00);
                        C02M.A00(-1552781542);
                    } finally {
                    }
                }
            }
        }
    }

    @Override // p000X.AbstractC883449r
    public void A1E() {
        C02M.A07("%s.onDestroy", AbstractC34521e6.A01(this), -936672118);
        if (AbstractC272018e.A0G(this.mNavigationObserver)) {
            for (C42341tX c42341tX : ((C42331tW) this.mNavigationObserver.get()).A01) {
                if (c42341tX.A01.A00.get() == C02P.A0D) {
                    ((C1PD) C273418w.A0D(c42341tX.A00)).A07(this);
                }
            }
        }
        if (AbstractC272018e.A0G(this.mPermalinkDialogActivityResultListener)) {
            ((C35501g5) this.mPermalinkDialogActivityResultListener.get()).A00 = null;
        }
    }

    @Override // p000X.AbstractC883449r
    public void A1F() {
        C02M.A07("%s.onDestroyView", AbstractC34521e6.A01(this), 1958964608);
    }

    @Override // p000X.AbstractC883449r
    public void A1G() {
        C02M.A07("%s.onPause", AbstractC34521e6.A00(getClass()), -1045401406);
    }

    @Override // p000X.AbstractC883449r
    public void A1H() {
        C02M.A07("%s.onResume", AbstractC34521e6.A01(this), -1401205100);
    }

    @Override // p000X.AbstractC883449r
    public void A1I() {
        C02M.A07("%s.onStart", AbstractC34521e6.A01(this), 2075918527);
    }

    @Override // p000X.AbstractC883449r
    public void A1J() {
        C02M.A07("%s.onStop", AbstractC34521e6.A00(getClass()), 1870958454);
    }

    @Override // p000X.AbstractC883449r
    public void A1K(Bundle bundle) {
        try {
            C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), 1375319451);
                            c4gk.BoR(bundle, c1d7.A00);
                            C02M.A00(-1968795316);
                        } finally {
                        }
                    }
                }
            }
            C02M.A00(2065626741);
        } catch (Throwable th) {
            C02M.A00(808468466);
            throw th;
        }
    }

    @Override // p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
    }

    @Override // p000X.AbstractC883449r
    public void A1M(Bundle bundle) {
        C02M.A07("%s.onCreate", AbstractC34521e6.A01(this), -1327036841);
    }

    @Override // p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        try {
            C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), -1068337027);
                            c4gk.BoU(c1d7.A00);
                            C02M.A00(1981544916);
                        } catch (Throwable th) {
                            C02M.A00(1807091677);
                            throw th;
                        }
                    }
                }
            }
            C02M.A00(1658969227);
            if (AbstractC272018e.A0G(this.mNavigationObserver)) {
                ((C42331tW) this.mNavigationObserver.get()).A01(this);
            }
        } catch (Throwable th2) {
            C02M.A00(-1579259326);
            throw th2;
        }
    }

    @Override // p000X.AbstractC883449r
    public void A1O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C02M.A07("%s.onCreateView", AbstractC34521e6.A01(this), 1127012524);
    }

    @Override // p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        InterfaceC75283cn interfaceC75283cn = this.mListenerDispatcher;
        if (interfaceC75283cn != null) {
            C1d7 c1d7 = (C1d7) interfaceC75283cn;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), 980295430);
                            c4gk.CU0(c1d7.A00, z, z2);
                            C02M.A00(-1711406539);
                        } catch (Throwable th) {
                            C02M.A00(-1272752434);
                            throw th;
                        }
                    }
                }
            }
        }
        if (z && AbstractC272018e.A0G(this.mNavigationObserver)) {
            ((C42331tW) this.mNavigationObserver.get()).A02(this);
        }
        C40091ox c40091ox = this.mFragmentVisibilityDetector;
        if (c40091ox != null) {
            c40091ox.A00();
        }
    }

    public Activity A1Q() {
        return (Activity) AnonymousClass039.A00(getContext(), Activity.class);
    }

    public Activity A1R() {
        Activity activityA1Q = A1Q();
        if (activityA1Q != null) {
            return activityA1Q;
        }
        throw AnonymousClass001.A0J("Fragment is not hosted in Activity");
    }

    public void A1S(Bundle bundle) {
    }

    public void A1T(C4GK c4gk) {
        InterfaceC75283cn c1d7 = this.mListenerDispatcher;
        if (c1d7 == null) {
            c1d7 = new C1d7(this);
            this.mListenerDispatcher = c1d7;
        }
        C1d7 c1d72 = (C1d7) c1d7;
        synchronized (c1d72) {
            c1d72.A02.add(c4gk);
        }
    }

    public void A1U(C4GK c4gk) {
        C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
        synchronized (c1d7) {
            c1d7.A02.remove(c4gk);
        }
    }

    public boolean A1V() {
        return !this.mRemoving && isAdded() && !this.mDetached && isVisible();
    }

    public boolean A1W() {
        return AnonymousClass039.A00(getContext(), Activity.class) != null;
    }

    @Override // p000X.C4Le
    public /* bridge */ /* synthetic */ C40091ox App() {
        return this.mFragmentVisibilityDetector;
    }

    @Override // p000X.InterfaceC879547v
    public C0X0 BH4() {
        return this.mFragmentManager;
    }

    @Override // p000X.InterfaceC872444a
    public Object CkN(Class cls) {
        if (cls.isInstance(this)) {
            return this;
        }
        Object context = this.mParentFragment;
        if (!(context instanceof InterfaceC872444a)) {
            context = getContext();
            if (!(context instanceof InterfaceC872444a)) {
                return null;
            }
        }
        return ((InterfaceC872444a) context).CkN(cls);
    }

    @Override // p000X.C0N3
    public void CmB(InterfaceC90544Kl interfaceC90544Kl) {
        this.mContextInjectionHelper.A00.add(new WeakReference(interfaceC90544Kl));
    }

    @Override // p000X.InterfaceC879547v
    public void DE7() {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj != null && this.mHasMenu && isAdded() && !isHidden() && isMenuVisible()) {
            abstractC11930Wj.A05();
        }
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        if (AnonymousClass039.A00(getContext(), Activity.class) != null) {
            return super.getDefaultViewModelProviderFactory();
        }
        if (!isAdded()) {
            throw AnonymousClass001.A0P("Can't access ViewModels from detached fragment");
        }
        ViewModelProvider.Factory factory = this.mDefaultFactory;
        if (factory != null) {
            return factory;
        }
        SavedStateViewModelFactory savedStateViewModelFactory = new SavedStateViewModelFactory((Application) requireContext().getApplicationContext(), this, this.mArguments);
        this.mDefaultFactory = savedStateViewModelFactory;
        return savedStateViewModelFactory;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (AbstractC272018e.A0G(this.mPermalinkDialogActivityResultListener)) {
            this.mPermalinkDialogActivityResultListener.get();
            this.mPermalinkDialogActivityResultListener.get();
        }
        InterfaceC75283cn interfaceC75283cn = this.mListenerDispatcher;
        if (interfaceC75283cn == null || !isAdded()) {
            return;
        }
        AnonymousClass066.A00(this.mFbUserSession);
        C1d7 c1d7 = (C1d7) interfaceC75283cn;
        synchronized (c1d7) {
            if (c1d7.A00 != null) {
                Iterator itA0V = A0V(c1d7);
                while (itA0V.hasNext()) {
                    C4GK c4gk = (C4GK) itA0V.next();
                    try {
                        C02M.A05(AbstractC34521e6.A01(c4gk), 384802702);
                        c4gk.Bo3(intent, c1d7.A00, i, i2);
                        C02M.A00(17334839);
                    } catch (Throwable th) {
                        C02M.A00(1044694997);
                        throw th;
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        InterfaceC75283cn c1d7 = this.mListenerDispatcher;
        if (c1d7 == null) {
            c1d7 = new C1d7(this);
            this.mListenerDispatcher = c1d7;
        }
        C1d7 c1d72 = (C1d7) c1d7;
        if (c1d72.A00 != null) {
            Iterator itA0V = A0V(c1d72);
            while (itA0V.hasNext()) {
                C4GK c4gk = (C4GK) itA0V.next();
                try {
                    C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), 1594806652);
                    c4gk.BoT(context, c1d72.A00);
                    C02M.A00(-1239817983);
                } catch (Throwable th) {
                    C02M.A00(-813333319);
                    throw th;
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        InterfaceC75283cn interfaceC75283cn = this.mListenerDispatcher;
        if (interfaceC75283cn != null) {
            C1d7 c1d7 = (C1d7) interfaceC75283cn;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), -1565142227);
                            c4gk.Bpi(c1d7.A00, fragment);
                            C02M.A00(1501248067);
                        } catch (Throwable th) {
                            C02M.A00(-1692696410);
                            throw th;
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        InterfaceC75283cn interfaceC75283cn = this.mListenerDispatcher;
        if (interfaceC75283cn != null) {
            C1d7 c1d7 = (C1d7) interfaceC75283cn;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A01(c4gk), 1012395444);
                            c4gk.BxA(configuration, c1d7.A00);
                            C02M.A00(-1237765030);
                        } catch (Throwable th) {
                            C02M.A00(-2057544884);
                            throw th;
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws Throwable {
        int i;
        int iA02 = C0DX.A02(1832933768);
        super.onCreate(bundle);
        this.mFbUserSession = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC272018e.A08(requireContext(), null, 65552));
        this.mContextInjectionHelper.A00(getContext());
        if (AbstractC272018e.A0G(this.mPermalinkDialogActivityResultListener)) {
            ((C35501g5) this.mPermalinkDialogActivityResultListener.get()).A00 = new WeakReference(this);
        }
        Iterator itA0V = A0V((C1d7) this.mListenerDispatcher);
        while (itA0V.hasNext()) {
            C4GK c4gk = (C4GK) itA0V.next();
            try {
                C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), -1852782377);
                c4gk.BrU(bundle);
                C02M.A00(1266680673);
            } catch (Throwable th) {
                th = th;
                i = 1928436564;
                C02M.A00(i);
                throw th;
            }
        }
        A1S(bundle);
        C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
        if (c1d7.A00 != null) {
            Iterator itA0V2 = A0V(c1d7);
            while (itA0V2.hasNext()) {
                C4GK c4gk2 = (C4GK) itA0V2.next();
                try {
                    C02M.A05(AbstractC34521e6.A00(c4gk2.getClass()), 1112362110);
                    c4gk2.Boc(bundle, c1d7.A00);
                    C02M.A00(418313940);
                } catch (Throwable th2) {
                    th = th2;
                    i = -1532900881;
                    C02M.A00(i);
                    throw th;
                }
            }
        }
        this.mFragmentVisibilityDetectorProvider.get();
        this.mFragmentVisibilityDetector = new C40091ox(this);
        C0DX.A08(1217939623, iA02);
    }

    @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (AnonymousClass039.A00(getContext(), Activity.class) != null) {
            super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-257337735);
        C1d7 c1d7 = (C1d7) this.mListenerDispatcher;
        if (c1d7.A00 != null) {
            Set<C4GK> set = c1d7.A02;
            for (C4GK c4gk : set) {
                try {
                    C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), 1348323723);
                    c4gk.BrS(c1d7.A00);
                    C02M.A00(-1460601041);
                } catch (Throwable th) {
                    C02M.A00(-1785494967);
                    throw th;
                }
            }
            if (c1d7.A01) {
                set.clear();
                c1d7.A00 = null;
            }
        }
        super.onDetach();
        C0DX.A08(-2048764707, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        InterfaceC75283cn interfaceC75283cn = this.mListenerDispatcher;
        if (interfaceC75283cn != null) {
            C1d7 c1d7 = (C1d7) interfaceC75283cn;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), -1904198191);
                            c4gk.Bod(c1d7.A00, z);
                            C02M.A00(-726196189);
                        } catch (Throwable th) {
                            C02M.A00(831219846);
                            throw th;
                        }
                    }
                }
            }
        }
        C40091ox c40091ox = this.mFragmentVisibilityDetector;
        if (c40091ox != null) {
            c40091ox.A00();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(final Bundle bundle) {
        InterfaceC75283cn interfaceC75283cn = this.mListenerDispatcher;
        if (interfaceC75283cn != null) {
            C1d7 c1d7 = (C1d7) interfaceC75283cn;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), -1480538931);
                            c4gk.CRM(bundle, c1d7.A00);
                            C02M.A00(1725273969);
                        } catch (Throwable th) {
                            C02M.A00(290235907);
                            throw th;
                        }
                    }
                }
            }
        }
        C0M4 c0m4 = this.mBundleSizeChecker;
        if (c0m4 != null) {
            final C94894cO c94894cO = (C94894cO) c0m4.get();
            C1BN.A09();
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (mobileConfigUnsafeContext.Ac4(36310319240511743L)) {
                final long jAxI = mobileConfigUnsafeContext.AxI(36591794217287832L);
                final long jAxI2 = mobileConfigUnsafeContext.AxI(36591794217484441L);
                final String strA00 = C03T.A00(getClass());
                Context context = getContext();
                final String strA002 = context instanceof Activity ? C03T.A00(context.getClass()) : null;
                final Bundle bundle2 = this.mArguments;
                ((C4C8) C273418w.A0D(c94894cO.A01)).Chn(new Runnable() { // from class: X.3aQ
                    public static final String __redex_internal_original_name = "SavedInstanceStateBundleSizeChecker$checkBundleSize$1";

                    public static final int A00(Object obj) {
                        if (obj == null) {
                            return 0;
                        }
                        Parcel parcelObtain = Parcel.obtain();
                        C24750yX.A0C(parcelObtain);
                        try {
                            try {
                                parcelObtain.writeValue(obj);
                                return parcelObtain.dataSize();
                            } catch (ClassCastException | IndexOutOfBoundsException | NullPointerException | ConcurrentModificationException e) {
                                C18960nH.A0H("SaveInstanceStateBundleSizeChecker", "Exception getting parcel size", e);
                                return 0;
                            } catch (RuntimeException e2) {
                                if (!(e2.getCause() instanceof IOException)) {
                                    throw e2;
                                }
                                C18960nH.A0H("SaveInstanceStateBundleSizeChecker", "IOException getting parcel size", e2);
                                return 0;
                            }
                        } finally {
                            parcelObtain.recycle();
                        }
                    }

                    public static final LinkedList A01(Bundle bundle3, long j) {
                        LinkedList linkedListA11 = C18N.A11();
                        if (bundle3 != null) {
                            Iterator<String> it = bundle3.keySet().iterator();
                            while (it.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it);
                                Object obj = bundle3.get(strA0h);
                                if (obj != null) {
                                    int iDataSize = obj instanceof Parcel ? ((Parcel) obj).dataSize() : A00(obj);
                                    if (iDataSize > j) {
                                        StringBuilder sbA0n = AnonymousClass001.A0n(strA0h);
                                        sbA0n.append(':');
                                        sbA0n.append(AnonymousClass001.A0Y(obj));
                                        sbA0n.append(':');
                                        sbA0n.append(iDataSize);
                                        C18N.A1L(sbA0n, linkedListA11);
                                    }
                                }
                            }
                        }
                        return linkedListA11;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C94894cO c94894cO2 = c94894cO;
                        String str = strA00;
                        String str2 = strA002;
                        Bundle bundle3 = bundle;
                        Bundle bundle4 = bundle2;
                        long j = jAxI;
                        long j2 = jAxI2;
                        int iA00 = A00(bundle3);
                        int iA002 = A00(bundle4);
                        long j3 = iA00 + iA002;
                        if (j3 > j) {
                            LinkedList linkedListA11 = C18N.A11();
                            linkedListA11.add(AbstractC10760Rg.A0R("[Saved State: ", ']', iA00));
                            C1BN.A09();
                            if (C18N.A1X(C1CO.A08(), 36310319240904960L)) {
                                linkedListA11.addAll(A01(bundle3, j2));
                            }
                            linkedListA11.add(AbstractC10760Rg.A0R("[Arguments: ", ']', iA002));
                            C1BN.A09();
                            if (C18N.A1X(C1CO.A08(), 36310319240904960L)) {
                                linkedListA11.addAll(A01(bundle4, j2));
                            }
                            C1BN.A09();
                            if (C18N.A1X(C1CO.A08(), 36310319240904960L)) {
                                C273418w.A06(c94894cO2.A00).DBI(StringFormatUtil.formatStrLocaleSafe("SaveInstanceStateBundleSizeChecker:Details:%s:%s", str2, str), C24750yX.A03(C0FA.A0A(linkedListA11)));
                            }
                            C18960nH.A0O("SaveInstanceStateBundleSizeChecker", "%s.onSaveInstanceState(Bundle) bundle size %d", str, Long.valueOf(j3));
                            Iterator it = linkedListA11.iterator();
                            while (it.hasNext()) {
                                C18960nH.A0O("SaveInstanceStateBundleSizeChecker", "%s.onSaveInstanceState(Bundle) bundle item: %s", str, it.next());
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C02M.A07("%s.onViewCreated", AbstractC34521e6.A01(this), -1211154469);
        try {
            InterfaceC75283cn interfaceC75283cn = this.mListenerDispatcher;
            AnonymousClass066.A00(this.mFbUserSession);
            C1d7 c1d7 = (C1d7) interfaceC75283cn;
            synchronized (c1d7) {
                if (c1d7.A00 != null) {
                    Iterator itA0V = A0V(c1d7);
                    while (itA0V.hasNext()) {
                        C4GK c4gk = (C4GK) itA0V.next();
                        try {
                            C02M.A05(AbstractC34521e6.A00(c4gk.getClass()), 1032231088);
                            c4gk.Bom(bundle, view, c1d7.A00);
                            C02M.A00(-1672424485);
                        } finally {
                        }
                    }
                }
            }
            C02M.A00(1580119103);
        } catch (Throwable th) {
            C02M.A00(1625298970);
            throw th;
        }
    }
}
