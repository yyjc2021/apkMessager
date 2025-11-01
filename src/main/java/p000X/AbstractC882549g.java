package p000X;

import android.os.Handler;
import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.49g */
/* loaded from: classes3.dex */
public abstract class AbstractC882549g implements C4J1 {
    public Object A02() {
        if (this instanceof C79473mf) {
            C79483mg c79483mg = new C79483mg();
            c79483mg.A00 = AbstractC32191Yk.A00;
            c79483mg.A01 = AbstractC32191Yk.A01;
            c79483mg.A02 = AbstractC32191Yk.A02;
            return c79483mg;
        }
        if (this instanceof C4NT) {
            return ((C4NT) this).A00.A02();
        }
        if (this instanceof C4L6) {
            return new C48R();
        }
        return null;
    }

    @Override // p000X.C4J1
    public Class BFH() {
        Class clsBEY = BEY();
        C24750yX.A0C(clsBEY);
        return clsBEY;
    }

    @Override // p000X.C4J1
    public Object DBD(int i, int i2) {
        return A02();
    }

    @Override // p000X.C4J1
    public Object DBb(int i, int i2) {
        return DBD(i, i2);
    }

    @Override // p000X.C4J1
    public void DDB(Object obj) {
        C13840cV c13840cV;
        if (!(this instanceof C78733lG) || (c13840cV = (C13840cV) obj) == null) {
            return;
        }
        C13860cX c13860cXA00 = C13860cX.A00();
        int i = c13840cV.A01;
        int i2 = c13840cV.A00;
        if (c13860cXA00.A00 != null) {
            long j = i2 == 0 ? i : i2 << (i + 32);
            ConcurrentHashMap concurrentHashMap = c13860cXA00.A01;
            C13840cV c13840cV2 = (C13840cV) concurrentHashMap.remove(Long.valueOf(j));
            if (c13840cV2 != null) {
                c13840cV2.A0F = true;
                c13840cV2.A09 = SystemClock.uptimeMillis();
                C13320be c13320be = c13860cXA00.A00.A02;
                if (((C13160bO) c13320be).A05 == -1) {
                    long jUptimeMillis = SystemClock.uptimeMillis() - ((C13160bO) c13320be).A02;
                    c13840cV2.A02++;
                    c13840cV2.A0B += jUptimeMillis;
                }
            }
            if (concurrentHashMap.isEmpty()) {
                C13830cU c13830cU = c13860cXA00.A00;
                if (c13830cU.A04) {
                    c13830cU.A04 = false;
                    Handler handlerA09 = c13830cU.A01;
                    if (handlerA09 == null) {
                        handlerA09 = AnonymousClass001.A09();
                        c13830cU.A01 = handlerA09;
                    }
                    handlerA09.removeCallbacks(new RunnableC13820cT(c13830cU));
                }
            }
        }
    }
}
