package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JYv */
/* loaded from: classes8.dex */
public final class C40941JYv {
    public J1J A00;
    public List A01;

    public C40941JYv() {
        C39691ItJ c39691ItJ = C39691ItJ.A00;
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 2);
        this.A00 = c39691ItJ;
        this.A01 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40941JYv) {
                C40941JYv c40941JYv = (C40941JYv) obj;
                if (!C24750yX.areEqual(this.A00, c40941JYv.A00) || !C24750yX.areEqual(this.A01, c40941JYv.A01)) {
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
        sbA0k.append("MetaAiBizAgentAttachmentResult(state=");
        sbA0k.append(this.A00);
        sbA0k.append(", content=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
