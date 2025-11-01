package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;

/* renamed from: X.8wK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189528wK extends C0JW {
    public final C93O A00;
    public final Map A01;
    public final Set A02;

    @NeverInline
    public C189528wK(C93O c93o, Map map, Set set) {
        this.A00 = c93o;
        this.A02 = set;
        this.A01 = map;
    }

    @NeverInline
    public static C189528wK A00() {
        return new C189528wK(C93O.A02, C05A.A0E(), C18170lm.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189528wK) {
                C189528wK c189528wK = (C189528wK) obj;
                if (this.A00 != c189528wK.A00 || !C24750yX.areEqual(this.A02, c189528wK.A02) || !C24750yX.areEqual(this.A01, c189528wK.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, C18N.A06(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParticipantState(cameraState=");
        sbA0k.append(this.A00);
        sbA0k.append(", participantsWithHiddenVideo=");
        sbA0k.append(this.A02);
        sbA0k.append(", participantVideoSizes=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C189528wK() {
        this(C93O.A02, C05A.A0E(), C18170lm.A00);
    }
}
