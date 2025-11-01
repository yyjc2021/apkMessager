package p000X;

import android.os.Build;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39931IxE {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC39931IxE[] A02;
    public static final EnumC39931IxE A04;
    public static final EnumC39931IxE A05;
    public static final EnumC39931IxE A06;
    public static final EnumC39931IxE A07;
    public static final EnumC39931IxE A0A;
    public static final EnumC39931IxE A0B;
    public static final EnumC39931IxE A0C;
    public final int errorCode;
    public final String message;
    public static final EnumC39931IxE A0K = new EnumC39931IxE("UNKNOWN_ERROR", 0, -1, "Unknown error");
    public static final EnumC39931IxE A0D = new EnumC39931IxE("LINKING_APP_PACKAGE_NAME_MISSING", 1, 1, "Linking app package name missing");
    public static final EnumC39931IxE A0G = new EnumC39931IxE("MANIFEST_PFD_INVALID", 2, 2, "Manifest ParcelFileDescriptor received from the companion app is invalid");
    public static final EnumC39931IxE A09 = new EnumC39931IxE("FAILED_TO_BIND_TO_MWA_ACDC_SERVICE", 3, 3, "Failed to bind from the 3P app to the companion app's ACDC Service");
    public static final EnumC39931IxE A0J = new EnumC39931IxE("SECURITY_EXCEPTION_UPON_BINDING_TO_MWA_ACDC_SERVICE", 4, 4, "Failed to bind from the 3P app to the companion app's ACDC Service due to a SecurityException");
    public static final EnumC39931IxE A08 = new EnumC39931IxE("FAILED_TO_BIND_TO_2P_APP_ACDC_SERVICE", 5, 5, "Failed to bind from the companion app to the 2P App's ACDC Registration Service");
    public static final EnumC39931IxE A0I = new EnumC39931IxE("SECURITY_EXCEPTION_UPON_BINDING_TO_2P_APP_ACDC_SERVICE", 6, 6, "Failed to bind from the companion app to the 2P App's ACDC Registration Service due to a SecurityException");
    public static final EnumC39931IxE A0H = new EnumC39931IxE("MANIFEST_VERIFICATION_FAILED", 7, 7, "Failed to verify the Manifest");
    public static final EnumC39931IxE A0F = new EnumC39931IxE("MANIFEST_LOAD_FAILED", 8, 8, "Failed to load the Manifest");
    public static final EnumC39931IxE A0E = new EnumC39931IxE("MANIFEST_APPS_LOAD_FAILED", 9, 9, "Failed to load apps from the Manifest");
    public static final EnumC39931IxE A03 = new EnumC39931IxE("APP_ALREADY_REGISTERED", 10, 11, "App is already registered, so it will not be registered again");

    static {
        EnumC39931IxE enumC39931IxE = new EnumC39931IxE("INCOMPATIBLE_SDK_LEVEL", 11, 12, AbstractC10760Rg.A0i("Android SDK level ", " is below 29 and is not supported for ACDC", Build.VERSION.SDK_INT));
        A0C = enumC39931IxE;
        EnumC39931IxE enumC39931IxE2 = new EnumC39931IxE("DEAD_OBJECT_EXCEPTION_UPON_BINDING_TO_2P_APP_ACDC_SERVICE", 12, 13, "Failed to bind from the companion app to the 2P App's ACDC Registration Service due to a DeadObjectException");
        A06 = enumC39931IxE2;
        EnumC39931IxE enumC39931IxE3 = new EnumC39931IxE("GENERIC_EXCEPTION_UPON_BINDING_TO_2P_APP_ACDC_SERVICE", 13, 14, "Failed to bind from the companion app to the 2P App's ACDC Registration Service due to a generic Exception");
        A0A = enumC39931IxE3;
        EnumC39931IxE enumC39931IxE4 = new EnumC39931IxE("DEAD_OBJECT_EXCEPTION_UPON_BINDING_TO_MWA_ACDC_SERVICE", 14, 15, "Failed to bind from the 3P App to the companion app's ACDC Service due to a DeadObjectException");
        A07 = enumC39931IxE4;
        EnumC39931IxE enumC39931IxE5 = new EnumC39931IxE("GENERIC_EXCEPTION_UPON_BINDING_TO_MWA_ACDC_SERVICE", 15, 16, "Failed to bind from the 3P App to the companion app's ACDC Service due to a generic Exception");
        A0B = enumC39931IxE5;
        EnumC39931IxE enumC39931IxE6 = new EnumC39931IxE("APP_PACKAGE_NAME_NOT_FOUND", 16, 17, "App package name not found in ACDCApp");
        A05 = enumC39931IxE6;
        EnumC39931IxE enumC39931IxE7 = new EnumC39931IxE("APP_HAS_NOT_GONE_THROUGH_CTA", 17, 18, "App has not gone through CTA in the companion app, so it will not be registered");
        A04 = enumC39931IxE7;
        EnumC39931IxE[] enumC39931IxEArr = {A0K, A0D, A0G, A09, A0J, A08, A0I, A0H, A0F, A0E, A03, enumC39931IxE, enumC39931IxE2, enumC39931IxE3, enumC39931IxE4, enumC39931IxE5, enumC39931IxE6, enumC39931IxE7, new EnumC39931IxE("MANIFEST_DEVICES_LOAD_FAILED", 18, 19, "Failed to load devices from the Manifest")};
        A02 = enumC39931IxEArr;
        A01 = AbstractC269016z.A00(enumC39931IxEArr);
        C0GK c0gk = new C0GK();
        for (EnumC39931IxE enumC39931IxE8 : values()) {
            c0gk.put(Integer.valueOf(enumC39931IxE8.errorCode), enumC39931IxE8);
        }
        A00 = c0gk.A06();
    }

    public EnumC39931IxE(String str, int i, int i2, String str2) {
        this.errorCode = i2;
        this.message = str2;
    }

    public static EnumC39931IxE valueOf(String str) {
        return (EnumC39931IxE) Enum.valueOf(EnumC39931IxE.class, str);
    }

    public static EnumC39931IxE[] values() {
        return (EnumC39931IxE[]) A02.clone();
    }
}
