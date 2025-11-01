package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Bxv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25519Bxv extends AbstractC64162vT {

    @Comparable(type = 13)
    public C194979Hm A00;

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        if (java.lang.Boolean.valueOf(r2) != null) goto L16;
     */
    @Override // p000X.AbstractC64162vT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        boolean zBooleanValue;
        boolean z;
        int i = c52122Sr.A00;
        if (i == 0) {
            c1287464t = new C1287464t();
            C194979Hm c194979Hm = this.A00;
            c1287464t.A00 = c194979Hm;
            Boolean boolValueOf = c194979Hm != null ? Boolean.valueOf(c194979Hm.A00) : null;
            if (boolValueOf == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            zBooleanValue = !boolValueOf.booleanValue();
            if (c194979Hm != null) {
                z = c194979Hm.A01;
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (i == 1) {
            c1287464t = new C1287464t();
            C194979Hm c194979Hm2 = this.A00;
            c1287464t.A00 = c194979Hm2;
            Boolean boolValueOf2 = c194979Hm2 != null ? Boolean.valueOf(c194979Hm2.A00) : null;
            if (boolValueOf2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            zBooleanValue = boolValueOf2.booleanValue();
            if (c194979Hm2 != null) {
                boolean z2 = c194979Hm2.A01;
                if (Boolean.valueOf(z2) != null) {
                    z = !z2;
                }
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        return;
        C194979Hm c194979Hm3 = new C194979Hm(zBooleanValue, z, 2);
        c1287464t.A00 = c194979Hm3;
        this.A00 = c194979Hm3;
    }
}
