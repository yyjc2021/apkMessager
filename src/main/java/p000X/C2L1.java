package p000X;

import android.net.Uri;

/* renamed from: X.2L1 */
/* loaded from: classes2.dex */
public final class C2L1 extends C2CD {
    public final Uri A00;
    public final Uri A01;
    public final Uri A02;
    public final C1291766s A03;
    public final C1292166w A04;
    public final Integer A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2L1(Uri uri, Uri uri2, Uri uri3, EnumC49252Fb enumC49252Fb, C2F8 c2f8, C1291766s c1291766s, C1292166w c1292166w, Integer num) {
        super(c2f8);
        C24750yX.A0G(num, 7);
        c2f8.A0A = enumC49252Fb;
        c2f8.A0G = "e2ee_cache_id";
        this.A03 = c1291766s;
        this.A00 = uri;
        this.A02 = uri2;
        this.A01 = uri3;
        this.A04 = c1292166w;
        this.A05 = num;
    }

    @Override // p000X.C2CD
    public boolean equals(Object obj) {
        if (!(obj instanceof C2L1) || !super.equals(obj)) {
            return false;
        }
        C2L1 c2l1 = (C2L1) obj;
        return C24750yX.areEqual(this.A03, c2l1.A03) && C24750yX.areEqual(this.A00, c2l1.A00) && C24750yX.areEqual(this.A02, c2l1.A02) && C24750yX.areEqual(this.A01, c2l1.A01) && this.A05 == c2l1.A05;
    }

    @Override // p000X.C2CD
    public int hashCode() {
        int iA07 = C18N.A07(this.A00, (super.hashCode() * 31) + AnonymousClass001.A03(this.A03)) + AnonymousClass001.A03(this.A02);
        Uri uri = this.A01;
        int iHashCode = iA07 + (uri != null ? uri.hashCode() : 0);
        Integer num = this.A05;
        return iHashCode + C18Q.A03(num, C3DW.A00(num));
    }
}
