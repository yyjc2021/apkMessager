package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.NbE */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48801NbE implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2827$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public ViewOnClickListenerC48801NbE(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f2827$t = i;
        this.A02 = obj;
        this.A01 = obj3;
        this.A03 = z;
        this.A00 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        C10C c10c;
        if (this.f2827$t != 0) {
            iA05 = C0DX.A05(-48903219);
            LT8 lt8 = (LT8) this.A02;
            NP2 np2 = lt8.A08;
            if (np2 != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("retry_button_on_loading_screen", "false");
                np2.A0C(EnumC46668MKu.A0l, mapA0w);
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(AbstractC165617oR.A0y("UNSUPPORTED_DEVICE", "UNSUPPORTED_GENERIC"));
            N3O n3o = (N3O) this.A01;
            String str = n3o.A06;
            if (str != null && str.length() != 0) {
                C09a c09aA00 = C09a.A00();
                synchronized (c09aA00) {
                    c10c = c09aA00.A04;
                    if (c10c == null) {
                        C07760Cd c07760Cd = c09aA00.A06;
                        if (c07760Cd == null) {
                            c07760Cd = new C07760Cd(C23940wd.A0A, C23940wd.A09);
                            c09aA00.A06 = c07760Cd;
                        }
                        c10c = new C10C(c07760Cd, null, ((C23940wd) c09aA00).A05, ((C23940wd) c09aA00).A06);
                        c09aA00.A04 = c10c;
                    }
                }
                c10c.A0B(lt8.requireContext(), AbstractC44812L6r.A09(str));
            } else if (arrayListA0v.contains(n3o.A00())) {
                lt8.A1Y();
            } else if (this.A03) {
                FragmentActivity activity = lt8.getActivity();
                if (activity != null) {
                    activity.recreate();
                }
            } else {
                lt8.A0V = false;
                ViewGroup viewGroup = lt8.A01;
                if (viewGroup != null) {
                    viewGroup.removeView((View) this.A00);
                }
                LT8.A03(lt8);
            }
            i = 2085683857;
        } else {
            iA05 = C0DX.A05(1016289282);
            GDP gdp = (GDP) AbstractC165617oR.A0o(this.A00);
            if (C18P.A1Q(98344)) {
                long j = gdp.A00;
                if (j != 0) {
                    gdp.A01.flowMarkPoint(j, "block_click");
                }
            }
            ((C34150G9l) this.A01).A00(this.A03);
            i = 1474017728;
        }
        C0DX.A0B(i, iA05);
    }
}
