package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* loaded from: classes8.dex */
public final class KM6 implements InterfaceC44170KsE {
    public ImagineGeneratedMedia A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KM6) && C24750yX.areEqual(this.A00, ((KM6) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("More(selectedImage=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
