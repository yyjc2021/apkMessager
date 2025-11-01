package p000X;

import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.4u5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C4u5 {
    public static volatile Integer A07;
    public static volatile Integer A08;
    public final C111425Kk A00;
    public final C111425Kk A01;
    public final ImmutableList A02;
    public final String A03;
    public final Integer A04;
    public final Integer A05;
    public final Set A06;

    public C4u5(C4u4 c4u4) {
        ImmutableList immutableList = c4u4.A02;
        if (immutableList == null) {
            C2N6.A07(immutableList, "nonProxyHosts");
            throw C0RU.createAndThrow();
        }
        this.A02 = immutableList;
        this.A03 = c4u4.A05;
        this.A00 = c4u4.A00;
        this.A01 = c4u4.A01;
        this.A04 = c4u4.A03;
        this.A05 = c4u4.A04;
        this.A06 = Collections.unmodifiableSet(c4u4.A06);
    }

    private Integer A00() {
        if (this.A06.contains("scope")) {
            return this.A04;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = C0RG.A00;
                }
            }
        }
        return A07;
    }

    private Integer A01() {
        if (this.A06.contains(Property.SYMBOL_Z_ORDER_SOURCE)) {
            return this.A05;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = C0RG.A00;
                }
            }
        }
        return A08;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4u5) {
                C4u5 c4u5 = (C4u5) obj;
                if (!C24750yX.areEqual(this.A02, c4u5.A02) || !C24750yX.areEqual(this.A03, c4u5.A03) || !C24750yX.areEqual(this.A00, c4u5.A00) || !C24750yX.areEqual(this.A01, c4u5.A01) || A00() != c4u5.A00() || A01() != c4u5.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A03(this.A02))));
        Integer numA00 = A00();
        int iIntValue = (iA04 * 31) + (numA00 == null ? -1 : numA00.intValue());
        Integer numA01 = A01();
        return (iIntValue * 31) + (numA01 != null ? numA01.intValue() : -1);
    }
}
