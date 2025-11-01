package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public abstract class JY9 {
    public HMJ A00;
    public InterfaceC44202Ksk A01;
    public final Context A02;
    public final View A03;
    public final K2O A04;
    public final C40981JaB A05;

    public JY9(Context context, View view, int i) {
        this.A02 = context;
        this.A03 = view;
        K2O k2o = new K2O(context);
        this.A04 = k2o;
        k2o.A03 = new C42288K1t(this);
        C40981JaB c40981JaB = new C40981JaB(context, view, k2o, R.attr._name_removed__res_0x7f040acf, 0, false);
        this.A05 = c40981JaB;
        c40981JaB.A00 = i;
        c40981JaB.A02 = new C34527Gaz(this, 1);
    }

    public void A00() {
        C40981JaB c40981JaB = this.A05;
        c40981JaB.A05 = true;
        K22 k22 = c40981JaB.A03;
        if (k22 != null) {
            k22.A02(true);
        }
    }

    public void A01() {
        if (!this.A05.A03()) {
            throw AnonymousClass001.A0P("MenuPopupHelper cannot be used without an anchor");
        }
    }
}
