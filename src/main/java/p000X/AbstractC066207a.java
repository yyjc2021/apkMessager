package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.NoSuchElementException;

/* renamed from: X.07a */
/* loaded from: classes.dex */
public abstract class AbstractC066207a extends C0K6 {
    public static final int A03(AbstractC08010Dg abstractC08010Dg, C066307b c066307b) {
        C24750yX.A0G(abstractC08010Dg, 1);
        try {
            if (c066307b.isEmpty()) {
                throw AnonymousClass002.A05(c066307b, "Cannot get random in empty range: ", AnonymousClass001.A0k());
            }
            int i = c066307b.A01;
            int i2 = c066307b.A00;
            return i < Integer.MAX_VALUE ? abstractC08010Dg.A06(i2, i + 1) : i2 > Integer.MIN_VALUE ? abstractC08010Dg.A06(i2 - 1, i) + 1 : abstractC08010Dg.A03();
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static final C09710Mg A08(C09710Mg c09710Mg, int i) {
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Step must be positive, was: ");
            sbA0k.append(numValueOf);
            throw A07(sbA0k);
        }
        int i2 = c09710Mg.A00;
        int i3 = c09710Mg.A01;
        if (c09710Mg.A02 <= 0) {
            i = -i;
        }
        return new C09710Mg(i2, i3, i);
    }

    @NeverInline
    public static final double A00(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Cannot coerce value to an empty range: maximum ");
        sbA0k.append(d3);
        sbA0k.append(" is less than minimum ");
        sbA0k.append(d2);
        throw A07(sbA0k);
    }

    public static final float A01(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0d("Cannot coerce value to an empty range: maximum ", " is less than minimum ", '.', f3, f2));
    }

    public static final int A02(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("Cannot coerce value to an empty range: maximum ", " is less than minimum ", '.', i3, i2));
    }

    @NeverInline
    public static final long A04(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Cannot coerce value to an empty range: maximum ");
        sbA0k.append(j3);
        sbA0k.append(" is less than minimum ");
        sbA0k.append(j2);
        throw A07(sbA0k);
    }

    public static IllegalArgumentException A07(StringBuilder sb) {
        sb.append('.');
        return new IllegalArgumentException(sb.toString());
    }

    public static final C066307b A09(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? C066307b.A00 : new C066307b(i, i2 - 1);
    }

    public static final long A05(InterfaceC09590Lo interfaceC09590Lo, long j) {
        if (interfaceC09590Lo.isEmpty()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot coerce value to an empty range: ");
            sbA0k.append(interfaceC09590Lo);
            throw A07(sbA0k);
        }
        Comparable comparableBF9 = interfaceC09590Lo.BF9();
        if (j >= AnonymousClass001.A07(comparableBF9)) {
            comparableBF9 = interfaceC09590Lo.AmC();
            if (j <= AnonymousClass001.A07(comparableBF9)) {
                return j;
            }
        }
        return AnonymousClass001.A07(comparableBF9);
    }

    public static final Comparable A06(Comparable comparable, C22180su c22180su) {
        if (c22180su.isEmpty()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot coerce value to an empty range: ");
            sbA0k.append(c22180su);
            throw A07(sbA0k);
        }
        Float fValueOf = Float.valueOf(c22180su.A01);
        if (c22180su.A00(comparable, fValueOf) && !c22180su.A00(fValueOf, comparable)) {
            return fValueOf;
        }
        Float fValueOf2 = Float.valueOf(c22180su.A00);
        return (!c22180su.A00(fValueOf2, comparable) || c22180su.A00(comparable, fValueOf2)) ? comparable : fValueOf2;
    }
}
