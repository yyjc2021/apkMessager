package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class D5S {
    public final CQE A00;
    public final List A01;

    public D5S(CQE cqe, List list) {
        C24750yX.A0G(list, 2);
        this.A00 = cqe;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof D5S) {
                D5S d5s = (D5S) obj;
                if (!C24750yX.areEqual(this.A00, d5s.A00) || !C24750yX.areEqual(this.A01, d5s.A01)) {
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
        sbA0k.append("MetaAiConversationStartersResult(state=");
        sbA0k.append(this.A00);
        sbA0k.append(", content=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public D5S() {
        this(C25879CHz.A00, C17700kr.A00);
    }
}
