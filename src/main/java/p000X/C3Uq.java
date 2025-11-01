package p000X;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zzk;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Uq, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Uq implements OVT {
    public int A00;
    public long A01;
    public long A02;
    public C33591cI A03;
    public C33631cM A04;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3Uq A00(C33591cI c33591cI, C33631cM c33631cM, int i) {
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        if (!c33631cM.A07()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = C2HR.A00().A00;
        if (rootTelemetryConfiguration == null) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            if (!rootTelemetryConfiguration.A03) {
                return null;
            }
            boolean z = rootTelemetryConfiguration.A04;
            C1d6 c1d6 = (C1d6) c33631cM.A09.get(c33591cI);
            if (c1d6 != null) {
                Object obj = c1d6.A04;
                if (!(obj instanceof C4LL)) {
                    return null;
                }
                C4LL c4ll = (C4LL) obj;
                if (c4ll.A0Q != null && !c4ll.BW3()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationA01 = A01(c1d6, c4ll, i);
                    if (connectionTelemetryConfigurationA01 == null) {
                        return null;
                    }
                    c1d6.A00++;
                    z = connectionTelemetryConfigurationA01.A03;
                }
            }
            if (!z) {
                jCurrentTimeMillis = 0;
                jElapsedRealtime = 0;
            }
        }
        C3Uq c3Uq = new C3Uq();
        c3Uq.A04 = c33631cM;
        c3Uq.A00 = i;
        c3Uq.A03 = c33591cI;
        c3Uq.A01 = jCurrentTimeMillis;
        c3Uq.A02 = jElapsedRealtime;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3Uq;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0033 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ConnectionTelemetryConfiguration A01(C1d6 c1d6, C4LL c4ll, int i) {
        zzk zzkVar = c4ll.A0Q;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar == null ? null : zzkVar.A02;
        if (connectionTelemetryConfiguration != null && connectionTelemetryConfiguration.A02) {
            int[] iArr = connectionTelemetryConfiguration.A04;
            if (iArr == null) {
                int[] iArr2 = connectionTelemetryConfiguration.A05;
                if (iArr2 == null) {
                    if (c1d6.A00 < connectionTelemetryConfiguration.A00) {
                        break;
                    }
                } else {
                    for (int i2 : iArr2) {
                        if (i2 == i) {
                            break;
                        }
                    }
                    if (c1d6.A00 < connectionTelemetryConfiguration.A00) {
                        return connectionTelemetryConfiguration;
                    }
                }
            } else {
                for (int i3 : iArr) {
                    if (i3 == i) {
                        if (c1d6.A00 < connectionTelemetryConfiguration.A00) {
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.OVT
    public final void BwU(AnonymousClass416 anonymousClass416) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long jCurrentTimeMillis;
        int iElapsedRealtime;
        C33631cM c33631cM = this.A04;
        if (c33631cM.A07()) {
            RootTelemetryConfiguration rootTelemetryConfiguration = C2HR.A00().A00;
            if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.A03) {
                C1d6 c1d6 = (C1d6) c33631cM.A09.get(this.A03);
                if (c1d6 != null) {
                    Object obj = c1d6.A04;
                    if (obj instanceof C4LL) {
                        C4LL c4ll = (C4LL) obj;
                        long j = this.A01;
                        long j2 = 0;
                        boolean zA1T = C18O.A1T((j > 0L ? 1 : (j == 0L ? 0 : -1)));
                        int i6 = c4ll.A0E;
                        if (rootTelemetryConfiguration != null) {
                            zA1T &= rootTelemetryConfiguration.A04;
                            i2 = rootTelemetryConfiguration.A01;
                            i3 = rootTelemetryConfiguration.A02;
                            i = rootTelemetryConfiguration.A00;
                            if (c4ll.A0Q != null && !c4ll.BW3()) {
                                ConnectionTelemetryConfiguration connectionTelemetryConfigurationA01 = A01(c1d6, c4ll, this.A00);
                                if (connectionTelemetryConfigurationA01 == null) {
                                    return;
                                }
                                boolean z = connectionTelemetryConfigurationA01.A03 && j > 0;
                                i3 = connectionTelemetryConfigurationA01.A00;
                                zA1T = z;
                            }
                        } else {
                            i = 0;
                            i2 = 5000;
                            i3 = 100;
                        }
                        if (anonymousClass416.A0F()) {
                            i4 = 0;
                            i5 = 0;
                        } else {
                            if (anonymousClass416.A05) {
                                i4 = 100;
                            } else {
                                Exception excA04 = anonymousClass416.A04();
                                if (excA04 instanceof C682739i) {
                                    Status status = ((C682739i) excA04).mStatus;
                                    i4 = status.A00;
                                    ConnectionResult connectionResult = status.A02;
                                    if (connectionResult != null) {
                                        i5 = connectionResult.A01;
                                    }
                                } else {
                                    i4 = 101;
                                }
                            }
                            i5 = -1;
                        }
                        if (zA1T) {
                            j2 = j;
                            long j3 = this.A02;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j3);
                        } else {
                            jCurrentTimeMillis = 0;
                            iElapsedRealtime = -1;
                        }
                        int i7 = this.A00;
                        MethodInvocation methodInvocation = new MethodInvocation();
                        methodInvocation.A00 = i7;
                        methodInvocation.A01 = i4;
                        methodInvocation.A02 = i5;
                        methodInvocation.A05 = j2;
                        methodInvocation.A06 = jCurrentTimeMillis;
                        methodInvocation.A07 = null;
                        methodInvocation.A08 = null;
                        methodInvocation.A03 = i6;
                        methodInvocation.A04 = iElapsedRealtime;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C68573Bc c68573Bc = new C68573Bc();
                        c68573Bc.A03 = methodInvocation;
                        c68573Bc.A00 = i;
                        c68573Bc.A02 = i2;
                        c68573Bc.A01 = i3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C18N.A1C(c33631cM.A06, c68573Bc, 18);
                    }
                }
            }
        }
    }
}
