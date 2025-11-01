package p000X;

import android.app.Application;
import android.os.Process;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.0cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractApplicationC14060cw extends Application {
    public static void A02(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "InitSharedLibraries", null, null, 185, true);
    }

    public static void A03(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "ReliabilityInitConfigureErrorReportingOnProcess", null, null, 323, true);
    }

    public static void A04(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "CreateApplicationImplForSecondaryMinimalProcess", null, null, 103, true);
    }

    public static void A05(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "LoadDexes", iArr, null, 199, true);
    }

    public static void A06(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "SetupFbGlog", iArr, null, 337, true);
    }

    public static void A07(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "InitUltralight", iArr, null, 192, true);
    }

    public static void A08(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "LoadLibDexLoad", iArr, null, 201, true);
    }

    public static void A09(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "LoadLibColdStart", iArr, null, 200, true);
    }

    public static void A0A(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "GeneratePerfStats", iArr, null, 142, true);
    }

    public static void A0B(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "LoadVoltronModules", iArr, null, 202, true);
    }

    public static void A0C(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "MaybeTraceColdStart", iArr, null, 208, true);
    }

    public static void A0D(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "RunOnApplicationInit", iArr, null, 327, true);
    }

    public static void A0E(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "CreateApplicationImpl", iArr, null, 102, true);
    }

    public static void A0F(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "IsolatedLongtailAppInit", iArr, null, 193, true);
    }

    public static void A0G(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "CreateApplicationImplForSecondarySingleDexProcess", iArr, null, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, true);
    }

    public static void A0H(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "DisableRuntimeVerification", iArr, null, 107, true);
    }

    public static void A0I(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, boolean z) {
        c16130gX.A01(interfaceC16080gS, "InitJit", iArr, null, 167, z);
    }

    public static void A0J(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, boolean z) {
        c16130gX.A01(interfaceC16080gS, "InitClassTracing", iArr, null, 157, z);
    }

    public static void A0K(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, boolean z) {
        c16130gX.A01(interfaceC16080gS, "InitDeadCodeDetection", iArr, null, 159, z);
    }

    public static void A0L(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, boolean z) {
        c16130gX.A01(interfaceC16080gS, "InitLacrimaEarlyNative", iArr, null, 168, z);
    }

    public static void A0M(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, boolean z) {
        c16130gX.A01(interfaceC16080gS, "InitClassFailureStapler", iArr, null, 156, z);
    }

    public static void A0N(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, boolean z) {
        c16130gX.A01(interfaceC16080gS, "InitDeadResourceDetection", iArr, null, 160, z);
    }

    public static void A0O(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, boolean z) {
        c16130gX.A01(interfaceC16080gS, "FreeApkZipToReduceMemoryUsage", iArr, null, 140, z);
    }

    public static void A01(C14470de c14470de) {
        c14470de.A00("AppInit_InitExoResources").close();
    }

    public static int A00() {
        return Process.getThreadPriority(Process.myTid());
    }
}
