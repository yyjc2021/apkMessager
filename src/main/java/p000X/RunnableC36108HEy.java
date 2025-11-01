package p000X;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.HEy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36108HEy implements Runnable {
    public static final String __redex_internal_original_name = "MediaDelayController$maybeShowDelayToast$1";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ Ff4 A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ boolean A04;

    public RunnableC36108HEy(Activity activity, View view, Ff4 ff4, Integer num, boolean z) {
        this.A02 = ff4;
        this.A03 = num;
        this.A04 = z;
        this.A00 = activity;
        this.A01 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        View viewFindViewById;
        int i;
        Ff4 ff4 = this.A02;
        Integer num = this.A03;
        boolean z = this.A04;
        C24750yX.A0G(num, 0);
        CallModel callModelA00 = AbstractC186988qx.A00(ff4.A01.A00);
        int iIntValue = num.intValue();
        boolean zA0H = true;
        if (iIntValue != 1) {
            if (callModelA00 != null) {
                zA0H = C8R2.A0F(callModelA00);
            }
        } else if (callModelA00 != null) {
            zA0H = C8R2.A0H(callModelA00);
        }
        if (C18O.A1Y(Boolean.valueOf(zA0H), z) || (activity = this.A00) == null || (viewFindViewById = activity.findViewById(R.id._name_removed__res_0x7f0b0386)) == null) {
            return;
        }
        C93834aM c93834aM = (C93834aM) C273418w.A0D(ff4.A03);
        View view = this.A01;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(ff4.A02);
        Resources resources = view.getResources();
        if (iIntValue != 1) {
            i = 2132034893;
            if (!z) {
                i = 2132028985;
            }
        } else {
            i = 2132034710;
            if (!z) {
                i = 2132034709;
            }
        }
        c93834aM.A00(null, view, viewFindViewById, migColorSchemeA0o, null, AbstractC93744aC.A0k(resources, i), null, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 1, false);
    }
}
