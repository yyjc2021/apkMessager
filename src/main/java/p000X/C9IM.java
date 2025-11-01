package p000X;

/* renamed from: X.9IM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IM extends C0JW implements InterfaceC118405he {
    public final Long A00;
    public final int A01;
    public final Boolean A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public C9IM(Boolean bool, Integer num, Long l, String str, String str2, String str3, int i) {
        this.A00 = l;
        this.A03 = num;
        this.A02 = bool;
        this.A06 = str;
        this.A01 = i;
        this.A04 = str2;
        this.A05 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9IM) {
                C9IM c9im = (C9IM) obj;
                if (!C24750yX.areEqual(this.A00, c9im.A00) || !C24750yX.areEqual(this.A03, c9im.A03) || !C24750yX.areEqual(this.A02, c9im.A02) || !C24750yX.areEqual(this.A06, c9im.A06) || this.A01 != c9im.A01 || !C24750yX.areEqual(this.A04, c9im.A04) || !C24750yX.areEqual(this.A05, c9im.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A06)) * 31) + this.A01) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A05);
    }
}
