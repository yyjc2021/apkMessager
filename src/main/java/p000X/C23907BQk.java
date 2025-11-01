package p000X;

import android.net.Uri;

/* renamed from: X.BQk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23907BQk extends C0JW {
    public Uri A00;
    public Uri A01;
    public Uri A02;
    public Uri A03;
    public Integer A04;
    public Integer A05;
    public Long A06;
    public String A07;
    public String A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23907BQk) {
                C23907BQk c23907BQk = (C23907BQk) obj;
                if (!C24750yX.areEqual(this.A03, c23907BQk.A03) || !C24750yX.areEqual(this.A05, c23907BQk.A05) || !C24750yX.areEqual(this.A04, c23907BQk.A04) || !C24750yX.areEqual(this.A00, c23907BQk.A00) || !C24750yX.areEqual(this.A08, c23907BQk.A08) || !C24750yX.areEqual(this.A07, c23907BQk.A07) || !C24750yX.areEqual(this.A02, c23907BQk.A02) || !C24750yX.areEqual(this.A01, c23907BQk.A01) || !C24750yX.areEqual(this.A06, c23907BQk.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((C18N.A06(this.A03) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichResponseXmaMedia(previewMediaUri=");
        sbA0k.append(this.A03);
        sbA0k.append(", previewMediaWidth=");
        sbA0k.append(this.A05);
        sbA0k.append(", previewMediaHeight=");
        sbA0k.append(this.A04);
        sbA0k.append(", fullMediaUri=");
        sbA0k.append(this.A00);
        sbA0k.append(", mediaSourceText=");
        sbA0k.append(this.A08);
        sbA0k.append(", mediaSourceSubtitle=");
        sbA0k.append(this.A07);
        sbA0k.append(", mediaSourceUri=");
        sbA0k.append(this.A02);
        sbA0k.append(", mediaSourceFaviconUri=");
        sbA0k.append(this.A01);
        sbA0k.append(", attachmentFbId=");
        return AnonymousClass001.A0a(this.A06, sbA0k);
    }
}
