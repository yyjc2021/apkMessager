package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.2Ay */
/* loaded from: classes2.dex */
public abstract class AbstractC48312Ay extends C4C1 implements C4Le, InterfaceC872444a, C0N3 {
    public static final String __redex_internal_original_name = "FbDialogFragment";
    public C5ER mDialogContext;
    public FbUserSession mFbUserSession;
    public C40091ox mFragmentVisibilityDetector;
    public volatile boolean mIsCreated;
    public C5EQ mListenerDispatcher;
    public List mPendingListeners;
    public boolean mRenderInDarkMode;
    public final C33871cv mContextInjectionHelper = new C33871cv();
    public final C0M4 startOpDispatcher = new C27801Bb(this, 16646);
    public final CopyOnWriteArrayList mInternalCopyOfEventListeners = new CopyOnWriteArrayList();
    public final Object mOnCreateLock = AnonymousClass001.A0S();
    public final C0M4 mFragmentVisibilityDetectorProvider = C271918d.A00(67677);
    public final C0M4 mDialogFragmentEventListenerDispatcher = C271818c.A00(49523);
    public final C0M4 mNavigationObserver = C271818c.A00(65952);
    public final C0M4 mScreenshotBlocker = C271918d.A00(66696);
    public final C0M4 mPermalinkDialogActivityResultListener = new C27801Bb(this, 68407);

