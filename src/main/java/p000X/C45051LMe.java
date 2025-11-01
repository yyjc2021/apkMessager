package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.LMe */
/* loaded from: classes9.dex */
public final class C45051LMe extends MWH {
    public C101854pJ A00 = C101854pJ.A01;

    @NeverInline
    public C45051LMe() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return this.A00.equals(((C45051LMe) o).A00);
    }

    public int hashCode() {
        return C18N.A07(this.A00, 846803280);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failure {mOutputData=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }
}
