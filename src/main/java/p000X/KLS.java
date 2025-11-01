package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KLS implements E70 {
    public List A00;
    public Function1 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KLS) {
                KLS kls = (KLS) obj;
                if (!C24750yX.areEqual(this.A00, kls.A00) || !C24750yX.areEqual(this.A01, kls.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIReelsUIState(reelsData=");
        sbA0k.append(this.A00);
        sbA0k.append(", onReelClicked=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
