package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ConcurrentModificationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1dI */
/* loaded from: classes2.dex */
public final class C34061dI implements InterfaceC89444Fd {
    public final C0X0 A00;
    public final C273418w A01 = C273518x.A00(16424);
    public final /* synthetic */ C0X0 A02;

    public C34061dI(C0X0 c0x0) {
        this.A02 = c0x0;
        this.A00 = c0x0;
    }

    @NeverInline
    public static final Fragment A00(C34061dI c34061dI, int i) {
        return A01(c34061dI, new C61822rC(i, 1, c34061dI));
    }

    public static final Fragment A01(C34061dI c34061dI, final Function0 function0) throws InterruptedException {
        try {
            return (Fragment) function0.invoke();
        } catch (ConcurrentModificationException unused) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final AtomicReference atomicReference = new AtomicReference(null);
            C273418w.A07(c34061dI.A01).A06(new Runnable() { // from class: X.3Z7
                public static final String __redex_internal_original_name = "HomeNavigationFragmentLocator$getFragmentForceUiThread$1";

                @Override // java.lang.Runnable
                public final void run() {
                    atomicReference.set(function0.invoke());
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(5L, TimeUnit.SECONDS);
            } catch (InterruptedException unused2) {
            }
            return (Fragment) atomicReference.get();
        }
    }

    public final Fragment A02() {
        return A01(this, new C62002rU("main_content_fragment_tag", this, 1));
    }

    public final Fragment A03() {
        int i;
        if (A09()) {
            i = R.id._name_removed__res_0x7f0b16cc;
        } else if (A05()) {
            i = R.id._name_removed__res_0x7f0b0a42;
        } else if (A07()) {
            i = R.id._name_removed__res_0x7f0b0f06;
        } else if (A08()) {
            i = R.id._name_removed__res_0x7f0b13d4;
        } else {
            Fragment fragmentA00 = A00(this, R.id._name_removed__res_0x7f0b08c8);
            if (fragmentA00 == null || fragmentA00.isHidden()) {
                Fragment fragmentA002 = A00(this, R.id._name_removed__res_0x7f0b16eb);
                if (fragmentA002 == null || fragmentA002.isHidden()) {
                    if (A06()) {
                        return A01(this, new C62002rU("main_content_fragment_tag", this, 1));
                    }
                    return null;
                }
                i = R.id._name_removed__res_0x7f0b16eb;
            } else {
                i = R.id._name_removed__res_0x7f0b08c8;
            }
        }
        return A00(this, i);
    }

    public boolean A04() {
        C22560Anf c22560Anf;
        Fragment fragmentA0a = this.A02.A0a("drawer_fragment_tag");
        if (fragmentA0a == null || !(fragmentA0a instanceof C22560Anf) || (c22560Anf = (C22560Anf) fragmentA0a) == null || fragmentA0a.isHidden()) {
            return false;
        }
        return c22560Anf.A0C.A04.BbF() || c22560Anf.A0G;
    }

    public final boolean A05() {
        Fragment fragmentA00 = A00(this, R.id._name_removed__res_0x7f0b0a42);
        return (fragmentA00 == null || fragmentA00.isHidden()) ? false : true;
    }

    public final boolean A06() throws InterruptedException {
        Fragment fragmentA01 = A01(this, new C62002rU("main_content_fragment_tag", this, 1));
        return (fragmentA01 == null || fragmentA01.isHidden()) ? false : true;
    }

    public final boolean A07() {
        Fragment fragmentA00 = A00(this, R.id._name_removed__res_0x7f0b0f06);
        return (fragmentA00 == null || fragmentA00.isHidden()) ? false : true;
    }

    public final boolean A08() {
        Fragment fragmentA00 = A00(this, R.id._name_removed__res_0x7f0b13d4);
        return (fragmentA00 == null || fragmentA00.isHidden()) ? false : true;
    }

    public final boolean A09() {
        Fragment fragmentA00 = A00(this, R.id._name_removed__res_0x7f0b16cc);
        return (fragmentA00 == null || fragmentA00.isHidden()) ? false : true;
    }

    @Override // p000X.InterfaceC89444Fd
    public Fragment Akg() {
        return this.A02.A0a("drawer_fragment_tag");
    }
}
