package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* renamed from: X.IrF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39565IrF extends J15 {
    public final ImagineGeneratedMedia A00;

    public C39565IrF(ImagineGeneratedMedia imagineGeneratedMedia) {
        C24750yX.A0G(imagineGeneratedMedia, 1);
        this.A00 = imagineGeneratedMedia;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39565IrF) && C24750yX.areEqual(this.A00, ((C39565IrF) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(generatedImage=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
