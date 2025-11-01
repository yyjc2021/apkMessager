package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* renamed from: X.3ji */
/* loaded from: classes3.dex */
public final class C77933ji {
    public C4UR A00;
    public boolean A03;
    public final C79583mt A04;
    public HashMap A02 = new HashMap();
    public C79593mu A01 = new C79593mu();

    @NeverInline
    public C77933ji(C79583mt c79583mt) {
        this.A04 = c79583mt;
    }

    public static HashMap A00(C77933ji c77933ji, boolean z) {
        if (c77933ji.A00 != null) {
            HashMap map = c77933ji.A02;
            if (!map.isEmpty() && (z || map.size() >= 100 || c77933ji.A03)) {
                c77933ji.A02 = AnonymousClass001.A0w();
                c77933ji.A03 = false;
                return map;
            }
        }
        return null;
    }

    public void A01(EnumC275319x enumC275319x, Boolean bool, Integer num, Integer num2, Integer num3, String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        synchronized (this) {
            C79593mu c79593mu = this.A01;
            c79593mu.A0C = num;
            c79593mu.A0G = str;
            c79593mu.A0F = str2;
            c79593mu.A0D = num2;
            c79593mu.A0A = enumC275319x;
            c79593mu.A0E = num3;
            c79593mu.A0B = bool;
            c79593mu.A0H = !this.A04.A00.A01;
            C79593mu c79593mu2 = (C79593mu) this.A02.get(this.A01);
            if (c79593mu2 == null) {
                c79593mu2 = this.A01;
                this.A02.put(c79593mu2, c79593mu2);
                this.A01 = new C79593mu();
            }
            c79593mu2.A07 += j;
            c79593mu2.A01 += j2;
            c79593mu2.A09 += j3;
            c79593mu2.A00 += j4;
            c79593mu2.A04 += j5;
            c79593mu2.A03 += j6;
            c79593mu2.A02 += j7;
            c79593mu2.A06 += j8;
            c79593mu2.A05 += j9;
            long j10 = c79593mu2.A08 + 1;
            c79593mu2.A08 = j10;
            if (j10 >= 1000) {
                this.A03 = true;
            }
            HashMap mapA00 = A00(this, false);
            if (mapA00 == null) {
                return;
            }
            C4UR c4ur = this.A00;
            Preconditions.checkNotNull(c4ur);
            c4ur.A00(mapA00);
        }
    }
}
