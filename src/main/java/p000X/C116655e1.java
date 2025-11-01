package p000X;

import android.util.LruCache;

/* renamed from: X.5e1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116655e1 {
    public static final C116655e1 A04 = new C116655e1();
    public boolean A02;
    public long A00 = 0;
    public long A01 = 0;
    public final LruCache A03 = new LruCache(5);

    public Integer A00(String str) {
        int iIntValue;
        if (this.A02 && str != null) {
            synchronized (this) {
                Integer num = (Integer) this.A03.get(str);
                iIntValue = num != null ? num.intValue() : 0;
            }
            long j = this.A00;
            if (j > 0 && iIntValue > j) {
                return C0RG.A00;
            }
            long j2 = this.A01;
            if (j2 > 0 && iIntValue > j2) {
                return C0RG.A01;
            }
        }
        return C0RG.A0C;
    }
}
