package p000X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;

/* loaded from: classes9.dex */
public final class O8V implements Runnable {
    public static final String __redex_internal_original_name = "AppUpdateSettings$8";
    public final /* synthetic */ NOl A00;

    public O8V(NOl nOl) {
        this.A00 = nOl;
    }

    @Override // java.lang.Runnable
    public void run() {
        NOl nOl = this.A00;
        C48183MvU c48183MvU = nOl.A09;
        if (c48183MvU != null) {
            ContentResolver contentResolver = nOl.A00.getContentResolver();
            Uri uriA05 = AbstractC44813L6s.A05(c48183MvU.A00);
            ContentValues contentValues = new ContentValues();
            contentValues.put("auto_updates", Integer.valueOf(c48183MvU.A03 ? 1 : 0));
            contentValues.put("notif_update_available", Integer.valueOf(c48183MvU.A06 ? 1 : 0));
            contentValues.put("notif_update_installed", Integer.valueOf(c48183MvU.A07 ? 1 : 0));
            String str = c48183MvU.A01;
            if (str == null) {
                contentValues.putNull("rollout_token");
            } else {
                contentValues.put("rollout_token", str);
            }
            contentValues.put("terms_of_service_accepted", Integer.valueOf(c48183MvU.A05 ? 1 : 0));
            contentValues.put("updates_over_cellular_enabled", Integer.valueOf(c48183MvU.A02 ? 1 : 0));
            if (contentResolver.update(uriA05, contentValues, null, null) < 0) {
                throw AnonymousClass001.A0P("Failed to update settings");
            }
        }
    }
}
