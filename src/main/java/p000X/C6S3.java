package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;

/* renamed from: X.6S3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6S3 extends C0JW implements InterfaceC118405he {
    public final Boolean A00;
    public final Integer A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;
    public final Long A06;
    public final Long A07;
    public final String A08;
    public final String A09;

    public C6S3(Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Long l, Long l2, String str, String str2) {
        this.A07 = l;
        this.A00 = bool;
        this.A03 = num;
        this.A04 = num2;
        this.A06 = l2;
        this.A08 = str;
        this.A09 = str2;
        this.A02 = num3;
        this.A05 = num4;
        this.A01 = num5;
    }

    public boolean equals(Object obj) {
        return obj instanceof C6S3;
    }

    public int hashCode() {
        Long l = this.A07;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.A00;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.A03;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.A04;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.A06;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.A08;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.A09;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.A02;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.A05;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.A01;
        return iHashCode9 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaLoggerMetadata(consistentThreadFbId=");
        sbA0k.append(this.A07);
        sbA0k.append(", isCutoverThread=");
        sbA0k.append(this.A00);
        sbA0k.append(", resolutionCode=");
        sbA0k.append(this.A03);
        sbA0k.append(", sendStatus=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC76793hO.A00(245));
        sbA0k.append(this.A06);
        sbA0k.append(", previewContentToken=");
        sbA0k.append(this.A08);
        sbA0k.append(", contentToken=");
        sbA0k.append(this.A09);
        sbA0k.append(", offsetFromBottom=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC76793hO.A00(MinidumpReader.MODULE_FULL_SIZE));
        sbA0k.append(this.A05);
        sbA0k.append(", attachmentType=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
