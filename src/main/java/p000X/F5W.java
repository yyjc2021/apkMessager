package p000X;

import android.os.Bundle;
import com.crossapp.graphql.facebook.enums.stringdefs.GraphQLThreadConnectivityStatusSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F5W extends AbstractC35722Gzq {
    public static final String[] A06 = {"UNSET_OR_UNRECOGNIZED_ENUM_VALUE", "UNCONNECTED", "IMPLICIT_OR_TWO_WAY_MESSAGING"};
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;

    public static String A00(C35796H2m c35796H2m) {
        if (c35796H2m.threadConnectivityStatus == null) {
            return "UNCONNECTED";
        }
        try {
            int size = GraphQLThreadConnectivityStatusSet.A00.size() + 1;
            String[] strArr = A06;
            if (size == 3) {
                return strArr[C1TD.A00(c35796H2m.threadConnectivityStatus.longValue() + 1)];
            }
            C18960nH.A0G("DeltaThreadConnectivityStatusUpdateHandler", "Sizes of GraphQLThreadConnectivityStatusSet and GRAPHQL_THREAD_CONNECTIVITY_STATUS are out of sync. Please fix it by adding missing thread connectivity status in GRAPHQL_THREAD_CONNECTIVITY_STATUS array");
            return "UNCONNECTED";
        } catch (IllegalArgumentException e) {
            C18960nH.A0M("DeltaThreadConnectivityStatusUpdateHandler", "Unable to convert value <%d> to connectivity status", e, c35796H2m.threadConnectivityStatus);
            return "UNCONNECTED";
        }
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "extra_updated_thread_summary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A01, threadSummaryA0o);
            AbstractC35722Gzq.A0V(this.A04, threadSummaryA0o);
        }
    }
}
