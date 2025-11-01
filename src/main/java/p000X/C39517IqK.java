package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* renamed from: X.IqK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39517IqK extends AbstractC40110J0z {
    public ImagineGeneratedMedia A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39517IqK) && C24750yX.areEqual(this.A00, ((C39517IqK) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaMore(selectedMedia=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
