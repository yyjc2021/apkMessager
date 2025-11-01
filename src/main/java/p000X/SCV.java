package p000X;

import com.facebook.graphql.model.GraphQLStory;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Objects;

/* loaded from: classes11.dex */
public final class SCV extends BaseModelWithTree implements U84, InterfaceC39431ne {
    public Object A00;

    public SCV(int i, int[] iArr) {
        super(i, iArr);
        this.A00 = null;
    }

    public static SCM A00() {
        SCM scm = new SCM(null, -1101815724);
        scm.A00 = null;
        return scm;
    }

    public static String A01(SCV scv) {
        String strA0T = scv.A0T(-1384375507);
        return (strA0T == null && A02(scv) && (strA0T = scv.A0T(-1384375507)) == null && (scv.A0W() instanceof GraphQLStory)) ? scv.A0T(1662174270) : strA0T;
    }

    public static boolean A02(Object obj) {
        return (obj instanceof SCV) && ((TreeJNI) obj).mTypeTag == -1618873356;
    }

    public InterfaceC60183UCn A0W() {
        InterfaceC60183UCn interfaceC60183UCn = (InterfaceC60183UCn) A0Q(3386882);
        if (interfaceC60183UCn != null) {
            return interfaceC60183UCn;
        }
        C02M.A05("inflateFeedUnit", -173674998);
        try {
            AbstractC57471So2.A00(this);
            AbstractC58293T8e.A01.incrementAndGet();
            C02M.A00(1981835174);
            A0U(3386882, null);
            AbstractC58293T8e.A00.incrementAndGet();
            return null;
        } catch (Throwable th) {
            C02M.A00(1007485491);
            throw th;
        }
    }

    @Override // p000X.U84
    public C59558TsN B7z() {
        C59558TsN c59558TsN = (C59558TsN) this.A00;
        if (c59558TsN != null) {
            return c59558TsN;
        }
        C59558TsN c59558TsN2 = new C59558TsN();
        this.A00 = c59558TsN2;
        return c59558TsN2;
    }

    @Override // com.facebook.graphservice.tree.TreeJNI
    public boolean equals(Object obj) {
        if (-1618873356 != this.mTypeTag) {
            return super.equals(obj);
        }
        if (A02(obj)) {
            return Objects.equal(A01(this), A01((SCV) obj));
        }
        return false;
    }

    @Override // com.facebook.graphql.modelutil.BaseModel, p000X.HTY, com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public final String getTypeName() {
        switch (this.mTypeTag) {
            case -1904141351:
                return "PaginatedPeopleYouMayKnowFeedUnitUsersEdge";
            case -1618873356:
                return "FeedUnitEdge";
            case -1101815724:
                return "Image";
            case -1069722697:
                return "Photo";
            default:
                return super.getTypeName();
        }
    }

    @Override // com.facebook.graphservice.tree.TreeJNI
    public int hashCode() {
        if (-1618873356 != this.mTypeTag) {
            return super.hashCode();
        }
        String strA01 = A01(this);
        if (strA01 == null) {
            return 0;
        }
        return strA01.hashCode();
    }
}
