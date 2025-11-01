package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;

/* renamed from: X.1rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC41551rr {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f A[PHI: r6
      0x006f: PHI (r6v1 boolean) = (r6v0 boolean), (r6v3 boolean) binds: [B:37:0x006c, B:8:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Activity activity, View view, int i, int i2, int i3, int i4) {
        boolean zAON;
        boolean zAOM;
        View viewFindViewById;
        View viewFindViewById2;
        InterfaceC882149b interfaceC882149b;
        boolean z = activity instanceof InterfaceC882149b;
        if (!z || (interfaceC882149b = (InterfaceC882149b) activity) == null) {
            zAON = false;
            if (!z) {
                zAOM = false;
            }
            viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b1542);
            if (viewFindViewById != null) {
                boolean z2 = A05() ? zAON : false;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i2);
                if (!z2) {
                    layoutParams.setMargins(0, -i2, 0, 0);
                }
                viewFindViewById.setLayoutParams(layoutParams);
            }
            viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b162f);
            if (viewFindViewById2 != null) {
                boolean z3 = A05() ? zAOM : false;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, i4);
                layoutParams2.gravity = 80;
                if (!z3) {
                    layoutParams2.setMargins(0, 0, 0, -i4);
                }
                viewFindViewById2.setLayoutParams(layoutParams2);
            }
            if (viewFindViewById != null || zAON) {
                i2 = 0;
            }
            if (viewFindViewById2 != null || zAOM) {
                i4 = 0;
            }
            view.setPadding(i, i2, i3, i4);
        }
        zAON = interfaceC882149b.AON();
        InterfaceC882149b interfaceC882149b2 = (InterfaceC882149b) activity;
        if (interfaceC882149b2 != null) {
            zAOM = interfaceC882149b2.AOM();
        }
        viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b1542);
        if (viewFindViewById != null) {
        }
        viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b162f);
        if (viewFindViewById2 != null) {
        }
        if (viewFindViewById != null) {
            i2 = 0;
        }
        if (viewFindViewById2 != null) {
            i4 = 0;
        }
        view.setPadding(i, i2, i3, i4);
    }

    public static final void A01(Activity activity, ViewGroup viewGroup) {
        View view = new View(activity);
        view.setBackground(new ColorDrawable(C41601rw.A02.A03(activity, EnumC41571rt.A0x)));
        view.setId(R.id._name_removed__res_0x7f0b162f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 80;
        layoutParams.setMargins(0, 0, 0, 0);
        view.setLayoutParams(layoutParams);
        view.bringToFront();
        viewGroup.addView(view);
    }

    public static final void A02(Activity activity, ViewGroup viewGroup) {
        View view = new View(activity);
        view.setBackgroundColor(C41601rw.A02.A03(activity, EnumC41571rt.A0x));
        view.setId(R.id._name_removed__res_0x7f0b1542);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 0);
        layoutParams.setMargins(0, 0, 0, 0);
        view.setLayoutParams(layoutParams);
        view.bringToFront();
        viewGroup.addView(view);
    }

    public static final void A03(final Activity activity, boolean z) {
        final ViewGroup viewGroup;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (AbstractC41561rs.A01(activity) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378182232852922706L) && (viewGroup = (ViewGroup) activity.findViewById(android.R.id.content)) != null) {
            viewGroup.setClipToPadding(false);
            if (z) {
                A02(activity, viewGroup);
            }
            A01(activity, viewGroup);
            AbstractC41631rz.A00(viewGroup, new InterfaceC75653dP() { // from class: X.1ry
                @Override // p000X.InterfaceC75653dP
                public boolean A97(int i, int i2, int i3, int i4) {
                    AbstractC41551rr.A00(activity, viewGroup, i, i2, i3, i4);
                    return false;
                }
            });
        }
    }

    public static final void A04(final Activity activity, boolean z, boolean z2) {
        final ViewGroup viewGroup;
        if (!AbstractC41561rs.A01(activity) || (viewGroup = (ViewGroup) activity.findViewById(android.R.id.content)) == null) {
            return;
        }
        View viewFindViewById = viewGroup.findViewById(R.id._name_removed__res_0x7f0b1542);
        if (z) {
            if (viewFindViewById == null) {
                A02(activity, viewGroup);
            }
        } else if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        View viewFindViewById2 = viewGroup.findViewById(R.id._name_removed__res_0x7f0b162f);
        if (z2) {
            if (viewFindViewById2 == null) {
                A01(activity, viewGroup);
            }
        } else if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
        AbstractC41631rz.A00(viewGroup, new InterfaceC75653dP() { // from class: X.3Pz
            @Override // p000X.InterfaceC75653dP
            public boolean A97(int i, int i2, int i3, int i4) {
                AbstractC41551rr.A00(activity, viewGroup, i, i2, i3, i4);
                return false;
            }
        });
    }

    public static final boolean A05() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339223643029871L);
    }
}
