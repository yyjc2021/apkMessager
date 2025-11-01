package p000X;

import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import com.facebook.endtoend.EndToEnd;
import com.facebook.jni.HybridData;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import p000X.C5FU;

/* renamed from: X.4dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95664dt extends AbstractC23570vN {
    public final long A00;
    public final Handler A01;
    public final AbstractC12040Wu A02;
    public final C95644dr A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95664dt(C95644dr c95644dr, C0LY c0ly) {
        boolean z;
        long jA0B;
        super(c0ly);
        this.A02 = new C64562wC(this, 1);
        this.A03 = c95644dr;
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        boolean z2 = true;
        if (!AbstractC95704dx.A00 || c0lyA0T == null) {
            z = false;
        } else {
            AbstractC93764aE.A0g();
            if (EndToEnd.A05() || C18N.A1X(C1CO.A08(), 36316787466514067L)) {
                z = true;
            }
        }
        this.A05 = z;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            if (!EndToEnd.A05() && !C18N.A1X(C1CO.A08(), 36316787466579604L)) {
                z2 = false;
            }
        }
        this.A04 = z2;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            jA0B = C18N.A0B(C1CO.A08(), 36598262443348437L);
        } else {
            jA0B = 60000;
        }
        this.A00 = jA0B;
        this.A01 = c0ly.Aav();
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "ObjectCountDebugger";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.A05) {
            ActivityThread.currentActivityThread().getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.fixie.fixes.memory.leak.ObjectCountDebugger$2
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    C5FU.A04.A00(activity.getClass());
                    if (activity instanceof FragmentActivity) {
                        ((FragmentActivity) activity).BH4().A1I(this.A00.A02, true);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    if (activity instanceof FragmentActivity) {
                        ((FragmentActivity) activity).BH4().A1H(this.A00.A02);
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
            });
            Activity activityA00 = C1To.A00();
            if (activityA00 != null) {
                C5FU.A04.A00(activityA00.getClass());
                if (activityA00 instanceof FragmentActivity) {
                    ((FragmentActivity) activityA00).BH4().A1I(this.A02, true);
                }
            }
            if (!this.A04 || this.A03 == null) {
                return;
            }
            this.A01.postDelayed(new Runnable() { // from class: X.4fy
                public static final String __redex_internal_original_name = "ObjectCountDebugger$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.A00.A03 != null) {
                        C5FU c5fu = C5FU.A04;
                        Class[] clsArr = {C41681s6.class, ComponentTree.class, C2HB.class, LithoView.class, C51612Qg.class, InterfaceC89604Fx.class, InterfaceC50532OXf.class, C118805ie.class, InterfaceC163837l8.class, C118815if.class, HybridData.class, C118825ig.class, C118835ih.class, C118845ii.class};
                        synchronized (c5fu) {
                            int i = 0;
                            do {
                                Class cls = clsArr[i];
                                if (cls != null && c5fu.A00 < 137 && c5fu.A01.add(cls)) {
                                    Class[] clsArr2 = c5fu.A02;
                                    int i2 = c5fu.A00;
                                    c5fu.A00 = i2 + 1;
                                    clsArr2[i2] = cls;
                                }
                                i++;
                            } while (i < 14);
                        }
                    }
                }
            }, this.A00);
        }
    }
}
