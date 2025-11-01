package com.facebook.fixie.fixes.memory.leak;

import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.List;
import p000X.AbstractC12040Wu;
import p000X.AbstractC23570vN;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0K2;
import p000X.C0LY;
import p000X.C0X0;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1To;
import p000X.C3W3;
import p000X.C64562wC;
import p000X.C95644dr;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MemoryLeakFixer extends AbstractC23570vN implements Application.ActivityLifecycleCallbacks {
    public final long A00;
    public final Handler A01;
    public final AbstractC12040Wu A02;
    public final C95644dr A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final long A07;
    public final Context A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MemoryLeakFixer(C95644dr c95644dr, C0LY c0ly) {
        boolean z;
        boolean z2;
        boolean z3;
        long jA0B;
        boolean z4;
        long jA0B2;
        super(c0ly);
        this.A02 = new C64562wC(this, 0);
        this.A03 = c95644dr;
        this.A08 = ((C0K2) c0ly).A01;
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        boolean z5 = true;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z = C18N.A1X(C1CO.A08(), 36316787466776214L);
        }
        this.A09 = z;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z2 = C18N.A1X(C1CO.A08(), 36316787466841751L);
        }
        this.A06 = z2;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z3 = C18N.A1X(C1CO.A08(), 36316787467234970L);
        }
        this.A05 = z3;
        this.A04 = AnonymousClass001.A1S(c0lyA0T);
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            jA0B = C18N.A0B(C1CO.A08(), 36598262444003800L);
        } else {
            jA0B = LocationComponentOptions.STALE_STATE_DELAY_MS;
        }
        this.A00 = jA0B;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z4 = C18N.A1X(C1CO.A08(), 36316787468152486L);
        }
        this.A0A = z4;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            jA0B2 = C18N.A0B(C1CO.A08(), 36598262444921305L);
        } else {
            jA0B2 = 0;
        }
        this.A07 = Math.max(0L, jA0B2);
        this.A01 = c0ly.Aav();
        if (!z && !z2 && !z4) {
            z5 = false;
        }
        this.A0B = z5;
    }

    public static void A00(C0X0 c0x0, long j, long j2) {
        List<Fragment> listA0B = c0x0.A0U.A0B();
        if (listA0B.isEmpty()) {
            return;
        }
        C0A7 c0a7 = new C0A7(c0x0);
        for (Fragment fragment : listA0B) {
            if (j < j2) {
                A00(fragment.getChildFragmentManager(), 1 + j, j2);
            }
            c0a7.A0L(fragment);
        }
        c0a7.A09();
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "MemoryLeakFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        Activity activityA00;
        if (this.A0B) {
            ActivityThread.currentActivityThread().getApplication().registerActivityLifecycleCallbacks(this);
            if (this.A06 && (activityA00 = C1To.A00()) != null && (activityA00 instanceof FragmentActivity)) {
                ((FragmentActivity) activityA00).BH4().A1I(this.A02, true);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.A06 && activity != null && (activity instanceof FragmentActivity)) {
            ((FragmentActivity) activity).BH4().A1I(this.A02, true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.A09) {
            Handler handler = this.A01;
            boolean z = this.A05;
            boolean z2 = this.A04;
            C95644dr c95644dr = this.A03;
            C3W3 c3w3 = new C3W3();
            c3w3.A01 = AbstractC93734aB.A1C(activity);
            c3w3.A00 = c95644dr;
            c3w3.A03 = z;
            c3w3.A02 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            handler.postDelayed(c3w3, this.A00);
        }
        if (this.A0A && (activity instanceof FragmentActivity)) {
            A00(((FragmentActivity) activity).BH4(), 0L, this.A07);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
