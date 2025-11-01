package p000X;

import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* renamed from: X.Jn7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41762Jn7 {
    public final ImagineError A00;
    public final ImagineGeneratedMedia A01;
    public final ImagineGeneratedMedia A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    public C41762Jn7() {
        this(null, null, null, null, false, false);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41762Jn7) {
                C41762Jn7 c41762Jn7 = (C41762Jn7) obj;
                if (!C24750yX.areEqual(this.A01, c41762Jn7.A01) || this.A04 != c41762Jn7.A04 || this.A05 != c41762Jn7.A05 || !C24750yX.areEqual(this.A03, c41762Jn7.A03) || !C24750yX.areEqual(this.A02, c41762Jn7.A02) || !C24750yX.areEqual(this.A00, c41762Jn7.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass001.A00(this.A01) * 31, this.A04), this.A05) + C18P.A05(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EditHistoryNode(media=");
        sbA0k.append(this.A01);
        sbA0k.append(", isEdited=");
        sbA0k.append(this.A04);
        sbA0k.append(", isRegenerated=");
        sbA0k.append(this.A05);
        sbA0k.append(", editPrompt=");
        sbA0k.append(this.A03);
        sbA0k.append(", parentMedia=");
        sbA0k.append(this.A02);
        sbA0k.append(", generationError=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C41762Jn7(ImagineError imagineError, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, String str, boolean z, boolean z2) {
        this.A01 = imagineGeneratedMedia;
        this.A04 = z;
        this.A05 = z2;
        this.A03 = str;
        this.A02 = imagineGeneratedMedia2;
        this.A00 = imagineError;
    }
}
