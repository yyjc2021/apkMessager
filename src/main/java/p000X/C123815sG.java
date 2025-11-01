package p000X;

import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.tigon.TigonErrorException;

/* renamed from: X.5sG */
/* loaded from: classes4.dex */
public final class C123815sG extends TigonErrorException {
    public final boolean isEnhancedWithDetails;
    public final Summary summary;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:19:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C123815sG(TigonErrorException tigonErrorException, Summary summary) {
        String strQueryName;
        boolean zA1W = AbstractC93744aC.A1W(tigonErrorException);
        String strA02 = C85993zQ.A02(tigonErrorException.tigonError, "");
        if (summary == null) {
            strQueryName = "Unknown";
        } else {
            GraphQLQuery graphQLQuery = summary.query;
            strQueryName = graphQLQuery != null ? graphQLQuery.queryName() : "";
            if (strQueryName == null) {
            }
        }
        super(AbstractC10760Rg.A0k(strA02, ", queryName=", strQueryName), tigonErrorException.tigonError);
        this.summary = summary;
        this.isEnhancedWithDetails = zA1W;
    }
}
