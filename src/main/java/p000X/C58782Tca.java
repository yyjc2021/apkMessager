package p000X;

import android.content.Context;
import android.os.Looper;
import com.facebook.falco.fabric.FFSingletonJNILogger;
import com.facebook.falco.sampling.FFSamplingBridgeJava;
import com.facebook.flexiblesampling.SamplingResult;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.IOException;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tca, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58782Tca implements C1MK {
    public S30 A00;
    public C1UG A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final Context A06;
    public final Looper A07;
    public final C1F2 A08;
    public final C3G9 A09;
    public final C3JM A0A;
    public final C58410TDq A0B;
    public final C4Vv A0C;
    public final C58395TCw A0D;
    public final C4VJ A0E;
    public final InterfaceC93304Yq A0F;
    public final InterfaceC09680Lz A0G;
    public final C51281OpF A0H;
    public final Object A0I = AnonymousClass001.A0S();
    public final Set A0J;
    public final InterfaceC12750aj A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public volatile boolean A0S;

    public C58782Tca(Context context, Looper looper, C1F2 c1f2, C3G9 c3g9, C3JM c3jm, C58410TDq c58410TDq, C4Vv c4Vv, C58395TCw c58395TCw, C4VJ c4vj, InterfaceC93304Yq interfaceC93304Yq, InterfaceC09680Lz interfaceC09680Lz, C51281OpF c51281OpF, Set set, InterfaceC12750aj interfaceC12750aj, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.A0B = c58410TDq;
        this.A06 = context;
        this.A0H = c51281OpF;
        this.A0K = interfaceC12750aj;
        this.A0D = c58395TCw;
        this.A09 = c3g9;
        this.A0E = c4vj;
        this.A0F = interfaceC93304Yq;
        this.A0R = z;
        this.A07 = looper;
        this.A0A = c3jm;
        this.A08 = c1f2;
        this.A0C = c4Vv;
        this.A0N = z2;
        this.A02 = i;
        this.A0J = set;
        this.A0P = z4;
        this.A05 = i2;
        this.A04 = i3;
        this.A03 = i4;
        this.A0L = z5;
        this.A0M = z6;
        this.A0Q = z7;
        this.A0G = interfaceC09680Lz;
        this.A0O = z8;
        if (z3) {
            BTg();
        }
    }

    @Override // p000X.C1MK
    public void APE(C1UH[] c1uhArr, int i) {
    }

    @Override // p000X.C1MK
    public void BTg() {
        if (this.A0S) {
            return;
        }
        synchronized (this.A0I) {
            Looper looper = this.A07;
            C3G9 c3g9 = this.A09;
            InterfaceC93304Yq interfaceC93304Yq = this.A0F;
            boolean z = this.A0R;
            C58410TDq c58410TDq = this.A0B;
            C3JM c3jm = this.A0A;
            Set set = this.A0J;
            C57199Sic c57199Sic = new C57199Sic();
            c57199Sic.A01 = 400;
            c57199Sic.A03 = new long[400];
            String[] strArr = new String[400];
            int i = 0;
            int i2 = 0;
            do {
                strArr[i2] = null;
                i2++;
            } while (i2 < 400);
            c57199Sic.A07 = strArr;
            c57199Sic.A05 = new long[400];
            c57199Sic.A04 = new long[400];
            String[] strArr2 = new String[400];
            int i3 = 0;
            do {
                strArr2[i3] = null;
                i3++;
            } while (i3 < 400);
            c57199Sic.A06 = strArr2;
            String[] strArr3 = new String[400];
            do {
                strArr3[i] = null;
                i++;
            } while (i < 400);
            c57199Sic.A08 = strArr3;
            c57199Sic.A02 = new int[400];
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object objA0S = AnonymousClass001.A0S();
            int iA0A = AbstractC165627oS.A0A(c3g9, interfaceC93304Yq, 2);
            C24750yX.A0G(c3jm, 7);
            S30 s30 = new S30(looper);
            s30.A08 = c3g9;
            s30.A0C = interfaceC93304Yq;
            s30.A0H = z;
            s30.A0G = true;
            s30.A0B = c58410TDq;
            s30.A09 = c3jm;
            s30.A0E = set;
            s30.A0A = c57199Sic;
            s30.A0D = objA0S;
            s30.A07 = Long.MAX_VALUE;
            s30.A06 = 1;
            s30.A02 = 2;
            s30.A00 = iA0A;
            s30.A03 = 4;
            s30.A04 = 5;
            s30.A05 = 6;
            s30.A01 = 7;
            s30.A0F = new C06E();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = s30;
            int i4 = this.A02;
            C58323T9s c58323T9s = i4 == 2 ? new C58323T9s(this) : null;
            try {
                C20050pB.A06(this.A06, null, 0);
                C58395TCw c58395TCw = this.A0D;
                FFSingletonJNILogger.setAppId(c58395TCw.A00);
                FFSingletonJNILogger.setAppVersion(BuildConfig.VERSION_NAME);
                FFSingletonJNILogger.setClientToken(AnonymousClass000.A00(8));
                FFSingletonJNILogger.setUserAgent(c58395TCw.A02);
                C4VJ c4vj = this.A0E;
                C4VJ.A00(c4vj);
                FFSingletonJNILogger.setEagerSamplingFetch(this.A0N);
                FFSingletonJNILogger.setScheduleMode(i4);
                FFSingletonJNILogger.setEnableInternalDebugLogging(false);
                if (z) {
                    FFSingletonJNILogger.enablePlatformSampling();
                }
                C1F2 c1f2 = this.A08;
                if (c1f2 != null) {
                    FFSingletonJNILogger.enableEventListeners();
                }
                C4Vv c4Vv = this.A0C;
                if (c4Vv != null && this.A0O) {
                    FFSingletonJNILogger.enablePlatformUpload();
                }
                if (c4vj.A04) {
                    FFSingletonJNILogger.enableLifoUpload();
                }
                FFSingletonJNILogger.setEnableEventBuffering(false);
                if (this.A0P) {
                    FFSingletonJNILogger.setLegacyQPL();
                }
                if (this.A0L) {
                    FFSingletonJNILogger.setCleanupIdentities();
                }
                if (this.A0M) {
                    FFSingletonJNILogger.disableBackoff();
                }
                if (this.A0Q) {
                    FFSingletonJNILogger.setOneFabricV2Upload();
                }
                FFSamplingBridgeJava.init(this.A0H, this.A0K, c58395TCw.A03, c1f2, c4Vv, c58323T9s, new C58913Tet(this));
                if (c3jm.A00()) {
                    FFSingletonJNILogger.setAppStarting(true);
                    S30 s302 = this.A00;
                    if (s302 == null) {
                        C24750yX.A0O("eventQueue");
                        throw C0RU.createAndThrow();
                    }
                    s302.sendEmptyMessage(s302.A01);
                }
                this.A0S = true;
            } catch (IOException unused) {
                throw AnonymousClass001.A0T("SoLoader.init() failed");
            }
        }
    }

    @Override // p000X.C1MK
    public boolean BZg() {
        return false;
    }

    @Override // p000X.InterfaceC877246m
    public void Bmn(C1PK c1pk) {
        BTg();
        S30 s30 = this.A00;
        if (s30 == null) {
            C24750yX.A0O("eventQueue");
            throw C0RU.createAndThrow();
        }
        s30.A01(0L);
    }

    @Override // p000X.InterfaceC877246m
    public void CjB(C1UH c1uh) {
        C24750yX.A0G(c1uh, 0);
        BTg();
        S30 s30 = this.A00;
        if (s30 == null) {
            C24750yX.A0O("eventQueue");
            throw C0RU.createAndThrow();
        }
        s30.sendMessage(s30.obtainMessage(s30.A00, c1uh));
    }

    @Override // p000X.InterfaceC877246m
    public void CjC(C1UH c1uh) {
        C24750yX.A0G(c1uh, 0);
        BTg();
        S30 s30 = this.A00;
        if (s30 == null) {
            C24750yX.A0O("eventQueue");
            throw C0RU.createAndThrow();
        }
        s30.sendMessage(s30.obtainMessage(s30.A00, c1uh));
    }

    @Override // p000X.C1MK
    public boolean Cv3(int i) {
        BTg();
        FFSingletonJNILogger.triggerUploadNowForInternalUse();
        return true;
    }

    @Override // p000X.C1MK
    public SamplingResult D86(String str) {
        int i;
        InterfaceC09680Lz interfaceC09680Lz;
        C24750yX.A0G(str, 0);
        BTg();
        if (this.A0R && (interfaceC09680Lz = this.A0G) != null) {
            return interfaceC09680Lz.D86(str);
        }
        boolean z = false;
        FFSingletonJNILogger.CollectionControlDecision collectionControlDecisionCollectionControlCheck = FFSingletonJNILogger.collectionControlCheck(this.A0B.A00, str, 1L, System.currentTimeMillis(), false, false, "", "");
        FFSingletonJNILogger.CollectionControlDecisionStatus collectionControlDecisionStatus = collectionControlDecisionCollectionControlCheck.status;
        FFSingletonJNILogger.CollectionControlDecisionStatus collectionControlDecisionStatus2 = FFSingletonJNILogger.CollectionControlDecisionStatus.SUCCESS;
        if (collectionControlDecisionStatus == collectionControlDecisionStatus2) {
            i = (int) collectionControlDecisionCollectionControlCheck.sampleRate;
            C1UG c1ug = this.A01;
            if (c1ug == null) {
                C24750yX.A0O("batchSession");
                throw C0RU.createAndThrow();
            }
            if (c1ug.A01 != null) {
                z = true;
                z = true;
            }
        } else {
            z = collectionControlDecisionStatus == FFSingletonJNILogger.CollectionControlDecisionStatus.EVENT_CONFIG_NOT_SET;
            i = 1;
        }
        return new SamplingResult(i, collectionControlDecisionCollectionControlCheck.collectionControlChecksum, z, false, z, collectionControlDecisionStatus != collectionControlDecisionStatus2);
    }

    @Override // p000X.InterfaceC877246m
    public void DCT(C1UG c1ug) {
        C24750yX.A0G(c1ug, 0);
        BTg();
        this.A01 = c1ug;
        C1PK c1pk = c1ug.A01;
        if (c1pk != null) {
            c1pk.A00(this.A0B);
        }
        int i = this.A04;
        C58410TDq c58410TDq = this.A0B;
        if (!c58410TDq.A05 && c1ug.A00()) {
            i = this.A03;
        }
        FFSingletonJNILogger.setThreadPriority(this.A05, i);
        c58410TDq.A05 = c1ug.A00();
        String str = "batchSession";
        String str2 = c58410TDq.A0A;
        String strAWO = c58410TDq.A09.AWO();
        long j = c58410TDq.A07;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(BuildConfig.VERSION_NAME);
        sbA0k.append(" (");
        int i2 = c58410TDq.A06;
        sbA0k.append(i2);
        String strA0g = AnonymousClass001.A0g(sbA0k, ')');
        C1UG c1ug2 = this.A01;
        if (c1ug2 != null) {
            String str3 = c1ug2.A02;
            long j2 = c58410TDq.A08.BMR().A00;
            String[] strArr = (String[]) c58410TDq.A04.toArray(new String[0]);
            Long l = c58410TDq.A01;
            long jLongValue = l != null ? l.longValue() : 0L;
            Long l2 = c58410TDq.A02;
            c58410TDq.A00 = FFSingletonJNILogger.createIdentitiesWithFacebookUser(str2, strAWO, "", j, strA0g, i2, "", str3, 0, j2, strArr, jLongValue, l2 != null ? l2.longValue() : 0L);
            FFSingletonJNILogger.setShouldRequestDebugConfig(true);
            S30 s30 = this.A00;
            if (s30 != null) {
                s30.sendMessage(s30.obtainMessage(s30.A02, c58410TDq));
                return;
            }
            str = "eventQueue";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC877246m
    public void DFy() {
        BTg();
        S30 s30 = this.A00;
        if (s30 == null) {
            C24750yX.A0O("eventQueue");
            throw C0RU.createAndThrow();
        }
        s30.A01(0L);
    }
}
