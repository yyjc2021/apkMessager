package p000X;

import android.net.Uri;

/* renamed from: X.JAn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40344JAn {
    public Uri A00;
    public Float A01;
    public Float A02;
    public Integer A03;
    public Integer A04;
    public Long A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40344JAn) {
                C40344JAn c40344JAn = (C40344JAn) obj;
                if (!C24750yX.areEqual(this.A06, c40344JAn.A06) || !C24750yX.areEqual(this.A07, c40344JAn.A07) || !C24750yX.areEqual(this.A00, c40344JAn.A00) || !C24750yX.areEqual(this.A03, c40344JAn.A03) || !C24750yX.areEqual(this.A04, c40344JAn.A04) || !C24750yX.areEqual(this.A05, c40344JAn.A05) || !C24750yX.areEqual(this.A01, c40344JAn.A01) || !C24750yX.areEqual(this.A02, c40344JAn.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((AbstractC93734aB.A03(this.A06) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Latex(callerContext=");
        sbA0k.append(this.A06);
        sbA0k.append(", latexPlainTextExpression=");
        sbA0k.append(this.A07);
        sbA0k.append(", latexImageUri=");
        sbA0k.append(this.A00);
        sbA0k.append(", latexImageHeight=");
        sbA0k.append(this.A03);
        sbA0k.append(", latexImageWidth=");
        sbA0k.append(this.A04);
        sbA0k.append(", imageId=");
        sbA0k.append(this.A05);
        sbA0k.append(", fontHeight=");
        sbA0k.append(this.A01);
        sbA0k.append(", padding=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
