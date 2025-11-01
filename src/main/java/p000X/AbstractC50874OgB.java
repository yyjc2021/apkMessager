package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: X.OgB */
/* loaded from: classes10.dex */
public abstract class AbstractC50874OgB {
    public boolean A03() {
        return A0V() || A0W() || A0U() || A0S() || A0T() || A0Q() || A0R() || A0P() || A0O();
    }

    public AbstractC38111ku A04() {
        return null;
    }

    public AbstractC38111ku A05() {
        return null;
    }

    public AbstractC65052x4 A06() {
        return null;
    }

    public AbstractC65052x4 A07() {
        return null;
    }

    public AbstractC65052x4 A08() {
        return null;
    }

    public abstract Class A09();

    public Object A0A(C4MV c4mv) {
        c4mv.A0f(this, A09(), "no default no-arguments constructor found", C18N.A1Z());
        throw C0RU.createAndThrow();
    }

    public Object A0B(C4MV c4mv) {
        c4mv.A0f(this, A09(), "neither default (no-arguments) nor with-arguments Creator found", C18N.A1Z());
        throw C0RU.createAndThrow();
    }

    public Object A0C(C4MV c4mv, double d) {
        c4mv.A0f(this, A09(), "no double/Double-argument constructor/factory method to deserialize from Number value (%s)", Double.valueOf(d));
        throw C0RU.createAndThrow();
    }

    public Object A0D(C4MV c4mv, int i) {
        c4mv.A0f(this, A09(), "no int/Int-argument constructor/factory method to deserialize from Number value (%s)", AnonymousClass001.A1Z(i));
        throw C0RU.createAndThrow();
    }

    public Object A0E(C4MV c4mv, long j) {
        c4mv.A0f(this, A09(), "no long/Long-argument constructor/factory method to deserialize from Number value (%s)", C18N.A1a(j));
        throw C0RU.createAndThrow();
    }

    public Object A0F(C4MV c4mv, Object obj) {
        c4mv.A0f(this, A09(), "no array delegate creator specified", C18N.A1Z());
        throw C0RU.createAndThrow();
    }

    public Object A0G(C4MV c4mv, Object obj) {
        c4mv.A0f(this, A09(), "no delegate creator specified", C18N.A1Z());
        throw C0RU.createAndThrow();
    }

    public Object A0H(C4MV c4mv, String str) {
        c4mv.A0f(this, A09(), AbstractC76793hO.A00(588), str);
        throw C0RU.createAndThrow();
    }

    public Object A0I(C4MV c4mv, BigDecimal bigDecimal) {
        c4mv.A0f(this, A09(), "no BigDecimal/double/Double-argument constructor/factory method to deserialize from Number value (%s)", bigDecimal);
        throw C0RU.createAndThrow();
    }

    public Object A0J(C4MV c4mv, BigInteger bigInteger) {
        c4mv.A0f(this, A09(), "no BigInteger-argument constructor/factory method to deserialize from Number value (%s)", bigInteger);
        throw C0RU.createAndThrow();
    }

    public Object A0K(C4MV c4mv, boolean z) {
        c4mv.A0f(this, A09(), "no boolean/Boolean-argument constructor/factory method to deserialize from boolean value (%s)", Boolean.valueOf(z));
        throw C0RU.createAndThrow();
    }

    public Object A0L(C4MV c4mv, Object[] objArr) {
        c4mv.A0f(this, A09(), "no creator with arguments specified", C18N.A1Z());
        throw C0RU.createAndThrow();
    }

    public boolean A0M() {
        return false;
    }

    public boolean A0N() {
        return false;
    }

    public boolean A0O() {
        return false;
    }

    public boolean A0P() {
        return false;
    }

    public boolean A0Q() {
        return false;
    }

    public boolean A0R() {
        return false;
    }

    public boolean A0S() {
        return false;
    }

    public boolean A0T() {
        return false;
    }

    public boolean A0U() {
        return false;
    }

    public boolean A0V() {
        return A07() != null;
    }

    public boolean A0W() {
        return false;
    }

    public AnonymousClass581[] A0X(C38921mD c38921mD) {
        return null;
    }
}
