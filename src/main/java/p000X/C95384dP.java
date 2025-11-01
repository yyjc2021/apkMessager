package p000X;

import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.TransactionTooLargeException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.C95384dP;

/* renamed from: X.4dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95384dP extends AbstractC23570vN implements InterfaceC17040jX {
    public WeakReference A00;
    public WeakReference A01;
    public final Application.ActivityLifecycleCallbacks A02;
    public final boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95384dP(C0LY c0ly) {
        boolean z;
        super(c0ly);
        this.A01 = AbstractC93734aB.A1C(null);
        this.A00 = AbstractC93734aB.A1C(null);
        this.A02 = new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.fixie.fixes.common.TransactionTooLargeDebugger$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
                C95384dP c95384dP = this.A00;
                c95384dP.A01 = new WeakReference(bundle);
                c95384dP.A00 = new WeakReference(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                C95384dP c95384dP = this.A00;
                c95384dP.A01 = new WeakReference(bundle);
                c95384dP.A00 = new WeakReference(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }
        };
        if (AbstractC93734aB.A0T(this) != null) {
            AbstractC93764aE.A0g();
            z = C18N.A1X(C1CO.A08(), 36316787462188657L);
        }
        this.A03 = z;
    }

    public static long A00(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.dataSize();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p000X.InterfaceC17040jX
    public void BR5(Thread thread, Throwable th) throws JSONException {
        if (!(th instanceof RuntimeException) || th.getCause() == null) {
            return;
        }
        Throwable cause = th.getCause();
        Bundle bundle = (Bundle) this.A01.get();
        Object obj = this.A00.get();
        if (!(cause instanceof TransactionTooLargeException) || obj == null || bundle == null) {
            return;
        }
        for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
            if (stackTraceElement.getMethodName().endsWith("activityStopped")) {
                C3MU c3mu = new C3MU(this);
                JSONObject jSONObjectA00 = C3MU.A00(c3mu, bundle, new LinkedList(), A00(bundle));
                c3mu.A02 = jSONObjectA00;
                try {
                    AbstractC83773um.A00(jSONObjectA00, "Call parse() before getting result");
                    jSONObjectA00.put("v", "v1.6.0");
                    jSONObjectA00.put("blame_activity", AnonymousClass001.A0Y(obj));
                    C19510oB.A06(AbstractC19630oQ.AAT, jSONObjectA00.toString());
                } catch (JSONException e) {
                    A08(e);
                }
                List listA0u = c3mu.A01;
                if (listA0u == null) {
                    listA0u = AnonymousClass001.A0u(0);
                }
                TransactionTooLargeException transactionTooLargeException = new TransactionTooLargeException(AbstractC10760Rg.A0X("bundle size ", A00(bundle), AbstractC50862Ofx.A00(22)));
                ArrayList arrayListA0u = AnonymousClass001.A0u(listA0u.size() + 1);
                Iterator it = listA0u.iterator();
                while (it.hasNext()) {
                    arrayListA0u.add(new StackTraceElement(AnonymousClass001.A0h(it), "onSaveInstanceState", null, -1));
                }
                Class<?> cls = obj.getClass();
                arrayListA0u.add(new StackTraceElement(cls.getName(), "onSaveInstanceState", AbstractC10760Rg.A0Z(cls.getSimpleName(), ".java"), -1));
                transactionTooLargeException.setStackTrace((StackTraceElement[]) arrayListA0u.toArray(new StackTraceElement[0]));
                cause.initCause(transactionTooLargeException);
                return;
            }
        }
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "TransactionTooLargeDebugger";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A03) {
            ActivityThread.currentActivityThread().getApplication().registerActivityLifecycleCallbacks(this.A02);
            C17000jT.A03(this, 100);
        }
    }
}
