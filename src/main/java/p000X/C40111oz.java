package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1oz */
/* loaded from: classes2.dex */
public final class C40111oz {
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final Fragment A04;
    public final C40101oy A05;

    public C40111oz(Fragment fragment, C40101oy c40101oy) {
        C40091ox c40091oxApp;
        C24750yX.A0G(c40101oy, 2);
        this.A04 = fragment;
        LifecycleOwner lifecycleOwner = fragment.mParentFragment;
        boolean z = true;
        if ((lifecycleOwner instanceof C4Le) && ((c40091oxApp = ((C4Le) lifecycleOwner).App()) == null || !c40091oxApp.A00.A03)) {
            z = false;
        }
        this.A01 = z;
        this.A05 = c40101oy;
        A00(this);
    }

    public static final void A00(C40111oz c40111oz) {
        Iterator it = c40111oz.A05.A01.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onVisibilityFlagChange");
        }
    }

    public static final void A01(C40111oz c40111oz) {
        C40101oy c40101oy = c40111oz.A05;
        Fragment fragment = c40111oz.A04;
        boolean z = c40111oz.A03;
        Iterator it = c40101oy.A00.iterator();
        while (it.hasNext()) {
            ((AnonymousClass452) it.next()).C6p(fragment, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C40111oz c40111oz) {
        boolean z;
        C40091ox c40091oxApp;
        boolean z2 = c40111oz.A03;
        if (c40111oz.A02 && c40111oz.A01) {
            z = true;
            if (c40111oz.A00 > 0) {
            }
        } else {
            z = false;
        }
        c40111oz.A03 = z;
        if (z != z2) {
            List listA00 = AbstractC48412Bi.A00(c40111oz.A04);
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                LifecycleOwner lifecycleOwner = (Fragment) listA00.get(i);
                if ((lifecycleOwner instanceof C4Le) && (c40091oxApp = ((C4Le) lifecycleOwner).App()) != null) {
                    boolean z3 = c40111oz.A03;
                    C40111oz c40111oz2 = c40091oxApp.A00;
                    if (c40111oz2.A01 != z3) {
                        c40111oz2.A01 = z3;
                        A02(c40111oz2);
                    }
                    A00(c40111oz2);
                }
            }
            A01(c40111oz);
        }
    }
}
