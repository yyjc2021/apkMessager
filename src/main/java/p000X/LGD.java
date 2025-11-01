package p000X;

import android.os.Parcelable;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.http.protocol.ApiErrorResult;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes9.dex */
public final class LGD extends C79183m8 {
    public final GraphQLError error;
    public final Summary summary;

    /* JADX WARN: Illegal instructions before constructor call */
    public LGD(GraphQLError graphQLError, Summary summary) {
        int i = graphQLError.code;
        String str = graphQLError.description;
        String str2 = graphQLError.debugInfo;
        ImmutableMap<String, String> immutableMap = graphQLError.sentryBlockUserInfo;
        String str3 = graphQLError.severity;
        long j = graphQLError.helpCenterId;
        super(new GraphQLError(immutableMap, graphQLError.summary, str, graphQLError.fbRequestId, str2, str3, i, -1, j, graphQLError.isSilent, false, false));
        this.error = graphQLError;
        this.summary = summary;
    }

    @Override // p000X.C79183m8
    /* renamed from: A00 */
    public /* bridge */ /* synthetic */ ApiErrorResult AnZ() {
        return this.error;
    }

    @Override // p000X.C79183m8, p000X.InterfaceC75633dN
    public /* bridge */ /* synthetic */ Parcelable AnZ() {
        return this.error;
    }
}
