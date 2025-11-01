package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cyx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27631Cyx {
    public CZI A00 = null;
    public List A01 = null;

    public C27631Cyx() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27631Cyx) {
                C27631Cyx c27631Cyx = (C27631Cyx) obj;
                if (!C24750yX.areEqual(this.A00, c27631Cyx.A00) || !C24750yX.areEqual(this.A01, c27631Cyx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIVoiceSettings(selectedVoice=");
        sbA0k.append(this.A00);
        sbA0k.append(", voiceOptions=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
