package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;

/* renamed from: X.6Sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134376Sl {
    public View A00;
    public C155807Qs A01;
    public C155807Qs A02;
    public String A03;
    public boolean A04;
    public final HU3 A05;
    public final C113475Ty A06;

    public C134376Sl() {
        C113475Ty c113475Ty = new C113475Ty((C113465Tw) new C271918d(49282).get());
        c113475Ty.A09(C865641e.A02(25.0d, 5.0d));
        c113475Ty.A06(1.0d);
        c113475Ty.A02();
        this.A06 = c113475Ty;
        this.A04 = true;
        this.A05 = new HU3() { // from class: X.6I0
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVW(C113475Ty c113475Ty2) {
                C24750yX.A0G(c113475Ty2, 0);
                C134376Sl c134376Sl = this.A00;
                if (c134376Sl.A04) {
                    return;
                }
                double d = c113475Ty2.A09.A00;
                if (d == 1.0299999713897705d) {
                    View view = c134376Sl.A00;
                    if (view != null) {
                        view.postDelayed(new RunnableC43024KUy(c134376Sl, c113475Ty2), 220L);
                        return;
                    }
                    return;
                }
                if (d == 1.0d) {
                    c134376Sl.A03 = null;
                    C134376Sl.A00(c134376Sl);
                }
            }

            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty2) {
                String str;
                C155807Qs c155807Qs;
                ViewGroup viewGroup;
                C24750yX.A0G(c113475Ty2, 0);
                C134376Sl c134376Sl = this.A00;
                if (c134376Sl.A04 || (str = c134376Sl.A03) == null || (c155807Qs = c134376Sl.A02) == null || (viewGroup = c155807Qs.A00) == null || !str.equals(viewGroup.getTag(R.id._name_removed__res_0x7f0b0df1))) {
                    c134376Sl.A01();
                    return;
                }
                View view = c134376Sl.A00;
                float f = (float) c113475Ty2.A09.A00;
                if (view != null) {
                    view.setScaleX(f);
                    view.setScaleY(f);
                }
            }
        };
    }

    public static final void A00(C134376Sl c134376Sl) {
        ViewGroup viewGroup;
        C155807Qs c155807Qs = c134376Sl.A02;
        if (c155807Qs != null && (viewGroup = c155807Qs.A00) != null) {
            viewGroup.setClipChildren(c155807Qs.A01);
            viewGroup.setClipToPadding(c155807Qs.A02);
        }
        c134376Sl.A01 = null;
        c134376Sl.A01 = null;
        c134376Sl.A00 = null;
    }

    public final void A01() {
        if (this.A04) {
            return;
        }
        C113475Ty c113475Ty = this.A06;
        c113475Ty.A08.A01();
        c113475Ty.A04();
        c113475Ty.A02();
        View view = this.A00;
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        A00(this);
        this.A03 = null;
        this.A04 = true;
    }
}
