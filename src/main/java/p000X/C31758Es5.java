package p000X;

import com.facebook.messaging.inbox.tab.fbtoolbarbutton.gating.FbToolBarButtonBadgingGating$XUniverseExperiment$Companion;
import kotlinx.serialization.Serializable;

@Serializable
/* renamed from: X.Es5, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31758Es5 extends C0JW {
    public static final FbToolBarButtonBadgingGating$XUniverseExperiment$Companion Companion = new FbToolBarButtonBadgingGating$XUniverseExperiment$Companion();
    public Boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31758Es5) && C24750yX.areEqual(this.A00, ((C31758Es5) obj).A00));
    }

    public int hashCode() {
        Boolean bool = this.A00;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("XUniverseExperiment(enabled=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
