package com.facebook.graphql.error;

import com.facebook.graphservice.interfaces.Summary;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import java.io.IOException;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public class GraphServicesException extends IOException {
    public final GraphQLError mError;
    public String mErrorMsg;
    public final Summary mSummary;
    public final TigonError mTigonError;

    public GraphServicesException(TigonError tigonError, Summary summary) {
        super("GraphServicesError ( empty )");
        this.mTigonError = tigonError;
        this.mSummary = summary;
        this.mError = toGraphQLError();
        this.mErrorMsg = toMessageString();
    }

    private GraphQLError toGraphQLError() {
        String str;
        Summary summary = this.mSummary;
        if (summary == null || (str = summary.summary) == null || str.isEmpty()) {
            return null;
        }
        int i = summary.apiErrorCode;
        int i2 = summary.code;
        String str2 = summary.debugInfo;
        return new GraphQLError(null, str, summary.description, summary.fbRequestId, str2, null, i2, i, 0L, summary.isSilent, summary.isTransient, summary.requiresReauth);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String toMessageString() {
        String strA02;
        Summary summary;
        String string;
        StringBuilder sb;
        TigonError tigonError = this.mTigonError;
        if (tigonError != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("TigonError(error=");
            AnonymousClass001.A1H(sbA0k, tigonError.category);
            sbA0k.append(AbstractC36434HSp.A00(155));
            TigonError tigonError2 = this.mTigonError;
            sbA0k.append(tigonError2.errorDomain);
            sbA0k.append(", domainErrorCode=");
            sbA0k.append(tigonError2.domainErrorCode);
            String str = tigonError2.analyticsDetail;
            if (str != null && !str.isEmpty()) {
                sbA0k.append(", analyticsDetail=\"");
                sbA0k.append(str);
                sbA0k.append("\"");
            }
            strA02 = ")";
            sb = sbA0k;
        } else {
            GraphQLError graphQLError = this.mError;
            if (graphQLError == null) {
                Summary summary2 = this.mSummary;
                summary = summary2;
                if (summary2 != null) {
                    string = summary.toString();
                    if (string != null) {
                        return string;
                    }
                }
                return "GraphServicesError (empty)";
            }
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("[code] ");
            sbA0k2.append(graphQLError.A00());
            sbA0k2.append(" [message]: ");
            sbA0k2.append(graphQLError.A03());
            sbA0k2.append(" [extra]: ");
            strA02 = graphQLError.A02();
            sb = sbA0k2;
        }
        sb.append(strA02);
        summary = sb;
        string = summary.toString();
        if (string != null) {
            return "GraphServicesError (empty)";
        }
    }

    public GraphQLError getGraphQLError() {
        return this.mError;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.mErrorMsg;
    }

    public Summary getSummary() {
        return this.mSummary;
    }

    public TigonError getTigonError() {
        return this.mTigonError;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GraphServicesException(TigonErrorException tigonErrorException, Summary summary) {
        TigonError tigonError;
        if (tigonErrorException == null) {
            tigonError = null;
        } else {
            tigonError = tigonErrorException.tigonError;
        }
        this(tigonError, summary);
    }
}
