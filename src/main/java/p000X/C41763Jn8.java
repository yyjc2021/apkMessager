package p000X;

import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* renamed from: X.Jn8 */
/* loaded from: classes8.dex */
public final class C41763Jn8 {
    public final InterfaceC44181KsP A00;
    public final ImagineError A01;
    public final ImagineGeneratedMedia A02;
    public final ImagineGeneratedMedia A03;
    public final String A04;
    public final boolean A05;

    public C41763Jn8() {
        this(C42852KNx.A00, null, null, null, null, false);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41763Jn8) {
                C41763Jn8 c41763Jn8 = (C41763Jn8) obj;
                if (!C24750yX.areEqual(this.A02, c41763Jn8.A02) || this.A05 != c41763Jn8.A05 || !C24750yX.areEqual(this.A04, c41763Jn8.A04) || !C24750yX.areEqual(this.A03, c41763Jn8.A03) || !C24750yX.areEqual(this.A01, c41763Jn8.A01) || !C24750yX.areEqual(this.A00, c41763Jn8.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, (((((AbstractC56782gY.A01(AnonymousClass001.A00(this.A02) * 31, this.A05) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A01)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EditHistoryNode(media=");
        sbA0k.append(this.A02);
        sbA0k.append(", isEdited=");
        sbA0k.append(this.A05);
        sbA0k.append(", editPrompt=");
        sbA0k.append(this.A04);
        sbA0k.append(", parentMedia=");
        sbA0k.append(this.A03);
        sbA0k.append(", generationError=");
        sbA0k.append(this.A01);
        sbA0k.append(", editCanvasApiResponse=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C41763Jn8(InterfaceC44181KsP interfaceC44181KsP, ImagineError imagineError, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, String str, boolean z) {
        this.A02 = imagineGeneratedMedia;
        this.A05 = z;
        this.A04 = str;
        this.A03 = imagineGeneratedMedia2;
        this.A01 = imagineError;
        this.A00 = interfaceC44181KsP;
    }
}
