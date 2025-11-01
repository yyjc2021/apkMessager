package p000X;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;

/* renamed from: X.OCr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50105OCr implements Runnable {
    public static final C48358Mzw A02 = new C48358Mzw("RevokeAccessOperation", new String[0]);
    public static final String __redex_internal_original_name = "zbb";
    public M8O A00;
    public String A01;

    @Override // java.lang.Runnable
    public final void run() {
        C48358Mzw c48358Mzw;
        String strValueOf;
        String str;
        Status status = Status.A06;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) AbstractC44812L6r.A17(AbstractC10760Rg.A0Z("https://accounts.google.com/o/oauth2/revoke?token=", this.A01));
            httpURLConnection.setRequestProperty("Content-Type", AbstractC76793hO.A00(5));
            if (httpURLConnection.getResponseCode() == 200) {
                status = Status.A08;
            } else {
                Log.e("RevokeAccessOperation", A02.A01.concat("Unable to revoke access!"));
            }
        } catch (IOException e) {
            c48358Mzw = A02;
            strValueOf = String.valueOf(e.toString());
            str = "IOException when revoking access: ";
            Log.e("RevokeAccessOperation", c48358Mzw.A01.concat(str.concat(strValueOf)));
            this.A00.A09(status);
        } catch (Exception e2) {
            c48358Mzw = A02;
            strValueOf = String.valueOf(e2.toString());
            str = "Exception when revoking access: ";
            Log.e("RevokeAccessOperation", c48358Mzw.A01.concat(str.concat(strValueOf)));
            this.A00.A09(status);
        }
        this.A00.A09(status);
    }
}
