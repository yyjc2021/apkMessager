package p000X;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.util.Log;
import com.facebook.orca.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* renamed from: X.3kI */
/* loaded from: classes3.dex */
public final class C78243kI {
    public BiometricManager A00;
    public C4YX A01;
    public C4SY A02;

    /* JADX WARN: Removed duplicated region for block: B:43:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A00() {
        int i;
        KeyguardManager keyguardManager = (KeyguardManager) ((C78253kJ) this.A01).A00.getSystemService(KeyguardManager.class);
        boolean zIsDeviceSecure = keyguardManager != null ? keyguardManager.isDeviceSecure() : false;
        C4SY c4sy = this.A02;
        if (c4sy == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            i = 1;
        } else {
            FingerprintManager fingerprintManagerA00 = C4TB.A00(c4sy.A00);
            if (fingerprintManagerA00 == null || !fingerprintManagerA00.isHardwareDetected()) {
                i = 12;
            } else {
                FingerprintManager fingerprintManagerA002 = C4TB.A00(c4sy.A00);
                if (fingerprintManagerA002 != null) {
                    i = 0;
                    if (!fingerprintManagerA002.hasEnrolledFingerprints()) {
                        i = 11;
                    }
                }
            }
        }
        return !zIsDeviceSecure ? i : i == 0 ? 0 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A01() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        BiometricPrompt.CryptoObject cryptoObjectA00;
        Method methodA02 = AbstractC78263kK.A02();
        if (methodA02 != null && (cryptoObjectA00 = N47.A00(N47.A01())) != null) {
            try {
                Object objInvoke = methodA02.invoke(this.A00, cryptoObjectA00);
                if (objInvoke instanceof Integer) {
                    return AnonymousClass001.A01(objInvoke);
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
            }
        }
        int iA02 = A02();
        Context context = ((C78253kJ) this.A01).A00;
        String str = Build.MODEL;
        if (Build.VERSION.SDK_INT < 30 && str != null) {
            for (String str2 : context.getResources().getStringArray(R.array._name_removed__res_0x7f030000)) {
                if (str.equals(str2)) {
                    break;
                }
            }
            if (iA02 == 0) {
            }
        } else if (iA02 == 0) {
            return A00();
        }
        return iA02;
    }

    private int A02() {
        BiometricManager biometricManager = this.A00;
        if (biometricManager != null) {
            return AbstractC78263kK.A00(biometricManager);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }

    public static C78243kI A03(Context context) {
        C78253kJ c78253kJ = new C78253kJ();
        c78253kJ.A00 = context.getApplicationContext();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C78243kI c78243kI = new C78243kI();
        c78243kI.A01 = c78253kJ;
        int i = Build.VERSION.SDK_INT;
        C4SY c4sy = null;
        c78243kI.A00 = i >= 29 ? c78253kJ.A00() : null;
        if (i <= 29) {
            Context context2 = c78253kJ.A00;
            c4sy = new C4SY();
            c4sy.A00 = context2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c78243kI.A02 = c4sy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c78243kI;
    }

    public int A04(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.A00;
            if (biometricManager != null) {
                return C4T8.A00(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!N46.A01(i)) {
            return -2;
        }
        C4YX c4yx = this.A01;
        if (((C78253kJ) c4yx).A00.getSystemService(KeyguardManager.class) == null) {
            return 12;
        }
        if ((32768 & i) != 0) {
            KeyguardManager keyguardManager = (KeyguardManager) ((C78253kJ) c4yx).A00.getSystemService(KeyguardManager.class);
            return (keyguardManager == null || !keyguardManager.isDeviceSecure()) ? 11 : 0;
        }
        if (i2 == 29) {
            return (i & 255) == 255 ? A02() : A01();
        }
        Context context = ((C78253kJ) c4yx).A00;
        if (context == null || context.getPackageManager() == null || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return 12;
        }
        return A00();
    }
}
