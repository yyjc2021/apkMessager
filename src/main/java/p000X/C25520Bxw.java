package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Bxw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25520Bxw extends AbstractC64162vT {

    @Comparable(type = 13)
    public BSk A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        boolean zBooleanValue;
        boolean z;
        boolean z2;
        int i = c52122Sr.A00;
        if (i == 0) {
            c1287464t = new C1287464t();
            BSk bSk = this.A00;
            c1287464t.A00 = bSk;
            Boolean boolValueOf = bSk != null ? Boolean.valueOf(bSk.A00) : null;
            if (boolValueOf == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            zBooleanValue = !boolValueOf.booleanValue();
            if (bSk != null) {
                z = bSk.A01;
                if (Boolean.valueOf(z) != null) {
                    z2 = bSk.A02;
                    if (Boolean.valueOf(z2) == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                }
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (i == 1) {
            c1287464t = new C1287464t();
            BSk bSk2 = this.A00;
            c1287464t.A00 = bSk2;
            Boolean boolValueOf2 = bSk2 != null ? Boolean.valueOf(bSk2.A00) : null;
            if (boolValueOf2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            zBooleanValue = boolValueOf2.booleanValue();
            if (bSk2 != null) {
                boolean z3 = bSk2.A01;
                if (Boolean.valueOf(z3) != null) {
                    z = !z3;
                    z2 = bSk2.A02;
                    if (Boolean.valueOf(z2) == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                }
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (i == 2) {
            c1287464t = new C1287464t();
            BSk bSk3 = this.A00;
            c1287464t.A00 = bSk3;
            Boolean boolValueOf3 = bSk3 != null ? Boolean.valueOf(bSk3.A00) : null;
            if (boolValueOf3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            zBooleanValue = boolValueOf3.booleanValue();
            if (bSk3 != null) {
                z = bSk3.A01;
                if (Boolean.valueOf(z) != null) {
                    boolean z4 = bSk3.A02;
                    if (Boolean.valueOf(z4) == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    z2 = !z4;
                }
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        return;
        BSk bSk4 = new BSk(3, zBooleanValue, z, z2);
        c1287464t.A00 = bSk4;
        this.A00 = bSk4;
    }
}
