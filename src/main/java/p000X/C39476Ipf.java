package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ipf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39476Ipf extends AbstractC40106J0v {
    public List A00;

    public C39476Ipf(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39476Ipf) && C24750yX.areEqual(this.A00, ((C39476Ipf) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(generatedImages=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
