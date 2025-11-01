package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.chatheads.event.ChatHeadOnContentOpenedEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent;
import com.facebook.xapp.messaging.composer.softinput.event.PauseKeyboardTimeoutEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6u3 */
/* loaded from: classes4.dex */
public final class C147326u3 implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final Fragment A02;
    public final EB6 A03;
    public final C146906tL A05;
    public final C146906tL A04 = new C146906tL();
    public final C146906tL A06 = new C146906tL();

    public C147326u3(C147306u1 c147306u1) {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = false;
        this.A05 = c146906tL;
        this.A02 = c147306u1.A00;
        this.A03 = c147306u1.A01;
        this.A00 = null;
    }

    private void A00(C137236bs c137236bs) {
        if (this.A01) {
            return;
        }
        C146906tL c146906tL = this.A05;
        C146906tL c146906tL2 = this.A06;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c146906tL, 1);
        C24750yX.A0G(c146906tL2, 2);
        c146906tL.A00 = false;
        c146906tL2.A00 = new Runnable(c137236bs) { // from class: X.80D
            public static final String __redex_internal_original_name = "SoftInputPluginSpec$ResumeOverrideRunnable";
            public final WeakReference A00;

            public C80D(C137236bs c137236bs2) {
                this.A00 = new WeakReference(c137236bs2);
            }

            @Override // java.lang.Runnable
            public void run() {
                C137236bs c137236bs2 = (C137236bs) this.A00.get();
                if (c137236bs2 != null) {
                    AbstractC167517se.A01(c137236bs2);
                    AbstractC167517se.A02(c137236bs2, PauseKeyboardTimeoutEvent.A03);
                }
            }
        };
        this.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(RequestHideSoftInput.class, ActivateEvent.class, DeactivateAllEvent.class, ActivateRowSelectorPluginEvent.class, ChatHeadOnContentOpenedEvent.class, UpdateSoftInput.class, UpdateSoftInputMode.class, PauseKeyboardTimeoutEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "SoftInputPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0192  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        Runnable runnable;
        C146906tL c146906tL;
        C146906tL c146906tL2;
        View view;
        Function0 c187438rn;
        View rootView;
        Window window;
        FragmentActivity activity;
        ScheduledFuture<?> scheduledFutureSchedule;
        int i;
        if (composerEvent instanceof UpdateSoftInput) {
            A00(c137236bs);
            UpdateSoftInput updateSoftInput = (UpdateSoftInput) composerEvent;
            C70B c70b = (C70B) interfaceC1518978u.AW9(C70B.class);
            C146906tL c146906tL3 = this.A05;
            C146906tL c146906tL4 = this.A04;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(updateSoftInput, 1);
            C24750yX.A0G(c70b, 3);
            C24750yX.A0G(c146906tL3, 4);
            C24750yX.A0G(c146906tL4, 5);
            c146906tL3.A00 = false;
            Future future = (Future) c146906tL4.A00;
            c146906tL4.A00 = null;
            if (future != null) {
                future.cancel(false);
            }
            boolean z = c70b.A03;
            boolean z2 = updateSoftInput.A01;
            if (z != z2) {
                boolean z3 = c70b.A02;
                if (!z3 && z2) {
                    AbstractC167517se.A02(c137236bs, ActivateText.A04);
                }
                boolean z4 = c70b.A01;
                int i2 = updateSoftInput.A00;
                interfaceC1518978u.Cvj(new C70B(i2, z4, z3, z2));
                AbstractC272018e.A05(68974);
                if (AnonymousClass708.A00()) {
                    C48c c48cEdit = ((FbSharedPreferences) C272118f.A01(65663)).edit();
                    c48cEdit.Ck8(C70A.A00, i2);
                    c48cEdit.commit();
                    return;
                }
                return;
            }
            return;
        }
        if ((composerEvent instanceof DeactivateAllEvent) || (composerEvent instanceof ActivateRowSelectorPluginEvent)) {
            A00(c137236bs);
            return;
        }
        if (composerEvent instanceof ActivateEvent) {
            A00(c137236bs);
            ActivateEvent activateEvent = (ActivateEvent) composerEvent;
            EB6 eb6 = this.A03;
            C70B c70b2 = (C70B) interfaceC1518978u.AW9(C70B.class);
            runnable = (Runnable) this.A06.A00;
            c146906tL = this.A05;
            c146906tL2 = this.A04;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(activateEvent, 1);
            C24750yX.A0G(c70b2, 4);
            C24750yX.A0G(runnable, 5);
            C24750yX.A0G(c146906tL, 6);
            C24750yX.A0G(c146906tL2, 7);
            boolean z5 = c70b2.A02;
            boolean z6 = c70b2.A03;
            interfaceC1518978u.Cvj(new C70B(c70b2.A00, z5, activateEvent.BlA(), z6));
            if (C24750yX.areEqual(c146906tL.A00, true) || activateEvent.BlA() == z6) {
                return;
            }
            eb6.CLs(!z6, activateEvent.Bl6());
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c137236bs.A00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            c187438rn = new C186698qT(2, activateEvent, c137236bs);
        } else {
            if (composerEvent instanceof ChatHeadOnContentOpenedEvent) {
                A00(c137236bs);
                C70D c70d = (C70D) InterfaceC1518978u.A00(interfaceC1518978u, C70D.class);
                C70E c70e = (C70E) InterfaceC1518978u.A00(interfaceC1518978u, C70E.class);
                C70H c70h = (C70H) InterfaceC1518978u.A00(interfaceC1518978u, C70H.class);
                C70I c70i = (C70I) InterfaceC1518978u.A00(interfaceC1518978u, C70I.class);
                C1509770r c1509770r = (C1509770r) InterfaceC1518978u.A00(interfaceC1518978u, C1509770r.class);
                C24750yX.A0G(c137236bs, 0);
                C18Q.A0J(1, c70d, c70e, c70h, c70i);
                C24750yX.A0G(c1509770r, 5);
                if (c70d.A05 || c70e.A01 || c70h.A07 || c70i.A01) {
                    i = 48;
                } else {
                    i = 16;
                    if (c1509770r.A02) {
                    }
                }
                AbstractC93744aC.A1K(c137236bs, i);
                return;
            }
            if (composerEvent instanceof PauseKeyboardTimeoutEvent) {
                A00(c137236bs);
                C146906tL c146906tL5 = this.A05;
                c146906tL2 = this.A04;
                C146906tL.A01(c146906tL5, C24750yX.A0U(c146906tL5, c146906tL2));
                scheduledFutureSchedule = null;
                c146906tL2.A00 = scheduledFutureSchedule;
            }
            if (composerEvent instanceof UpdateSoftInputMode) {
                A00(c137236bs);
                Fragment fragment = this.A02;
                UpdateSoftInputMode updateSoftInputMode = (UpdateSoftInputMode) composerEvent;
                AbstractC93754aD.A1K(c137236bs, updateSoftInputMode);
                if (fragment != null) {
                    FragmentActivity activity2 = fragment.getActivity();
                    if (activity2 != null && (window = activity2.getWindow()) != null && (activity = fragment.getActivity()) != null && activity.hasWindowFocus()) {
                        window.setSoftInputMode(updateSoftInputMode.A00);
                        return;
                    }
                    View view2 = fragment.mView;
                    if (view2 == null || (rootView = view2.getRootView()) == null) {
                        return;
                    }
                    Object systemService = c137236bs.A00.getSystemService("window");
                    ViewManager viewManager = systemService instanceof WindowManager ? (ViewManager) systemService : null;
                    ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
                    WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                    if (viewManager == null || layoutParams2 == null) {
                        return;
                    }
                    layoutParams2.softInputMode = updateSoftInputMode.A00;
                    viewManager.updateViewLayout(rootView, layoutParams2);
                    return;
                }
                return;
            }
            if (!(composerEvent instanceof RequestHideSoftInput)) {
                return;
            }
            A00(c137236bs);
            Fragment fragment2 = this.A02;
            runnable = (Runnable) this.A06.A00;
            c146906tL = this.A05;
            c146906tL2 = this.A04;
            C18Q.A0J(0, c137236bs, runnable, c146906tL, c146906tL2);
            if (fragment2 == null || (view = fragment2.mView) == null) {
                return;
            }
            AbstractC93754aD.A14(c137236bs.A00);
            c187438rn = new C187438rn(15, c137236bs, view);
        }
        c146906tL.A00 = true;
        Object obj = c137236bs.A01.get(EBH.class);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        C146846tF c146846tF = ((C143526nJ) ((EBH) obj)).A02;
        if (c146846tF == null) {
            C18960nH.A0F("ComposerEventQueueImpl", "Null composer controller.");
        } else if (!c146846tF.A01) {
            c146846tF.A01 = true;
        }
        c187438rn.invoke();
        Future future2 = (Future) c146906tL2.A00;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16426);
        if (future2 != null) {
            future2.cancel(false);
        }
        scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, 500L, TimeUnit.MILLISECONDS);
        c146906tL2.A00 = scheduledFutureSchedule;
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00(c137236bs);
    }
}
