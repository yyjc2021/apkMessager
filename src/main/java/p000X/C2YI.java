package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;

/* renamed from: X.2YI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2YI extends C0JW implements InterfaceC90074Ie {
    public final MontageBucketPreview A00;
    public final InterfaceC78183kB A01;
    public final Long A02;
    public final String A03;

    public C2YI(MontageBucketPreview montageBucketPreview, InterfaceC78183kB interfaceC78183kB, Long l, String str) {
        this.A01 = interfaceC78183kB;
        this.A00 = montageBucketPreview;
        this.A03 = str;
        this.A02 = l;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2YI) {
                C2YI c2yi = (C2YI) obj;
                if (!C24750yX.areEqual(this.A01, c2yi.A01) || !C24750yX.areEqual(this.A00, c2yi.A00) || !C24750yX.areEqual(this.A03, c2yi.A03) || !C24750yX.areEqual(this.A02, c2yi.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (((C18N.A06(this.A01) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A03)) * 31;
        Long l = this.A02;
        return iA06 + (l != null ? l.hashCode() : 0);
    }
}
