package p000X;

import com.meta.metaai.imagine.model.ImagineSource;

/* renamed from: X.Irr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39601Irr extends J1B {
    public ImagineSource A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39601Irr) && this.A00 == ((C39601Irr) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineFeedbackSurface(imagineSurface=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
