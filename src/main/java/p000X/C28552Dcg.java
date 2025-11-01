package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Dcg */
/* loaded from: classes6.dex */
public final class C28552Dcg implements E70 {
    public String A00 = null;
    public String A01 = null;
    public String A02 = null;
    public String A05 = null;
    public String A03 = null;
    public String A04 = null;

    public C28552Dcg() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C28552Dcg) {
                C28552Dcg c28552Dcg = (C28552Dcg) obj;
                if (!C24750yX.areEqual(this.A00, c28552Dcg.A00) || !C24750yX.areEqual(this.A01, c28552Dcg.A01) || !C24750yX.areEqual(this.A02, c28552Dcg.A02) || !C24750yX.areEqual(this.A05, c28552Dcg.A05) || !C24750yX.areEqual(this.A03, c28552Dcg.A03) || !C24750yX.areEqual(this.A04, c28552Dcg.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((C18P.A05(this.A00) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIImagineUIState(imageUri=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC36434HSp.A00(13));
        sbA0k.append(this.A01);
        sbA0k.append(", prompt=");
        sbA0k.append(this.A02);
        sbA0k.append(", temporaryHandle=");
        sbA0k.append(this.A05);
        sbA0k.append(", requestId=");
        sbA0k.append(this.A03);
        sbA0k.append(", responseId=");
        return AbstractC22360AkL.A0t(this.A04, sbA0k);
    }
}