    public static final void A05(View view, PrintWriter printWriter, String str) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        int childCount;
        String resourcePackageName;
        char c;
        C24750yX.A0G(str, 0);
        printWriter.print(str);
        if (view == null) {
            printWriter.println(StrictModeDI.empty);
            return;
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(128);
        sbA0l.append(AnonymousClass001.A0Y(view));
        sbA0l.append('{');
        C18N.A1Q(sbA0l, System.identityHashCode(view));
        sbA0l.append(' ');
        int visibility = view.getVisibility();
        if (visibility != 0) {
            if (visibility == 4) {
                c = 'I';
            } else if (visibility != 8) {
                sbA0l.append('.');
            } else {
                c = 'G';
            }
            sbA0l.append(c);
        } else {
            sbA0l.append('V');
        }
        sbA0l.append(view.isFocusable() ? 'F' : '.');
        sbA0l.append(view.isEnabled() ? 'E' : '.');
        sbA0l.append(view.willNotDraw() ? '.' : 'D');
        sbA0l.append(view.isHorizontalScrollBarEnabled() ? 'H' : '.');
        sbA0l.append(view.isVerticalScrollBarEnabled() ? 'V' : '.');
        sbA0l.append(view.isClickable() ? 'C' : '.');
        sbA0l.append(view.isLongClickable() ? 'L' : '.');
        sbA0l.append(' ');
        sbA0l.append(view.isFocused() ? 'F' : '.');
        sbA0l.append(view.isSelected() ? 'S' : '.');
        sbA0l.append(view.isPressed() ? 'P' : '.');
        sbA0l.append(' ');
        sbA0l.append(view.getLeft());
        sbA0l.append(',');
        sbA0l.append(view.getTop());
        sbA0l.append('-');
        sbA0l.append(view.getRight());
        sbA0l.append(',');
        sbA0l.append(view.getBottom());
        int id = view.getId();
        if (id != -1) {
            sbA0l.append(" #");
            String hexString = Integer.toHexString(id);
            sbA0l.append(hexString);
            Resources resources = view.getResources();
            if (id != 0 && resources != null) {
                int i = (-16777216) & id;
                if (i == 16777216) {
                    resourcePackageName = "android";
                } else if (i != 2130706432) {
                    try {
                        resourcePackageName = resources.getResourcePackageName(id);
                        C24750yX.A0C(resourcePackageName);
                    } catch (Resources.NotFoundException e) {
                        AbstractC19000nL.A04("ViewDumpHelper", AbstractC10760Rg.A0Z("Failed to get resource information for view ID: ", hexString), e);
                    }
                } else {
                    resourcePackageName = "app";
                }
                String resourceTypeName = resources.getResourceTypeName(id);
                String resourceEntryName = resources.getResourceEntryName(id);
                sbA0l.append(" ");
                sbA0l.append(resourcePackageName);
                sbA0l.append(":");
                sbA0l.append(resourceTypeName);
                sbA0l.append("/");
                sbA0l.append(resourceEntryName);
            }
        }
        String strA0n = C18O.A0n(sbA0l);
        C24750yX.A0C(strA0n);
        printWriter.println(strA0n);
        if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
            return;
        }
        String strA0Z = AbstractC10760Rg.A0Z(str, "  ");
        int i2 = 0;
        do {
            A05(viewGroup.getChildAt(i2), printWriter, strA0Z);
            i2++;
        } while (i2 < childCount);
    }

    private void A06(C4H4 c4h4) {
        Set set = ((C5EW) this.mDialogFragmentEventListenerDispatcher.get()).A01;
        synchronized (set) {
            set.add(c4h4);
        }
        this.mInternalCopyOfEventListeners.add(c4h4);
    }

    public static void A07(C4H4 c4h4, AbstractC48312Ay abstractC48312Ay) {
        Set set = ((C5EW) abstractC48312Ay.mDialogFragmentEventListenerDispatcher.get()).A01;
        synchronized (set) {
            set.remove(c4h4);
        }
        abstractC48312Ay.mInternalCopyOfEventListeners.remove(c4h4);
    }

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        DialogC64822wf dialogC64822wf = new DialogC64822wf(getContext(), this, A0w());
        if (this.mArguments == null || (!r1.getBoolean("disable_host_activity_overrides"))) {
            C5ET.A00(dialogC64822wf);
        }
        return dialogC64822wf;
    }

    @Override // p000X.C4C1
    public void A11() {
        C5EQ c5eq = this.mListenerDispatcher;
        if (c5eq != null) {
            synchronized (c5eq) {
                for (C4HL c4hl : c5eq.A01) {
                    try {
                        C02M.A05(c4hl.getClass().getSimpleName(), 1181322665);
                        c4hl.C05(c5eq.A00);
                        C02M.A00(-296527497);
                    } catch (Throwable th) {
                        C02M.A00(-597493305);
                        throw th;
                    }
                }
            }
        }
    }

    @Override // p000X.C4C1
    public void A12() {
        C5EQ c5eq = this.mListenerDispatcher;
        if (c5eq != null) {
            synchronized (c5eq) {
                for (C4HL c4hl : c5eq.A01) {
                    try {
                        C02M.A05(c4hl.getClass().getSimpleName(), -137588744);
                        c4hl.Bon(c5eq.A00);
                        C02M.A00(2053037983);
                    } catch (Throwable th) {
                        C02M.A00(-1811096132);
                        throw th;
                    }
                }
            }
        }
    }

    @Override // p000X.C4C1
    public void A13() {
        C40091ox c40091ox = this.mFragmentVisibilityDetector;
        if (c40091ox != null) {
            c40091ox.A00();
        }
    }

    @Override // p000X.C4C1
    public void A14() {
        C40091ox c40091ox = this.mFragmentVisibilityDetector;
        if (c40091ox != null) {
            c40091ox.A00();
        }
    }

    @Override // p000X.C4C1
    public void A15() {
        C5EQ c5eq = this.mListenerDispatcher;
        if (c5eq != null) {
            synchronized (c5eq) {
                for (C4HL c4hl : c5eq.A01) {
                    try {
                        C02M.A05(c4hl.getClass().getSimpleName(), -1834238821);
                        c4hl.CVk(c5eq.A00);
                        C02M.A00(1823483046);
                    } catch (Throwable th) {
                        C02M.A00(1110797507);
                        throw th;
                    }
                }
            }
        }
    }

    @Override // p000X.C4C1
    public void A16() {
        C5EQ c5eq = this.mListenerDispatcher;
        if (c5eq != null) {
            FbUserSession fbUserSession = this.mFbUserSession;
            if (fbUserSession == null) {
                AnonymousClass066.A00(fbUserSession);
                throw C0RU.createAndThrow();
            }
            synchronized (c5eq) {
                for (C4HL c4hl : c5eq.A01) {
                    try {
                        C02M.A05(c4hl.getClass().getSimpleName(), -1577633425);
                        c4hl.CWv(c5eq.A00);
                        C02M.A00(-1066264013);
                    } catch (Throwable th) {
                        C02M.A00(-403545030);
                        throw th;
                    }
                }
            }
        }
    }

    @Override // p000X.C4C1
    public void A1F(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        ((C42331tW) this.mNavigationObserver.get()).A01(this);
    }

    @Override // p000X.C4C1
    public void A1I(boolean z, boolean z2) {
        C0M4 c0m4;
        C5EQ c5eq = this.mListenerDispatcher;
        if (c5eq != null) {
            AnonymousClass066.A00(this.mFbUserSession);
            synchronized (c5eq) {
                for (C4HL c4hl : c5eq.A01) {
                    try {
                        C02M.A05(AnonymousClass001.A0X(c4hl), 373354998);
                        c4hl.CU0(c5eq.A00, z, z2);
                        C02M.A00(2146136360);
                    } catch (Throwable th) {
                        C02M.A00(45954700);
                        throw th;
                    }
                }
            }
        }
        if (!z || (c0m4 = this.mNavigationObserver) == null || c0m4.get() == null) {
            return;
        }
        ((C42331tW) this.mNavigationObserver.get()).A02(this);
    }

    public Activity A1J() {
        return (Activity) AnonymousClass039.A00(getContext(), Activity.class);
    }

    public void A1K(C4H4 c4h4) {
        if (c4h4 != null) {
            if (this.mIsCreated) {
                A06(c4h4);
                return;
            }
            synchronized (this.mOnCreateLock) {
                if (this.mIsCreated) {
                    A06(c4h4);
                } else {
                    List listA0t = this.mPendingListeners;
                    if (listA0t == null) {
                        listA0t = AnonymousClass001.A0t();
                        this.mPendingListeners = listA0t;
                    }
                    listA0t.add(c4h4);
                }
            }
        }
    }

    public void A1L(C4HL c4hl) {
        C5EQ c5eq = this.mListenerDispatcher;
        if (c5eq == null) {
            c5eq = new C5EQ(this);
            this.mListenerDispatcher = c5eq;
        }
        synchronized (c5eq) {
            c5eq.A01.add(c4hl);
        }
    }

    public boolean A1M() {
        return !this.mRemoving && isAdded() && !this.mDetached && isVisible();
    }

    public boolean A1N() {
        return AnonymousClass039.A00(getContext(), Activity.class) != null;
    }

    public boolean A1O() {
        if (requireContext() instanceof InterfaceC882149b) {
            return !((InterfaceC882149b) r1).AOM();
        }
        return false;
    }

    public boolean A1P() {
        if (requireContext() instanceof InterfaceC882149b) {
            return !((InterfaceC882149b) r1).AON();
        }
        return false;
    }

    public boolean A1Q() {
        return false;
    }

    @Override // p000X.C4Le
    public /* bridge */ /* synthetic */ C40091ox App() {
        return this.mFragmentVisibilityDetector;
    }

    public boolean Bqr() {
        return false;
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

    @Override // androidx.fragment.app.Fragment
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) throws Resources.NotFoundException, IOException {
        super.dump(str, fileDescriptor, printWriter, strArr);
        View view = this.mView;
        if (view != null) {
            printWriter.write(str);
            printWriter.write("FbDialogFragment View Hierarchy:\n");
            A05(view, printWriter, str);
        }
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        boolean z = this.mRenderInDarkMode;
        Context context = super.getContext();
        if (z) {
            context = AbstractC41929Jru.A01(context);
        }
        if (!this.mShowsDialog) {
            this.mDialogContext = null;
            return context;
        }
        C5ER c5er = this.mDialogContext;
        if (c5er != null) {
            if (c5er.getBaseContext() != context) {
            }
            return this.mDialogContext;
        }
        if (context == null) {
            return null;
        }
        this.mDialogContext = new C5ER(context);
        return this.mDialogContext;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(539250642);
        super.onActivityCreated(bundle);
        Dialog dialog = this.mDialog;
        if ((this.mArguments == null || (!r1.getBoolean("disable_host_activity_overrides"))) && dialog != null) {
            C5ET.A00(dialog);
        }
        C0DX.A08(-206603046, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (AbstractC272018e.A0G(this.mPermalinkDialogActivityResultListener)) {
            this.mPermalinkDialogActivityResultListener.get();
        }
        if (AbstractC272018e.A0G(this.mDialogFragmentEventListenerDispatcher)) {
            C5EW c5ew = (C5EW) this.mDialogFragmentEventListenerDispatcher.get();
            Iterator it = c5ew.A00.iterator();
            while (it.hasNext()) {
                ((C4H4) it.next()).onActivityResult(i, i2, intent);
            }
            Set set = c5ew.A01;
            synchronized (set) {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    ((C4H4) it2.next()).onActivityResult(i, i2, intent);
                }
            }
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1455026319);
        ((C1ZL) this.startOpDispatcher.get()).A04(new C1ZP() { // from class: X.5ES
            {
                String[] strArr = new String[0];
            }
        }, this, new Object[]{bundle}, false);
        this.mFbUserSession = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC272018e.A08(requireContext(), null, 65552));
        this.mContextInjectionHelper.A00(getContext());
        super.onCreate(bundle);
        this.mFragmentVisibilityDetectorProvider.get();
        this.mFragmentVisibilityDetector = new C40091ox(this);
        synchronized (this.mOnCreateLock) {
            try {
                List list = this.mPendingListeners;
                if (list != null) {
                    Set set = ((C5EW) this.mDialogFragmentEventListenerDispatcher.get()).A01;
                    synchronized (set) {
                        set.addAll(list);
                    }
                    this.mInternalCopyOfEventListeners.addAll(list);
                    this.mPendingListeners = null;
                }
                this.mIsCreated = true;
            } catch (Throwable th) {
                C0DX.A08(-1074422681, iA02);
                throw th;
            }
        }
        C0DX.A08(-1440950049, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2012448608);
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        C0DX.A08(1514102195, iA02);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-603755127);
        C5EW c5ew = (C5EW) this.mDialogFragmentEventListenerDispatcher.get();
        CopyOnWriteArrayList copyOnWriteArrayList = this.mInternalCopyOfEventListeners;
        Set set = c5ew.A01;
        synchronized (set) {
            set.removeAll(copyOnWriteArrayList);
        }
        super.onDestroy();
        C0DX.A08(990311704, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(454401071);
        super.onDestroyView();
        C5EW c5ew = (C5EW) this.mDialogFragmentEventListenerDispatcher.get();
        FbUserSession fbUserSession = this.mFbUserSession;
        if (fbUserSession == null) {
            AnonymousClass066.A00(fbUserSession);
            throw C0RU.createAndThrow();
        }
        Iterator it = c5ew.A00.iterator();
        while (it.hasNext()) {
            ((C4H4) it.next()).C0a(this);
        }
        Set set = c5ew.A01;
        synchronized (set) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                ((C4H4) it2.next()).C0a(this);
            }
        }
        C0DX.A08(1601625266, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ((C1ZL) this.startOpDispatcher.get()).A04(new C1ZP() { // from class: X.5EV
            {
                String[] strArr = {"fragment_meta_ai_voice_banner_on_view_created"};
            }
        }, this, new Object[]{view, bundle}, false);
        Dialog dialog = this.mDialog;
        if ((this.mArguments == null || (!r1.getBoolean("disable_host_activity_overrides"))) && dialog != null) {
            for (Context context = dialog.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            }
        }
        C5EW c5ew = (C5EW) this.mDialogFragmentEventListenerDispatcher.get();
        Iterator it = c5ew.A00.iterator();
        while (it.hasNext()) {
            ((C4H4) it.next()).C0d(this);
        }
        Set set = c5ew.A01;
        synchronized (set) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                ((C4H4) it2.next()).C0d(this);
            }
        }
        if (dialog != null) {
            this.mScreenshotBlocker.get();
            FbUserSession fbUserSession = this.mFbUserSession;
            if (fbUserSession == null) {
                AnonymousClass066.A00(fbUserSession);
                throw C0RU.createAndThrow();
            }
        }
        if (AbstractC41561rs.A01(requireContext())) {
            C0B9.A00(view, new C64882wl(this, 1));
        }
    }
}
