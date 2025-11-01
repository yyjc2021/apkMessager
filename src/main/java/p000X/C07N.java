package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.07N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C07N {
    public final CopyOnWriteArrayList A00 = new CopyOnWriteArrayList();
    public final C0X0 A01;

    public final void A00(Bundle bundle, View view, Fragment fragment, boolean z) {
        C24750yX.A0G(view, 1);
        C0X0 c0x0 = this.A01;
        Fragment fragmentA0W = c0x0.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A00(bundle, view, fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A05(view, fragment, c0x0);
            }
        }
    }

    public final void A04(Bundle bundle, Fragment fragment, boolean z) {
        Fragment fragmentA0W = this.A01.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A04(bundle, fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A04(bundle, fragment);
            }
        }
    }

    public final void A01(Bundle bundle, Fragment fragment) {
        Fragment fragmentA0W = this.A01.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A01(bundle, fragment);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public final void A02(Bundle bundle, Fragment fragment, boolean z) {
        Fragment fragmentA0W = this.A01.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A02(bundle, fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A03(bundle, fragment);
            }
        }
    }

    public final void A03(Bundle bundle, Fragment fragment, boolean z) {
        Fragment fragmentA0W = this.A01.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A03(bundle, fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A07(fragment);
            }
        }
    }

    public final void A05(Fragment fragment) {
        Fragment fragmentA0W = this.A01.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A05(fragment);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public final void A06(Fragment fragment, boolean z) {
        C0X0 c0x0 = this.A01;
        Context context = c0x0.A05.A01;
        Fragment fragmentA0W = c0x0.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A06(fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A02(context, fragment, c0x0);
            }
        }
    }

    public final void A07(Fragment fragment, boolean z) {
        C0X0 c0x0 = this.A01;
        Fragment fragmentA0W = c0x0.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A07(fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A0C(fragment, c0x0);
            }
        }
    }

    public final void A08(Fragment fragment, boolean z) {
        C0X0 c0x0 = this.A01;
        Fragment fragmentA0W = c0x0.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A08(fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A0A(fragment, c0x0);
            }
        }
    }

    public final void A09(Fragment fragment, boolean z) {
        Fragment fragmentA0W = this.A01.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A09(fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A06(fragment);
            }
        }
    }

    public final void A0A(Fragment fragment, boolean z) {
        Fragment fragmentA0W = this.A01.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A0A(fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A08(fragment);
            }
        }
    }

    public final void A0B(Fragment fragment, boolean z) {
        Fragment fragmentA0W = this.A01.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A0B(fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A09(fragment);
            }
        }
    }

    public final void A0C(Fragment fragment, boolean z) {
        Fragment fragmentA0W = this.A01.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A0C(fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A01();
            }
        }
    }

    public final void A0D(Fragment fragment, boolean z) {
        C0X0 c0x0 = this.A01;
        Fragment fragmentA0W = c0x0.A0W();
        if (fragmentA0W != null) {
            fragmentA0W.getParentFragmentManager().A0T.A0D(fragment, true);
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C08320Er c08320Er = (C08320Er) it.next();
            if (!z || c08320Er.A01) {
                c08320Er.A00.A0B(fragment, c0x0);
            }
        }
    }

    public C07N(C0X0 c0x0) {
        this.A01 = c0x0;
    }
}
