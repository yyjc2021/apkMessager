package p000X;

import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.proxygen.TraceFieldType;
import java.util.List;

/* renamed from: X.N5x, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48457N5x {
    public static final Throwable A00(C5RU c5ru) {
        String str = c5ru.A02;
        if (str == null) {
            str = "Unknown error";
        }
        Object obj = c5ru.A01;
        if (obj == null) {
            obj = "Unknown error code";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass000.A00(172));
        sbA0k.append(str);
        return new Throwable(AnonymousClass001.A0Z(obj, " Error code: ", sbA0k));
    }

    public static final void A01(GraphQLResult graphQLResult, String str, int i) {
        List<GraphQLError> list;
        if (graphQLResult == null || (list = graphQLResult.A04) == null) {
            return;
        }
        for (GraphQLError graphQLError : list) {
            C24750yX.A0F(graphQLError);
            InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl(C18M.A00(448), i);
            interfaceC09250JqACl.A8c("surface", str);
            interfaceC09250JqACl.A8a(TraceFieldType.ErrorCode, graphQLError.A00());
            interfaceC09250JqACl.A8c("error_message", graphQLError.A03());
            interfaceC09250JqACl.A8c(AbstractC165597oP.A00(523), graphQLError.severity);
            interfaceC09250JqACl.A8c("error_summary", graphQLError.summary);
            interfaceC09250JqACl.A8c("error_debug_info", graphQLError.debugInfo);
            interfaceC09250JqACl.A8c("error_user_title", graphQLError.A03());
            interfaceC09250JqACl.A8c("error_user_message", graphQLError.mErrorUserTitle);
            interfaceC09250JqACl.report();
        }
    }
}
