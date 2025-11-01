package p000X;

import android.content.Intent;
import android.util.Log;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.google.android.gms.auth.UserRecoverableAuthException;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.CvC */
/* loaded from: classes6.dex */
public final class C27443CvC {
    public CRA A00;

    /* JADX WARN: Multi-variable type inference failed */
    public static final CPO A00(boolean z, boolean z2) {
        C1f c1f;
        if (z2 && z) {
            C1e c1e = new C1e();
            c1e.A01 = 2132023062;
            c1e.A00 = 2132023061;
            c1f = c1e;
        } else {
            C1f c1f2 = new C1f();
            c1f2.A01 = 2132023075;
            c1f2.A00 = 2132023074;
            c1f = c1f2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CPO A01(Exception exc, boolean z, boolean z2) {
        int i;
        int i2;
        DMU dmu;
        String str;
        String message;
        C1f c1f;
        Intent intent;
        String str2;
        C24750yX.A0G(exc, 0);
        if (exc instanceof UserRecoverableAuthException) {
            UserRecoverableAuthException userRecoverableAuthException = (UserRecoverableAuthException) exc;
            Intent intent2 = userRecoverableAuthException.zza;
            if (intent2 == null) {
                int iOrdinal = userRecoverableAuthException.zzb.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        str2 = iOrdinal == 2 ? "this instantiation of UserRecoverableAuthException doesn't support an Intent." : "This shouldn't happen. Gms API throwing this exception should support the recovery Intent.";
                    }
                    Log.e("Auth", str2);
                } else {
                    Log.w("Auth", "Make sure that an intent was provided to class instantiation.");
                }
                intent = null;
            } else {
                intent = new Intent(intent2);
            }
            C1c c1c = new C1c();
            c1c.A00 = intent;
            c1f = c1c;
        } else {
            if ((exc instanceof COz) || (exc instanceof WrongRecoveryCodeException)) {
                i = 2132023103;
                i2 = 2132023102;
            } else {
                if (!(exc instanceof IOException)) {
                    return A00(z, z2);
                }
                String message2 = exc.getMessage();
                if (message2 == null || !AbstractC18130li.A0V(message2, "storageQuotaExceeded", false)) {
                    String message3 = exc.getMessage();
                    if (message3 == null || !AbstractC18130li.A0V(message3, "rateLimitExceeded", false)) {
                        String message4 = exc.getMessage();
                        if (message4 != null && AbstractC18130li.A0V(message4, "dailyLimitExceeded", false)) {
                            dmu = this.A00.A00;
                            str = "SETUP_WITH_GDRIVE_DAILY_LIMIT_EXCEEDED_ERROR";
                        }
                        message = exc.getMessage();
                        if (message == null && AbstractC18130li.A0V(message, "Bad request: 403", false)) {
                            this.A00.A00.A09("SETUP_WITH_GDRIVE_NO_PERMISSION_ERROR");
                            CIq cIq = CIq.A03;
                            C25665C1b c25665C1b = new C25665C1b();
                            c25665C1b.A00 = cIq;
                            c1f = c25665C1b;
                        } else {
                            i = 2132023075;
                            i2 = 2132023074;
                        }
                    } else {
                        dmu = this.A00.A00;
                        str = "SETUP_WITH_GDRIVE_RATE_LIMIT_EXCEEDED_ERROR";
                    }
                    dmu.A09(str);
                    message = exc.getMessage();
                    if (message == null) {
                    }
                    i = 2132023075;
                    i2 = 2132023074;
                } else {
                    this.A00.A00.A09("SETUP_WITH_GDRIVE_STORAGE_EXCEEDED_ERROR");
                    if (z2) {
                        C1e c1e = new C1e();
                        c1e.A01 = 2132023064;
                        c1e.A00 = 2132023063;
                        c1f = c1e;
                    } else {
                        C1d c1d = new C1d();
                        c1d.A01 = 2132023066;
                        c1d.A00 = 2132023065;
                        c1f = c1d;
                    }
                }
            }
            C1f c1f2 = new C1f();
            c1f2.A01 = i;
            c1f2.A00 = i2;
            c1f = c1f2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1f;
    }
}
