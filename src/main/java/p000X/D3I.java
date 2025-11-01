package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes6.dex */
public final class D3I {
    public int A00;
    public int A01;
    public int A02;
    public final Context A03;

    public D3I() throws Resources.NotFoundException {
        Context contextA00 = FbInjector.A00();
        this.A03 = contextA00;
        contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002a);
        DisplayMetrics displayMetricsA08 = C18O.A08(contextA00);
        int i = displayMetricsA08.widthPixels;
        this.A02 = i;
        this.A01 = displayMetricsA08.heightPixels;
        this.A00 = i;
    }

    public static final void A00(D3I d3i) throws Resources.NotFoundException {
        DisplayMetrics displayMetricsA08 = C18O.A08(d3i.A03);
        if (d3i.A02 == displayMetricsA08.widthPixels && d3i.A01 == displayMetricsA08.heightPixels) {
            return;
        }
        Context context = d3i.A03;
        context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002a);
        DisplayMetrics displayMetricsA082 = C18O.A08(context);
        int i = displayMetricsA082.widthPixels;
        d3i.A02 = i;
        d3i.A01 = displayMetricsA082.heightPixels;
        d3i.A00 = i;
    }
}
