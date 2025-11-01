package p000X;

import android.os.SystemClock;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import java.util.Deque;

/* renamed from: X.7Zi, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7Zi {
    public static synchronized Integer A00(AbrContextAwareConfiguration abrContextAwareConfiguration) {
        Integer num;
        boolean z;
        long jLongValue;
        long j;
        Long l;
        C115785cW c115785cW = C115785cW.A02;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        num = C0RG.A0C;
        C115315be c115315be = abrContextAwareConfiguration.abrSetting;
        long j2 = c115315be.personalizedAggressiveStallDuration;
        long j3 = c115315be.personalizedVeryAggressiveStallDuration;
        long j4 = c115315be.personalizedConservativeStallDuration;
        synchronized (c115785cW) {
            try {
                z = C115785cW.A01;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            synchronized (c115785cW) {
                try {
                    jLongValue = -1;
                    if (C115785cW.A01) {
                        Deque deque = C115785cW.A04;
                        if (!deque.isEmpty() && (l = (Long) deque.peekLast()) != null) {
                            jLongValue = l.longValue();
                        }
                    }
                } finally {
                }
            }
            synchronized (C157707aU.class) {
                try {
                    j = C157707aU.A00;
                } finally {
                }
            }
            if (j >= j2 && jLongValue < jElapsedRealtime - j2) {
                num = C0RG.A0N;
                if (j >= j3 && jLongValue < jElapsedRealtime - j3) {
                    num = C0RG.A0Y;
                }
            } else if (jLongValue >= jElapsedRealtime - j4) {
                num = C0RG.A01;
                if (c115785cW.A00((int) j4) > 1) {
                    num = C0RG.A00;
                }
            }
        }
        return num;
    }
}
