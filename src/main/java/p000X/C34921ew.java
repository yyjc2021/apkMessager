package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.lang.ref.WeakReference;

/* renamed from: X.1ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34921ew extends AbstractC90674Kz {
    public Context A00;
    public final WeakReference A01;

    public C34921ew(Fragment fragment, String str) {
        super(str);
        this.A01 = new WeakReference(fragment);
        fragment.getLifecycle().addObserver(new LifecycleObserver() { // from class: X.1ex
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                C34921ew c34921ew = this.A00;
                ((AbstractC90674Kz) c34921ew).A00 = true;
                C1CH c1ch = (C1CH) ((C4CX) C272118f.A01(65876));
                C0M4 c0m4 = c1ch.A00.A00;
                c0m4.get();
                if (!C33981d9.A00()) {
                    C33981d9 c33981d9 = (C33981d9) c0m4.get();
                    if (c33981d9.A02 == null) {
                        c33981d9.A0C.get();
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        C1BN.A06(interfaceC90234Iy);
                        c33981d9.A02 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875476848537L));
                    }
                    if ((!C33981d9.A00() && !c33981d9.A02.booleanValue()) || !((C33981d9) c0m4.get()).A05()) {
                        return;
                    }
                }
                c0m4.get();
                if (!C33981d9.A00()) {
                    C33981d9 c33981d92 = (C33981d9) c0m4.get();
                    Integer numValueOf = c33981d92.A05;
                    if (numValueOf == null) {
                        c33981d92.A0C.get();
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        numValueOf = Integer.valueOf((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350453488379L));
                        c33981d92.A05 = numValueOf;
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue != 100 && (iIntValue < 1 || c1ch.A02.nextInt(iIntValue) != 0)) {
                        return;
                    }
                }
                ((C33971d8) C273418w.A0D(c1ch.A01)).A08(c34921ew, "surface");
            }
        });
    }
}
