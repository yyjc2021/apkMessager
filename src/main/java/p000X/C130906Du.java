package p000X;

import android.net.Uri;

/* renamed from: X.6Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130906Du extends C0JW implements InterfaceC1519178w {
    public final Uri A00;
    public final Uri A01;
    public final EnumC125845w6 A02;
    public final C6FS A03;
    public final Integer A04;
    public final Long A05;
    public final String A06;

    public C130906Du(Uri uri, Uri uri2, EnumC125845w6 enumC125845w6, Integer num, Long l, String str) {
        C24750yX.A0G(str, 1);
        this.A06 = str;
        this.A04 = num;
        this.A05 = l;
        this.A02 = enumC125845w6;
        this.A00 = uri;
        this.A01 = uri2;
        this.A03 = C6FS.A20;
    }

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return this.A03;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return this.A03.requiredCapability;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130906Du) {
                C130906Du c130906Du = (C130906Du) obj;
                if (!C24750yX.areEqual(this.A06, c130906Du.A06) || !C24750yX.areEqual(this.A04, c130906Du.A04) || !C24750yX.areEqual(this.A05, c130906Du.A05) || this.A02 != c130906Du.A02 || !C24750yX.areEqual(this.A00, c130906Du.A00) || !C24750yX.areEqual(this.A01, c130906Du.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.A06.hashCode() * 31;
        Integer num = this.A04;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.A05;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        EnumC125845w6 enumC125845w6 = this.A02;
        int iHashCode4 = (iHashCode3 + (enumC125845w6 == null ? 0 : enumC125845w6.hashCode())) * 31;
        Uri uri = this.A00;
        int iHashCode5 = (iHashCode4 + (uri == null ? 0 : uri.hashCode())) * 31;
        Uri uri2 = this.A01;
        return iHashCode5 + (uri2 != null ? uri2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("GenericXmaAction(ctaType=");
        sb.append(this.A06);
        sb.append(", ctaId=");
        sb.append(this.A04);
        sb.append(", targetId=");
        sb.append(this.A05);
        sb.append(", targetType=");
        sb.append(this.A02);
        sb.append(", actionUri=");
        sb.append(this.A00);
        sb.append(", nativeUri=");
        sb.append(this.A01);
        sb.append(')');
        return sb.toString();
    }
}
