package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* renamed from: X.KMu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42823KMu implements InterfaceC44173KsH {
    public ImagineGeneratedMedia A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42823KMu) && C24750yX.areEqual(this.A00, ((C42823KMu) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SaveImageClicked(media=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
