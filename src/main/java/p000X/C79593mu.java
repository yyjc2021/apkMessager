package p000X;

import com.google.common.base.Objects;
import java.util.Arrays;

/* renamed from: X.3mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79593mu {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public EnumC275319x A0A;
    public Boolean A0B;
    public Integer A0C;
    public Integer A0D;
    public Integer A0E;
    public String A0F;
    public String A0G;
    public boolean A0H;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C79593mu) {
                C79593mu c79593mu = (C79593mu) obj;
                if (this.A0C != c79593mu.A0C || !this.A0G.equals(c79593mu.A0G) || !this.A0F.equals(c79593mu.A0F) || this.A0D != c79593mu.A0D || this.A0A != c79593mu.A0A || this.A0E != c79593mu.A0E || !Objects.equal(this.A0B, c79593mu.A0B) || this.A0H != c79593mu.A0H) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A0C;
        Integer num2 = this.A0D;
        EnumC275319x enumC275319x = this.A0A;
        return Arrays.hashCode(new Object[]{num, num2, Integer.valueOf(enumC275319x == null ? -1 : enumC275319x.ordinal()), this.A0E, this.A0G, this.A0F, this.A0B, Boolean.valueOf(this.A0H)});
    }
}
