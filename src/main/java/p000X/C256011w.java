package p000X;

import android.content.Context;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.11w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C256011w {
    public Context A00;
    public RealtimeSinceBootClock A01;
    public AtomicLong A02;
    public AtomicLong A03;
    public AtomicLong A04;
    public AtomicLong A05;
    public AtomicLong A06;
    public volatile String A07;

    public C255911v A00(boolean z) {
        String str = this.A07;
        long j = this.A05.get() - this.A06.get();
        AtomicLong atomicLong = this.A03;
        long j2 = atomicLong.get() - this.A02.get();
        long j3 = atomicLong.get() - this.A04.get();
        C255911v c255911v = new C255911v();
        c255911v.A03 = str;
        c255911v.A00 = j;
        c255911v.A02 = j2;
        c255911v.A01 = j3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z) {
            this.A02.set(0L);
            this.A03.set(0L);
        }
        return c255911v;
    }
}
