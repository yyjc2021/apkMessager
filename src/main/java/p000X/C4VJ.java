package p000X;

import com.facebook.falco.fabric.FFSingletonJNILogger;

/* renamed from: X.4VJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4VJ {
    public final int A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public C4VJ(String str, int i, boolean z, boolean z2, boolean z3) {
        this.A01 = str;
        this.A02 = z;
        this.A03 = z2;
        this.A00 = i;
        this.A04 = z3;
    }

    public static void A00(C4VJ c4vj) {
        FFSingletonJNILogger.setSamplingEnabled(true);
        FFSingletonJNILogger.setCCEnabled(false);
        FFSingletonJNILogger.setFailOpenSampling(true);
        FFSingletonJNILogger.setBaseFilePath(c4vj.A01);
        FFSingletonJNILogger.setOneFabricHCEnabled(c4vj.A02);
        FFSingletonJNILogger.setUseHCPlatformFlush(c4vj.A03);
        FFSingletonJNILogger.setMaxPayloadSize(204800);
        FFSingletonJNILogger.setMaxNumberOfEvents(c4vj.A00);
        FFSingletonJNILogger.setStaggerUploadDelay(-1L);
    }
}
