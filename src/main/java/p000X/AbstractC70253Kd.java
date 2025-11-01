package p000X;

import android.net.Uri;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.http.protocol.ApiErrorResult;

/* renamed from: X.3Kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70253Kd {
    public static final Uri A00;

    static {
        Uri uriA04 = C0C4.A04("https://www.facebook.com/help/116393198446749");
        C24750yX.A0C(uriA04);
        A00 = uriA04;
    }

    public static final boolean A00(ApiErrorResult apiErrorResult) {
        C24750yX.A0G(apiErrorResult, 0);
        return (apiErrorResult instanceof GraphQLError ? ((GraphQLError) apiErrorResult).apiErrorCode : apiErrorResult.A00()) == 368;
    }
}
