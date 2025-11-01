package p000X;

import android.os.Handler;
import android.os.Message;
import com.facebook.falco.fabric.FFSingletonJNILogger;
import com.facebook.flexiblesampling.SamplingResult;
import com.facebook.jni.CppException;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes11.dex */
public final class S30 extends Handler {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public C3G9 A08;
    public C3JM A09;
    public C57199Sic A0A;
    public C58410TDq A0B;
    public InterfaceC93304Yq A0C;
    public Object A0D;
    public Set A0E;
    public C06E A0F;
    public boolean A0G;
    public boolean A0H;

    private final void A00() {
        this.A0C.DLE();
        if (this.A0H && this.A0G) {
            C57199Sic c57199Sic = this.A0A;
            int i = c57199Sic.A00;
            if (i != 0) {
                long j = this.A0B.A00;
                String[] strArr = c57199Sic.A07;
                long[] jArr = c57199Sic.A03;
                long[] jArr2 = c57199Sic.A05;
                long[] jArr3 = c57199Sic.A04;
                String[] strArr2 = c57199Sic.A06;
                String[] strArr3 = c57199Sic.A08;
                int[] iArr = c57199Sic.A02;
                FFSingletonJNILogger.logBatched(j, i, strArr, jArr, jArr2, jArr3, strArr2, strArr3, iArr);
                int i2 = c57199Sic.A00;
                for (int i3 = 0; i3 < i2; i3++) {
                    jArr[i3] = 0;
                    strArr[i3] = null;
                    jArr2[i3] = 0;
                    jArr3[i3] = 0;
                    strArr2[i3] = null;
                    strArr3[i3] = null;
                    iArr[i3] = 0;
                }
                c57199Sic.A00 = 0;
                return;
            }
            return;
        }
        if (this.A0F.isEmpty()) {
            return;
        }
        while (true) {
            C06E c06e = this.A0F;
            if (c06e.isEmpty()) {
                return;
            }
            C1UH c1uh = (C1UH) c06e.removeFirst();
            try {
                this.A0C.DLE();
                C06T c06t = c1uh.A07;
                HashMap mapA00 = C3D5.A00(c06t);
                long j2 = c1uh.A05;
                Object obj = mapA00.get("extra");
                C24750yX.A0K(obj, C18M.A00(5));
                c1uh.A04 = (String) obj;
                long j3 = this.A08.A00.A00(c1uh.A00).A01;
                c1uh.A00 = j3;
                long j4 = this.A0B.A00;
                SamplingResult samplingResult = c1uh.A08;
                long j5 = samplingResult.A00;
                c1uh.A03 = j5;
                if (this.A0H) {
                    FFSingletonJNILogger.logWithPlatformSampling(j4, c1uh.A09, j2, false, j5, false, c1uh.A06, j3, c1uh.A04, c1uh.A0A);
                } else if (samplingResult.A05) {
                    FFSingletonJNILogger.log(j4, c1uh.A09, j2, false, 1L, false, c1uh.A06, j3, c1uh.A04, c1uh.A0A);
                } else {
                    FFSingletonJNILogger.logWithCollectionControlDecision(j4, c1uh.A09, j2, false, c1uh.A06, j3, c1uh.A04, new FFSingletonJNILogger.CollectionControlDecision(j5, samplingResult.A04, j2, false, FFSingletonJNILogger.CollectionControlDecisionStatus.SUCCESS.mVal), c1uh.A0A);
                }
                c06t.A02();
            } catch (CppException e) {
                C18960nH.A0P("OneFabricEventHandler", "JNI exception when logging event %s", c1uh.A09, e);
            }
        }
    }

    public final void A01(long j) {
        synchronized (this.A0D) {
            if (j < this.A07) {
                this.A07 = j;
                sendEmptyMessageDelayed(this.A05, j);
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        int i = message.what;
        if (i != this.A00) {
            int i2 = this.A06;
            long j = 500;
            if (i == i2) {
                A00();
            } else if (i == this.A02) {
                if (this.A0B.A00 != 0) {
                    A00();
                }
                Object obj = message.obj;
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.analytics2.identity.IdentitiesDescriptor");
                C58410TDq c58410TDq = (C58410TDq) obj;
                this.A0B = c58410TDq;
                if (c58410TDq.A00 == 0) {
                    return;
                }
                A00();
            } else {
                if (i == this.A03) {
                    FFSingletonJNILogger.pauseTasksForInternalUse();
                    return;
                }
                if (i == this.A04) {
                    FFSingletonJNILogger.resumeTasksForInternalUse();
                    return;
                }
                if (i == this.A05) {
                    FFSingletonJNILogger.triggerUploadNowForInternalUse();
                    return;
                }
                i2 = this.A01;
                if (i != i2) {
                    return;
                }
                if (!this.A09.A00()) {
                    FFSingletonJNILogger.setAppStarting(false);
                    return;
                }
                j = 1000;
            }
            sendEmptyMessageDelayed(i2, j);
            return;
        }
        if (!this.A0G || !this.A0H) {
            C06E c06e = this.A0F;
            Object obj2 = message.obj;
            C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.analytics2.fabric.handler.EventDataWithLatency");
            c06e.add(obj2);
            return;
        }
        C57199Sic c57199Sic = this.A0A;
        if (c57199Sic.A00 == c57199Sic.A01) {
            A00();
        }
        Object obj3 = message.obj;
        C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.analytics2.fabric.handler.EventDataWithLatency");
        C1UH c1uh = (C1UH) obj3;
        C3G9 c3g9 = this.A08;
        c1uh.A00 = c3g9.A00.A00(c1uh.A00).A01;
        String str = c1uh.A04;
        if (str == null) {
            Object obj4 = C3D5.A00(c1uh.A07).get("extra");
            C24750yX.A0K(obj4, C18M.A00(5));
            str = (String) obj4;
            c1uh.A04 = str;
        }
        long[] jArr = c57199Sic.A03;
        int i3 = c57199Sic.A00;
        jArr[i3] = c1uh.A05;
        String[] strArr = c57199Sic.A07;
        String str2 = c1uh.A09;
        strArr[i3] = str2;
        c57199Sic.A05[i3] = c1uh.A06;
        c57199Sic.A04[i3] = c1uh.A00;
        c57199Sic.A06[i3] = str;
        c57199Sic.A08[i3] = c1uh.A0A;
        c57199Sic.A02[i3] = c1uh.A08.A00;
        c57199Sic.A00 = i3 + 1;
        if (c1uh.A0B || this.A0B.A05 || this.A0E.contains(str2)) {
            A00();
        }
        c1uh.A07.A02();
    }
}
