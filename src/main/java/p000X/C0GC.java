package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.Arrays;
import java.util.IllegalFormatException;

/* renamed from: X.0GC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0GC {
    public static final C07e A08;
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public Integer A05;
    public String A06;
    public Object[] A07;

    static {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C0NI c0ni = new C0NI() { // from class: X.0F3
            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ Object AJB() {
                return new C0GC();
            }

            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ void COl(Object obj) {
                C0GC c0gc = (C0GC) obj;
                if (c0gc != null) {
                    C07e c07e = C0GC.A08;
                    c0gc.A06 = null;
                    c0gc.A07 = null;
                }
            }
        };
        if (awakeTimeSinceBootClock == null) {
            throw AnonymousClass001.A0L("Must add a clock to the object pool builder");
        }
        A08 = new C07e(c0ni, awakeTimeSinceBootClock, C0GC.class, 16, 1024, 16);
    }

    public final String A00() {
        Object[] objArr = this.A07;
        if (objArr != null) {
            try {
                this.A06 = StringFormatUtil.formatStrLocaleSafe(this.A06, Arrays.copyOf(objArr, objArr.length));
                this.A07 = null;
            } catch (IllegalFormatException e) {
                C18960nH.A0J("TraceEvent", "Bad format string", e);
                this.A07 = null;
            }
        }
        return this.A06;
    }

    public String toString() {
        String strA00 = A00();
        if (strA00 != null) {
            return strA00;
        }
        throw AnonymousClass001.A0O();
    }
}
