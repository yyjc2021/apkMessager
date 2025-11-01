package p000X;

import com.meta.metaai.imagine.service.model.ImagineError;

/* renamed from: X.IrE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39564IrE extends J15 {
    public final ImagineError A00;

    public C39564IrE(ImagineError imagineError) {
        C24750yX.A0G(imagineError, 1);
        this.A00 = imagineError;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39564IrE) && C24750yX.areEqual(this.A00, ((C39564IrE) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AnonymousClass001.A0a(this.A00, AbstractC36440HSv.A0j());
    }
}
