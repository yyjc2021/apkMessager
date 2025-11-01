package p000X;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.ProgressBar;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;

/* loaded from: classes9.dex */
public final class OCZ implements Runnable {
    public static final String __redex_internal_original_name = "zao";
    public final C46813MRd A00;
    public final /* synthetic */ M8U A01;

    public OCZ(C46813MRd c46813MRd, M8U m8u) {
        this.A01 = m8u;
        this.A00 = c46813MRd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M8U m8u = this.A01;
        if (m8u.A03) {
            C46813MRd c46813MRd = this.A00;
            ConnectionResult connectionResult = c46813MRd.A01;
            if (connectionResult.A01()) {
                OYH oyh = ((AbstractC48406N3h) m8u).A00;
                Activity activityAw4 = oyh.Aw4();
                C1ZW.A02(activityAw4);
                PendingIntent pendingIntent = connectionResult.A02;
                C1ZW.A02(pendingIntent);
                int i = c46813MRd.A00;
                Intent intentA0E = C18N.A0E(activityAw4, GoogleApiActivity.class);
                intentA0E.putExtra(C18M.A00(228), pendingIntent);
                intentA0E.putExtra("failing_client_id", i);
                intentA0E.putExtra("notify_manager", false);
                oyh.startActivityForResult(intentA0E, 1);
                return;
            }
            Activity activityAw42 = ((AbstractC48406N3h) m8u).A00.Aw4();
            C1ZW.A02(activityAw42);
            int i2 = connectionResult.A01;
            GoogleApiAvailability googleApiAvailability = m8u.A00;
            if (googleApiAvailability.A06(activityAw42, null, i2) != null) {
                Activity activityAw43 = ((AbstractC48406N3h) m8u).A00.Aw4();
                C1ZW.A02(activityAw43);
                AlertDialog alertDialogA00 = GoogleApiAvailability.A00(activityAw43, m8u, new MAs(googleApiAvailability.A06(activityAw43, "d", i2), ((AbstractC48406N3h) m8u).A00), i2);
                if (alertDialogA00 != null) {
                    GoogleApiAvailability.A02(activityAw43, alertDialogA00, m8u, "GooglePlayServicesErrorDialog");
                    return;
                }
                return;
            }
            if (i2 != 18) {
                int i3 = c46813MRd.A00;
                m8u.A01.set(null);
                m8u.A08(connectionResult, i3);
                return;
            }
            Activity activityAw44 = ((AbstractC48406N3h) m8u).A00.Aw4();
            C1ZW.A02(activityAw44);
            ProgressBar progressBar = new ProgressBar(activityAw44, null, R.attr.progressBarStyleLarge);
            progressBar.setIndeterminate(true);
            progressBar.setVisibility(0);
            AlertDialog.Builder builder = new AlertDialog.Builder(activityAw44);
            builder.setView(progressBar);
            builder.setMessage(AbstractC70603Me.A01(activityAw44, 18));
            builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
            AlertDialog alertDialogCreate = builder.create();
            GoogleApiAvailability.A02(activityAw44, alertDialogCreate, m8u, "GooglePlayServicesUpdatingDialog");
            Activity activityAw45 = ((AbstractC48406N3h) m8u).A00.Aw4();
            C1ZW.A02(activityAw45);
            googleApiAvailability.A07(activityAw45.getApplicationContext(), new C46488M8c(alertDialogCreate, this));
        }
    }
}
