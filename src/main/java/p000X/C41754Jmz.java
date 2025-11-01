package p000X;

import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* renamed from: X.Jmz */
/* loaded from: classes8.dex */
public final class C41754Jmz {
    public final ImagineError A00;
    public final ImagineGeneratedMedia A01;
    public final Integer A02;
    public final String A03;

    public C41754Jmz(ImagineError imagineError, ImagineGeneratedMedia imagineGeneratedMedia, Integer num, String str) {
        C24750yX.A0G(num, 1);
        this.A02 = num;
        this.A01 = imagineGeneratedMedia;
        this.A03 = str;
        this.A00 = imagineError;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41754Jmz) {
                C41754Jmz c41754Jmz = (C41754Jmz) obj;
                if (this.A02 != c41754Jmz.A02 || !C24750yX.areEqual(this.A01, c41754Jmz.A01) || !C24750yX.areEqual(this.A03, c41754Jmz.A03) || !C24750yX.areEqual(this.A00, c41754Jmz.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 0:
                str = "LOADING";
                break;
            case 1:
                str = "SUCCESS";
                break;
            default:
                str = "FAILED";
                break;
        }
        return (((((AbstractC22353AkE.A04(str, iIntValue) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineGeneratedImageWithStatus(imageStatus=");
        switch (this.A02.intValue()) {
            case 0:
                str = "LOADING";
                break;
            case 1:
                str = "SUCCESS";
                break;
            default:
                str = "FAILED";
                break;
        }
        sbA0k.append(str);
        sbA0k.append(", image=");
        sbA0k.append(this.A01);
        sbA0k.append(", prompt=");
        sbA0k.append(this.A03);
        sbA0k.append(", imagineError=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C41754Jmz() {
        this(null, null, C0RG.A00, null);
    }
}
