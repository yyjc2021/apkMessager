package p000X;

import com.meta.metaai.imagine.service.model.ImagineError;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ipe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39475Ipe extends AbstractC40106J0v {
    public ImagineError A00;

    public C39475Ipe(ImagineError imagineError) {
        C24750yX.A0G(imagineError, 1);
        this.A00 = imagineError;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39475Ipe) && C24750yX.areEqual(this.A00, ((C39475Ipe) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AnonymousClass001.A0a(this.A00, AbstractC36440HSv.A0j());
    }
}
