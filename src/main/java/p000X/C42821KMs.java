package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* renamed from: X.KMs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42821KMs implements InterfaceC44173KsH {
    public ImagineGeneratedMedia A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42821KMs) && C24750yX.areEqual(this.A00, ((C42821KMs) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PositiveFeedbackClicked(media=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
