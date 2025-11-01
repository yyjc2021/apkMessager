package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Calendar;

/* renamed from: X.4d6 */
/* loaded from: classes4.dex */
public final class C95234d6 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public Long A03;
    public boolean A04;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r13v0 X.4d6) */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006e A[Catch: all -> 0x009d, TryCatch #0 {, blocks: (B:36:0x0001, B:38:0x0005, B:40:0x001f, B:42:0x0025, B:43:0x0028, B:45:0x002c, B:48:0x003f, B:53:0x0069, B:55:0x006e, B:56:0x0071, B:58:0x0088, B:51:0x0052, B:46:0x0031), top: B:64:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0088 A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #0 {, blocks: (B:36:0x0001, B:38:0x0005, B:40:0x001f, B:42:0x0025, B:43:0x0028, B:45:0x002c, B:48:0x003f, B:53:0x0069, B:55:0x006e, B:56:0x0071, B:58:0x0088, B:51:0x0052, B:46:0x0031), top: B:64:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A00(C95234d6 c95234d6, boolean z) {
        long timeInMillis;
        long j;
        long jLongValue;
        synchronized (c95234d6) {
            if (c95234d6.A04) {
                C1GO c1go = (C1GO) C273418w.A0D(c95234d6.A01);
                C24750yX.A0G(c1go, 0);
                long j2 = c1go.A0e;
                long j3 = j2 / 1000;
                if ((j2 ^ 1000) < 0 && 1000 * j3 != j2) {
                    j3--;
                }
                Long l = c95234d6.A03;
                Long lValueOf = l == null ? Long.valueOf(j3) : Long.valueOf(Math.max(l.longValue(), j3));
                if (z) {
                    timeInMillis = Calendar.getInstance().getTimeInMillis();
                    j = timeInMillis / 1000;
                    if ((timeInMillis ^ 1000) < 0) {
                        if (1000 * j != timeInMillis) {
                            j--;
                        }
                    }
                    String id = Calendar.getInstance().getTimeZone().getID();
                    C24750yX.A0C(id);
                    jLongValue = lValueOf.longValue();
                    if (j > jLongValue) {
                        ((C27400CuN) C273418w.A0D(c95234d6.A02)).A00(c95234d6.A00, id, jLongValue, j);
                        c95234d6.A03 = Long.valueOf(j);
                    }
                } else {
                    C1GO c1go2 = (C1GO) C273418w.A0D(c95234d6.A01);
                    C24750yX.A0G(c1go2, 0);
                    timeInMillis = c1go2.A0h;
                    j = timeInMillis / 1000;
                    if ((timeInMillis ^ 1000) < 0) {
                        if (1000 * j != timeInMillis) {
                        }
                    }
                    String id2 = Calendar.getInstance().getTimeZone().getID();
                    C24750yX.A0C(id2);
                    jLongValue = lValueOf.longValue();
                    if (j > jLongValue) {
                    }
                }
            }
        }
    }
}
