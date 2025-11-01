package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* loaded from: classes8.dex */
public final class KMF implements InterfaceC44170KsE {
    public int A00;
    public ImagineGeneratedMedia A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KMF) {
                KMF kmf = (KMF) obj;
                if (!C24750yX.areEqual(this.A01, kmf.A01) || this.A02 != kmf.A02 || this.A00 != kmf.A00 || this.A03 != kmf.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AbstractC56782gY.A01(C18N.A06(this.A01), this.A02) + this.A00) * 31, this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Select(selectedImage=");
        sbA0k.append(this.A01);
        sbA0k.append(", isEdited=");
        sbA0k.append(this.A02);
        sbA0k.append(", itemIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", isRegenerated=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
