package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* loaded from: classes8.dex */
public final class KM9 implements InterfaceC44170KsE {
    public int A00;
    public ImagineGeneratedMedia A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KM9) {
                KM9 km9 = (KM9) obj;
                if (!C24750yX.areEqual(this.A01, km9.A01) || this.A00 != km9.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GeneratedVisible(image=");
        AbstractC36440HSv.A1F(sbA0k, this.A01);
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
