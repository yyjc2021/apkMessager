package p000X;

import android.content.Context;
import com.facebook.falco.fabric.FFSingletonJNILogger;
import com.facebook.falco.sampling.FFSamplingBridgeJava;
import com.facebook.flexiblesampling.SamplingResult;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.IOException;

/* renamed from: X.Tcb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58783Tcb implements C1MK {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final Context A05;
    public final C1F2 A06;
    public final C58410TDq A07;
    public final C4Vv A08;
    public final C58395TCw A09;
    public final C4VJ A0A;
    public final C51281OpF A0B;
    public final InterfaceC12750aj A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public volatile boolean A0J;

    public C58783Tcb(Context context, C1F2 c1f2, C58410TDq c58410TDq, C4Vv c4Vv, C58395TCw c58395TCw, C4VJ c4vj, C51281OpF c51281OpF, InterfaceC12750aj interfaceC12750aj, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A07 = c58410TDq;
        this.A05 = context;
        this.A0B = c51281OpF;
        this.A0C = interfaceC12750aj;
        this.A09 = c58395TCw;
        this.A0A = c4vj;
        this.A0I = z;
        this.A00 = i;
        this.A06 = c1f2;
        this.A08 = c4Vv;
        this.A0F = z2;
        this.A01 = i2;
        this.A0G = z3;
        this.A04 = i3;
        this.A03 = i4;
        this.A02 = i5;
        this.A0D = z4;
        this.A0E = z5;
        this.A0H = z6;
    }

    private final void A00() {
        C58410TDq c58410TDq = this.A07;
        String str = c58410TDq.A0A;
        String strAWO = c58410TDq.A09.AWO();
        long j = c58410TDq.A07;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(BuildConfig.VERSION_NAME);
        sbA0k.append(" (");
        int i = c58410TDq.A06;
        sbA0k.append(i);
        String strA0g = AnonymousClass001.A0g(sbA0k, ')');
        String str2 = c58410TDq.A03;
        long j2 = c58410TDq.A08.BMR().A00;
        String[] strArr = (String[]) c58410TDq.A04.toArray(new String[0]);
        Long l = c58410TDq.A01;
        long jLongValue = l != null ? l.longValue() : 0L;
        Long l2 = c58410TDq.A02;
        c58410TDq.A00 = FFSingletonJNILogger.createIdentitiesWithFacebookUser(str, strAWO, "", j, strA0g, i, "", str2, 0, j2, strArr, jLongValue, l2 != null ? l2.longValue() : 0L);
        FFSingletonJNILogger.setShouldRequestDebugConfig(true);
    }

    @Override // p000X.C1MK
    public void APE(C1UH[] c1uhArr, int i) {
        C24750yX.A0G(c1uhArr, 0);
        if (i != 0) {
            long[] jArr = new long[i];
            String[] strArr = new String[i];
            for (int i2 = 0; i2 < i; i2++) {
                strArr[i2] = null;
            }
            long[] jArr2 = new long[i];
            long[] jArr3 = new long[i];
            String[] strArr2 = new String[i];
            for (int i3 = 0; i3 < i; i3++) {
                strArr2[i3] = null;
            }
            String[] strArr3 = new String[i];
            for (int i4 = 0; i4 < i; i4++) {
                strArr3[i4] = null;
            }
            int[] iArr = new int[i];
            for (int i5 = 0; i5 < i; i5++) {
                C1UH c1uh = c1uhArr[i5];
                jArr[i5] = c1uh.A05;
                strArr[i5] = c1uh.A09;
                jArr2[i5] = c1uh.A06;
                jArr3[i5] = c1uh.A00;
                strArr2[i5] = c1uh.A04;
                strArr3[i5] = c1uh.A0A;
                iArr[i5] = c1uh.A08.A00;
            }
            FFSingletonJNILogger.logBatched(this.A07.A00, i, strArr, jArr, jArr2, jArr3, strArr2, strArr3, iArr);
        }
    }

    @Override // p000X.C1MK
    public void BTg() {
        if (this.A0J) {
            return;
        }
        try {
            C20050pB.A06(this.A05, null, 0);
            C58395TCw c58395TCw = this.A09;
            FFSingletonJNILogger.setAppId(c58395TCw.A00);
            FFSingletonJNILogger.setAppVersion(BuildConfig.VERSION_NAME);
            FFSingletonJNILogger.setClientToken(AnonymousClass000.A00(8));
            FFSingletonJNILogger.setUserAgent(c58395TCw.A02);
            C4VJ c4vj = this.A0A;
            C4VJ.A00(c4vj);
            FFSingletonJNILogger.setEagerSamplingFetch(this.A0F);
            FFSingletonJNILogger.setScheduleMode(this.A01);
            if (this.A0I) {
                FFSingletonJNILogger.enablePlatformSampling();
            }
            C1F2 c1f2 = this.A06;
            if (c1f2 != null) {
                FFSingletonJNILogger.enableEventListeners();
            }
            C4Vv c4Vv = this.A08;
            if (c4Vv != null) {
                FFSingletonJNILogger.enablePlatformUpload();
            }
            if (c4vj.A04) {
                FFSingletonJNILogger.enableLifoUpload();
            }
            if (this.A0G) {
                FFSingletonJNILogger.setLegacyQPL();
            }
            FFSingletonJNILogger.setBatchSize(this.A00);
            if (this.A0D) {
                FFSingletonJNILogger.setCleanupIdentities();
            }
            if (this.A0E) {
                FFSingletonJNILogger.disableBackoff();
            }
            if (this.A0H) {
                FFSingletonJNILogger.setOneFabricV2Upload();
            }
            FFSamplingBridgeJava.init(this.A0B, this.A0C, c58395TCw.A03, c1f2, c4Vv, null, new C58912Tes());
            A00();
            this.A0J = true;
        } catch (IOException unused) {
            throw AnonymousClass001.A0T("SoLoader.init() failed");
        }
    }

    @Override // p000X.C1MK
    public boolean BZg() {
        return true;
    }

    @Override // p000X.InterfaceC877246m
    public void Bmn(C1PK c1pk) {
        FFSingletonJNILogger.triggerUploadNowForInternalUse();
    }

    @Override // p000X.InterfaceC877246m
    public void CjB(C1UH c1uh) {
        C24750yX.A0G(c1uh, 0);
        FFSingletonJNILogger.logWithPlatformSampling(this.A07.A00, c1uh.A09, c1uh.A05, false, c1uh.A03, false, c1uh.A06, c1uh.A00, c1uh.A04, c1uh.A0A);
    }

    @Override // p000X.InterfaceC877246m
    public void CjC(C1UH c1uh) {
        C24750yX.A0G(c1uh, 0);
        FFSingletonJNILogger.logWithPlatformSampling(this.A07.A00, c1uh.A09, c1uh.A05, false, c1uh.A03, false, c1uh.A06, c1uh.A00, c1uh.A04, c1uh.A0A);
    }

    @Override // p000X.C1MK
    public boolean Cv3(int i) {
        FFSingletonJNILogger.triggerUploadNowForInternalUse();
        return true;
    }

    @Override // p000X.C1MK
    public SamplingResult D86(String str) {
        return SamplingResult.A00();
    }

    @Override // p000X.InterfaceC877246m
    public void DCT(C1UG c1ug) {
        C24750yX.A0G(c1ug, 0);
        C1PK c1pk = c1ug.A01;
        if (c1pk != null) {
            c1pk.A00(this.A07);
        }
        int i = this.A03;
        C58410TDq c58410TDq = this.A07;
        if (!c58410TDq.A05 && c1ug.A00()) {
            i = this.A02;
        }
        FFSingletonJNILogger.setThreadPriority(this.A04, i);
        c58410TDq.A05 = c1ug.A00();
        c58410TDq.A03 = c1ug.A02;
        A00();
    }

    @Override // p000X.InterfaceC877246m
    public void DFy() {
        FFSingletonJNILogger.triggerUploadNowForInternalUse();
    }
}
