package p000X;

import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.base.Ticker;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.37O, reason: invalid class name */
/* loaded from: classes2.dex */
public class C37O extends ME2 implements Serializable {
    public static final long serialVersionUID = 1;
    public transient InterfaceC50553OYf A00;
    public final int concurrencyLevel;
    public final long expireAfterAccessNanos;
    public final long expireAfterWriteNanos;
    public final Equivalence keyEquivalence;
    public final EnumC31791Wm keyStrength;
    public final C3Jf loader;
    public final long maxWeight;
    public final C4LO removalListener;
    public final Ticker ticker;
    public final Equivalence valueEquivalence;
    public final EnumC31791Wm valueStrength;
    public final InterfaceC75483d8 weigher;

    public C37O(ConcurrentMapC31751Wg cache) {
        EnumC31791Wm enumC31791Wm = cache.A0G;
        EnumC31791Wm enumC31791Wm2 = cache.A0H;
        Equivalence equivalence = cache.A0A;
        Equivalence equivalence2 = cache.A0B;
        long j = cache.A07;
        long j2 = cache.A06;
        long j3 = cache.A08;
        InterfaceC75483d8 interfaceC75483d8 = cache.A0J;
        int i = cache.A03;
        C4LO c4lo = cache.A0I;
        Ticker ticker = cache.A0C;
        C3Jf c3Jf = cache.A0E;
        this.keyStrength = enumC31791Wm;
        this.valueStrength = enumC31791Wm2;
        this.keyEquivalence = equivalence;
        this.valueEquivalence = equivalence2;
        this.expireAfterWriteNanos = j;
        this.expireAfterAccessNanos = j2;
        this.maxWeight = j3;
        this.weigher = interfaceC75483d8;
        this.concurrencyLevel = i;
        this.removalListener = c4lo;
        this.ticker = (ticker == Ticker.SYSTEM_TICKER || ticker == C31701Wa.A0G) ? null : ticker;
        this.loader = c3Jf;
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        this.A00 = A03().A02();
    }

    private Object readResolve() {
        return this.A00;
    }

    @Override // p000X.C4IG
    public /* bridge */ /* synthetic */ Object A01() {
        return this.A00;
    }

    @Override // p000X.ME2
    public InterfaceC50553OYf A02() {
        return this.A00;
    }

    public C31701Wa A03() {
        C31701Wa c31701Wa = new C31701Wa();
        EnumC31791Wm enumC31791Wm = this.keyStrength;
        EnumC31791Wm enumC31791Wm2 = c31701Wa.A0A;
        Preconditions.checkState(AnonymousClass001.A1T(enumC31791Wm2), "Key strength was already set to %s", enumC31791Wm2);
        Preconditions.checkNotNull(enumC31791Wm);
        c31701Wa.A0A = enumC31791Wm;
        EnumC31791Wm enumC31791Wm3 = this.valueStrength;
        EnumC31791Wm enumC31791Wm4 = c31701Wa.A0B;
        Preconditions.checkState(AnonymousClass001.A1T(enumC31791Wm4), "Value strength was already set to %s", enumC31791Wm4);
        Preconditions.checkNotNull(enumC31791Wm3);
        c31701Wa.A0B = enumC31791Wm3;
        Equivalence equivalence = this.keyEquivalence;
        Equivalence equivalence2 = c31701Wa.A06;
        Preconditions.checkState(AnonymousClass001.A1T(equivalence2), "key equivalence was already set to %s", equivalence2);
        Preconditions.checkNotNull(equivalence);
        c31701Wa.A06 = equivalence;
        Equivalence equivalence3 = this.valueEquivalence;
        Equivalence equivalence4 = c31701Wa.A07;
        Preconditions.checkState(AnonymousClass001.A1T(equivalence4), "value equivalence was already set to %s", equivalence4);
        Preconditions.checkNotNull(equivalence3);
        c31701Wa.A07 = equivalence3;
        int i = this.concurrencyLevel;
        int i2 = c31701Wa.A00;
        Preconditions.checkState(AnonymousClass001.A1P(i2, -1), "concurrency level was already set to %s", i2);
        Preconditions.checkArgument(i > 0);
        c31701Wa.A00 = i;
        c31701Wa.A06(this.removalListener);
        c31701Wa.A0E = false;
        long j = this.expireAfterWriteNanos;
        if (j > 0) {
            c31701Wa.A05(j, TimeUnit.NANOSECONDS);
        }
        long j2 = this.expireAfterAccessNanos;
        if (j2 > 0) {
            c31701Wa.A04(j2, TimeUnit.NANOSECONDS);
        }
        InterfaceC75483d8 interfaceC75483d8 = this.weigher;
        if (interfaceC75483d8 != EnumC31821Wq.A01) {
            Preconditions.checkState(AnonymousClass001.A1T(c31701Wa.A0D));
            if (c31701Wa.A0E) {
                long j3 = c31701Wa.A03;
                Preconditions.checkState(j3 == -1, "weigher can not be combined with maximum size (%s provided)", j3);
            }
            Preconditions.checkNotNull(interfaceC75483d8);
            c31701Wa.A0D = interfaceC75483d8;
            long j4 = this.maxWeight;
            if (j4 != -1) {
                long j5 = c31701Wa.A04;
                Preconditions.checkState(AnonymousClass001.A1O((j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1))), "maximum weight was already set to %s", j5);
                long j6 = c31701Wa.A03;
                Preconditions.checkState(AnonymousClass001.A1O((j6 > (-1L) ? 1 : (j6 == (-1L) ? 0 : -1))), "maximum size was already set to %s", j6);
                Preconditions.checkArgument(j4 >= 0, "maximum weight must not be negative");
                c31701Wa.A04 = j4;
            }
        } else {
            long j7 = this.maxWeight;
            if (j7 != -1) {
                c31701Wa.A03(j7);
            }
        }
        Ticker ticker = this.ticker;
        if (ticker != null) {
            if (c31701Wa.A09 != null) {
                Preconditions.checkState(false);
                throw C0RU.createAndThrow();
            }
            c31701Wa.A09 = ticker;
        }
        return c31701Wa;
    }
}
