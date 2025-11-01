package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JYb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40922JYb {
    public List A00;

    public C40922JYb() {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        this.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C40922JYb) && C24750yX.areEqual(this.A00, ((C40922JYb) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WriteWithAIFetchPromptSuggestionsResponse(result=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
