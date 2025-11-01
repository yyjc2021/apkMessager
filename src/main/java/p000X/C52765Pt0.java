package p000X;

/* renamed from: X.Pt0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52765Pt0 {
    public Integer A00;
    public boolean A01;
    public boolean A02;

    public String toString() {
        String str;
        Boolean boolValueOf = Boolean.valueOf(this.A02);
        Boolean boolValueOf2 = Boolean.valueOf(this.A01);
        Boolean boolA0g = C18N.A0g();
        switch (this.A00.intValue()) {
            case 1:
                str = "NOT_PROCESSED_FILE";
                break;
            case 2:
                str = "PROCESSED_FILE_AUTO";
                break;
            case 3:
                str = "PROCESSED_FILE_ON_DEMAND";
                break;
            default:
                str = "NOT_INCLUDED";
                break;
        }
        return String.format("DeliveryMode [mPreviewIncluded=%s mNativeViewSizeIncluded=%s mPreviewFileIncluded=%s mFullSizeFileOption=%s]", boolValueOf, boolValueOf2, boolA0g, str);
    }
}
