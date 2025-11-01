package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

@Deprecated
/* renamed from: X.0X6, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0X6 extends C0X5 {
    public C0A7 A00 = null;
    public Fragment A01 = null;
    public boolean A02;
    public final C0X0 A03;

    public abstract Fragment A0K(int i);

    @Override // p000X.C0X5
    public void A0A(ViewGroup viewGroup) {
        C0A7 c0a7 = this.A00;
        if (c0a7 != null) {
            if (!this.A02) {
                try {
                    this.A02 = true;
                    c0a7.A09();
                } finally {
                    this.A02 = false;
                }
            }
            this.A00 = null;
        }
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        if (this.A00 == null) {
            this.A00 = new C0A7(this.A03);
        }
        long jA0J = A0J(i);
        int id = viewGroup.getId();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("android:switcher:");
        sbA0k.append(id);
        sbA0k.append(":");
        sbA0k.append(jA0J);
        Fragment fragmentA0a = this.A03.A0a(sbA0k.toString());
        if (fragmentA0a != null) {
            this.A00.A0I(fragmentA0a);
        } else {
            fragmentA0a = A0K(i);
            C0A7 c0a7 = this.A00;
            int id2 = viewGroup.getId();
            int id3 = viewGroup.getId();
            StringBuilder sbA0n = AnonymousClass001.A0n("android:switcher:");
            sbA0n.append(id3);
            sbA0n.append(":");
            sbA0n.append(jA0J);
            c0a7.A0S(fragmentA0a, sbA0n.toString(), id2);
        }
        if (fragmentA0a != this.A01) {
            fragmentA0a.setMenuVisibility(false);
            fragmentA0a.setUserVisibleHint(false);
        }
        return fragmentA0a;
    }

    @Override // p000X.C0X5
    public void A0G(ViewGroup viewGroup, Object obj, int i) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.A01;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.A01.setUserVisibleHint(false);
            }
            fragment.setMenuVisibility(true);
            fragment.setUserVisibleHint(true);
            this.A01 = fragment;
        }
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        Fragment fragment = (Fragment) obj;
        C0A7 c0a7 = this.A00;
        if (c0a7 == null) {
            c0a7 = new C0A7(this.A03);
            this.A00 = c0a7;
        }
        c0a7.A0J(fragment);
        if (fragment.equals(this.A01)) {
            this.A01 = null;
        }
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Deprecated
    public C0X6(C0X0 c0x0) {
        this.A03 = c0x0;
    }

    @Override // p000X.C0X5
    public void A0B(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ViewPager with adapter ");
        sbA0k.append(this);
        throw AnonymousClass001.A0Q(" requires a view id", sbA0k);
    }

    public long A0J(int i) {
        return i;
    }
}
