package p000X;

import android.content.ContentValues;

/* renamed from: X.Lqe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46113Lqe extends C0JW {
    public final int A00;
    public final long A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final long A0C;

    public C46113Lqe(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, long j, long j2, boolean z, boolean z2) {
        this.A04 = str;
        this.A09 = str2;
        this.A07 = str3;
        this.A08 = str4;
        this.A01 = j;
        this.A0C = j2;
        this.A05 = str5;
        this.A06 = str6;
        this.A03 = str7;
        this.A02 = str8;
        this.A00 = i;
        this.A0A = z;
        this.A0B = z2;
    }

    public static String A00(C46113Lqe c46113Lqe) {
        return AbstractC48728NNx.A01(null, c46113Lqe.A08);
    }

    public final ContentValues A01() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tab_id", this.A04);
        contentValues.put("tab_url", this.A09);
        contentValues.put("tab_title", this.A07);
        contentValues.put("tracking_codes", this.A08);
        AbstractC93744aC.A15(contentValues, "created_timestamp", this.A01);
        AbstractC93744aC.A15(contentValues, "last_accessed_timestamp", this.A0C);
        contentValues.put("parent_tab_id", this.A05);
        contentValues.put("parent_tab_url", this.A06);
        contentValues.put("business_name", this.A03);
        contentValues.put("business_image_url", this.A02);
        C18N.A1B(contentValues, "tab_type", this.A00);
        contentValues.put("is_business_verified", Boolean.valueOf(this.A0A));
        contentValues.put("is_oc_oe_ad", Boolean.valueOf(this.A0B));
        return contentValues;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46113Lqe) {
                C46113Lqe c46113Lqe = (C46113Lqe) obj;
                if (!C24750yX.areEqual(this.A04, c46113Lqe.A04) || !C24750yX.areEqual(this.A09, c46113Lqe.A09) || !C24750yX.areEqual(this.A07, c46113Lqe.A07) || !C24750yX.areEqual(this.A08, c46113Lqe.A08) || this.A01 != c46113Lqe.A01 || this.A0C != c46113Lqe.A0C || !C24750yX.areEqual(this.A05, c46113Lqe.A05) || !C24750yX.areEqual(this.A06, c46113Lqe.A06) || !C24750yX.areEqual(this.A03, c46113Lqe.A03) || !C24750yX.areEqual(this.A02, c46113Lqe.A02) || this.A00 != c46113Lqe.A00 || this.A0A != c46113Lqe.A0A || this.A0B != c46113Lqe.A0B) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A05, AnonymousClass002.A01(this.A0C, AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A07, AnonymousClass001.A04(this.A09, AbstractC93734aB.A03(this.A04)))))))))) + this.A00) * 31, this.A0A), this.A0B);
    }
}
