package p000X;

import android.net.Uri;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JZr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40962JZr {
    public String A0A = null;
    public String A08 = null;
    public String A09 = null;
    public Uri A00 = null;
    public String A05 = null;
    public String A03 = null;
    public String A04 = null;
    public Integer A02 = null;
    public String A06 = null;
    public List A0B = null;
    public JAL A01 = null;
    public String A07 = null;

    public C40962JZr() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40962JZr) {
                C40962JZr c40962JZr = (C40962JZr) obj;
                if (!C24750yX.areEqual(this.A0A, c40962JZr.A0A) || !C24750yX.areEqual(this.A08, c40962JZr.A08) || !C24750yX.areEqual(this.A09, c40962JZr.A09) || !C24750yX.areEqual(this.A00, c40962JZr.A00) || !C24750yX.areEqual(this.A05, c40962JZr.A05) || !C24750yX.areEqual(this.A03, c40962JZr.A03) || !C24750yX.areEqual(this.A04, c40962JZr.A04) || !C24750yX.areEqual(this.A02, c40962JZr.A02) || !C24750yX.areEqual(this.A06, c40962JZr.A06) || !C24750yX.areEqual(this.A0B, c40962JZr.A0B) || !C24750yX.areEqual(this.A01, c40962JZr.A01) || !C24750yX.areEqual(this.A07, c40962JZr.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((C18P.A05(this.A0A) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A04(this.A07);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiLookupPreviewParams(title=");
        sbA0k.append(this.A0A);
        sbA0k.append(", subtitle1=");
        sbA0k.append(this.A08);
        sbA0k.append(", subtitle2=");
        sbA0k.append(this.A09);
        sbA0k.append(AbstractC93724aA.A00(548));
        sbA0k.append(this.A00);
        sbA0k.append(", mediaId=");
        sbA0k.append(this.A05);
        sbA0k.append(", bodyContent=");
        sbA0k.append(this.A03);
        sbA0k.append(", contextToken=");
        sbA0k.append(this.A04);
        sbA0k.append(", contextTokenType=");
        sbA0k.append(this.A02);
        sbA0k.append(", responseId=");
        sbA0k.append(this.A06);
        sbA0k.append(", sources=");
        sbA0k.append(this.A0B);
        sbA0k.append(", attributionQuery=");
        sbA0k.append(this.A01);
        sbA0k.append(", searchEngineName=");
        return AbstractC22360AkL.A0t(this.A07, sbA0k);
    }
}
