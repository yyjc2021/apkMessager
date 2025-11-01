package p000X;

import com.meta.metaai.imagine.service.model.ImagineSuggestion;

/* renamed from: X.IqH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39514IqH extends AbstractC40110J0z {
    public ImagineSuggestion A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39514IqH) && C24750yX.areEqual(this.A00, ((C39514IqH) obj).A00));
    }

    public int hashCode() {
        ImagineSuggestion imagineSuggestion = this.A00;
        if (imagineSuggestion == null) {
            return 0;
        }
        return imagineSuggestion.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CameraRoll(imagineSuggestion=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
