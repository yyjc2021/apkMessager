package p000X;

import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers$SupplierOfInstance;
import com.google.common.base.Ticker;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* renamed from: X.1Wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C31701Wa {
    public static final Supplier A0F = new Suppliers$SupplierOfInstance(new InterfaceC90194Is() { // from class: X.1Wb
    });
    public static final Ticker A0G = new Ticker() { // from class: X.1Wd
        @Override // com.google.common.base.Ticker
        public long read() {
            return 0L;
        }
    };
    public Equivalence A06;
    public Equivalence A07;
    public Ticker A09;
    public EnumC31791Wm A0A;
    public EnumC31791Wm A0B;
    public C4LO A0C;
    public InterfaceC75483d8 A0D;
    public boolean A0E = true;
    public int A00 = -1;
    public long A03 = -1;
    public long A04 = -1;
    public long A02 = -1;
    public long A01 = -1;
    public long A05 = -1;
    public Supplier A08 = A0F;

    public static void A00(C31701Wa c31701Wa) {
        boolean z;
        String str;
        if (c31701Wa.A0D == null) {
            z = c31701Wa.A04 == -1;
            str = "maximumWeight requires weigher";
        } else {
            boolean z2 = c31701Wa.A0E;
            long j = c31701Wa.A04;
            if (!z2) {
                if (j == -1) {
                    AbstractC69323Fh.A00.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
                    return;
                }
                return;
            }
            z = j != -1;
            str = "weigher requires maximumWeight";
        }
        if (z) {
            return;
        }
        Preconditions.checkState(z, str);
        throw C0RU.createAndThrow();
    }

    public C31851Ww A01(C3Jf loader) {
        A00(this);
        if (loader != null) {
            return new C31851Ww(new ConcurrentMapC31751Wg(this, loader));
        }
        Preconditions.checkNotNull(loader);
        throw C0RU.createAndThrow();
    }

    public C63272te A02() {
        A00(this);
        return new C63272te(new ConcurrentMapC31751Wg(this, null));
    }

    public void A03(long maximumSize) {
        long j = this.A03;
        boolean z = j == -1;
        if (z) {
            long j2 = this.A04;
            boolean z2 = j2 == -1;
            if (z2) {
                boolean z3 = this.A0D == null;
                if (z3) {
                    boolean z4 = maximumSize >= 0;
                    if (z4) {
                        this.A03 = maximumSize;
                        return;
                    }
                    Preconditions.checkArgument(z4, "maximum size must not be negative");
                } else {
                    Preconditions.checkState(z3, "maximum size can not be combined with weigher");
                }
            } else {
                Preconditions.checkState(z2, "maximum weight was already set to %s", j2);
            }
        } else {
            Preconditions.checkState(z, "maximum size was already set to %s", j);
        }
        throw C0RU.createAndThrow();
    }

    public void A04(long duration, TimeUnit unit) {
        long j = this.A01;
        boolean z = j == -1;
        if (!z) {
            Preconditions.checkState(z, "expireAfterAccess was already set to %s ns", j);
            throw C0RU.createAndThrow();
        }
        if (!(duration >= 0)) {
            throw new IllegalArgumentException(Strings.lenientFormat("duration cannot be negative: %s %s", Long.valueOf(duration), unit));
        }
        this.A01 = unit.toNanos(duration);
    }

    public void A05(long duration, TimeUnit unit) {
        long j = this.A02;
        boolean z = j == -1;
        if (!z) {
            Preconditions.checkState(z, "expireAfterWrite was already set to %s ns", j);
            throw C0RU.createAndThrow();
        }
        if (!(duration >= 0)) {
            throw new IllegalArgumentException(Strings.lenientFormat("duration cannot be negative: %s %s", Long.valueOf(duration), unit));
        }
        this.A02 = unit.toNanos(duration);
    }

    public void A06(C4LO listener) {
        if (this.A0C != null) {
            Preconditions.checkState(false);
        } else {
            if (listener != null) {
                this.A0C = listener;
                return;
            }
            Preconditions.checkNotNull(listener);
        }
        throw C0RU.createAndThrow();
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        int i = this.A00;
        if (i != -1) {
            stringHelper.add("concurrencyLevel", i);
        }
        long j = this.A03;
        if (j != -1) {
            stringHelper.add("maximumSize", j);
        }
        long j2 = this.A04;
        if (j2 != -1) {
            stringHelper.add("maximumWeight", j2);
        }
        long j3 = this.A02;
        if (j3 != -1) {
            stringHelper.add("expireAfterWrite", AbstractC10760Rg.A0K(j3, "ns"));
        }
        long j4 = this.A01;
        if (j4 != -1) {
            stringHelper.add("expireAfterAccess", AbstractC10760Rg.A0K(j4, "ns"));
        }
        EnumC31791Wm enumC31791Wm = this.A0A;
        if (enumC31791Wm != null) {
            stringHelper.add("keyStrength", Ascii.toLowerCase(enumC31791Wm.toString()));
        }
        EnumC31791Wm enumC31791Wm2 = this.A0B;
        if (enumC31791Wm2 != null) {
            stringHelper.add("valueStrength", Ascii.toLowerCase(enumC31791Wm2.toString()));
        }
        if (this.A06 != null) {
            stringHelper.addValue("keyEquivalence");
        }
        if (this.A07 != null) {
            stringHelper.addValue("valueEquivalence");
        }
        if (this.A0C != null) {
            stringHelper.addValue("removalListener");
        }
        return stringHelper.toString();
    }
}
