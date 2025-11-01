package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;
import java.util.concurrent.TimeUnit;

/* renamed from: X.6gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC140006gt extends C4D5 {
    void A7Q(String str, String str2, TimeUnit timeUnit, long j);

    void AD2(GraphQLResult graphQLResult, String str);

    void AD3(Summary summary, String str);

    void AD4(Summary summary, String str, long j, boolean z);

    @Override // p000X.C4D5
    void BlB(String str, boolean z);

    void BlD(GraphQLResult graphQLResult, String str);

    void BlE(Summary summary, String str, boolean z);

    void CiN(Summary summary, String str, long j, long j2, boolean z, boolean z2);
}
