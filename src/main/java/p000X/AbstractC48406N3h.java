package p000X;

import android.app.Activity;
import android.app.PendingIntent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.Reference;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.N3h */
/* loaded from: classes9.dex */
public abstract class AbstractC48406N3h {
    public OYH A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0077  */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0A7] */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.LLO, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.LLO, androidx.fragment.app.Fragment] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static OYH A01(Object obj) {
        OYH oyh;
        Activity activity;
        WeakHashMap weakHashMap;
        FragmentC44987LGn fragmentC44987LGn;
        if (obj instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) obj;
            WeakHashMap weakHashMap2 = LLO.A01;
            Reference reference = (Reference) weakHashMap2.get(fragmentActivity);
            if (reference == null || (oyh = (LLO) reference.get()) == null) {
                try {
                    ?? r2 = (LLO) fragmentActivity.BH4().A0a("SLifecycleFragmentImpl");
                    if (r2 != 0) {
                        boolean z = r2.mRemoving;
                        fragmentC44987LGn = r2;
                        weakHashMap = weakHashMap2;
                        activity = fragmentActivity;
                        if (z) {
                            ?? llo = new LLO();
                            ?? A0F = AbstractC22357AkI.A0F(fragmentActivity);
                            A0F.A0R(llo, "SLifecycleFragmentImpl");
                            A0F.A07();
                            fragmentC44987LGn = llo;
                            weakHashMap = weakHashMap2;
                            activity = fragmentActivity;
                        }
                    }
                    weakHashMap.put(activity, AbstractC93734aB.A1C(fragmentC44987LGn));
                    return fragmentC44987LGn;
                } catch (ClassCastException e) {
                    throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                }
            }
            return oyh;
        }
        if (!(obj instanceof Activity)) {
            throw AnonymousClass001.A0L("Can't get fragment for unexpected activity.");
        }
        Activity activity2 = (Activity) obj;
        WeakHashMap weakHashMap3 = FragmentC44987LGn.A01;
        Reference reference2 = (Reference) weakHashMap3.get(activity2);
        if (reference2 == null || (oyh = (FragmentC44987LGn) reference2.get()) == null) {
            try {
                FragmentC44987LGn fragmentC44987LGn2 = (FragmentC44987LGn) activity2.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (fragmentC44987LGn2 != null) {
                    boolean zIsRemoving = fragmentC44987LGn2.isRemoving();
                    fragmentC44987LGn = fragmentC44987LGn2;
                    weakHashMap = weakHashMap3;
                    activity = activity2;
                    if (zIsRemoving) {
                        FragmentC44987LGn fragmentC44987LGn3 = new FragmentC44987LGn();
                        activity2.getFragmentManager().beginTransaction().add(fragmentC44987LGn3, "LifecycleFragmentImpl").commitAllowingStateLoss();
                        fragmentC44987LGn = fragmentC44987LGn3;
                        weakHashMap = weakHashMap3;
                        activity = activity2;
                    }
                }
                weakHashMap.put(activity, AbstractC93734aB.A1C(fragmentC44987LGn));
                return fragmentC44987LGn;
            } catch (ClassCastException e2) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            }
        }
        return oyh;
    }

    public void A02() {
    }

    public abstract void A03();

    public abstract void A04();

    public void A05(Bundle bundle) {
        C46813MRd c46813MRd;
        M8U m8u = (M8U) this;
        if (bundle != null) {
            AtomicReference atomicReference = m8u.A01;
            if (AbstractC44810L6p.A1S(bundle, "resolving_error")) {
                ConnectionResult connectionResult = new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"));
                int i = bundle.getInt("failed_client_id", -1);
                c46813MRd = new C46813MRd();
                c46813MRd.A01 = connectionResult;
                c46813MRd.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c46813MRd = null;
            }
            atomicReference.set(c46813MRd);
        }
    }

    public void A06(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (this instanceof C46490M8e) {
            C46490M8e c46490M8e = (C46490M8e) this;
            for (int i = 0; i < c46490M8e.A00.size(); i++) {
                O2H o2hA00 = C46490M8e.A00(c46490M8e, i);
                if (o2hA00 != null) {
                    printWriter.append((CharSequence) str).append("GoogleApiClient #").print(0);
                    printWriter.println(":");
                    o2hA00.A01.A0C(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
                }
            }
        }
    }
}
