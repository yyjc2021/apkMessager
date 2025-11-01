package p000X;

import android.content.Context;
import com.facebook.graphql.calls.GraphQlCallInput;

/* renamed from: X.JkS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41612JkS {
    public Context A00;
    public C4JT A01;
    public AnonymousClass473 A02;

    public static C36447HTf A00(GraphQlCallInput graphQlCallInput, GraphQlCallInput graphQlCallInput2, GraphQlCallInput graphQlCallInput3, C42462K8m c42462K8m, C41612JkS c41612JkS) {
        graphQlCallInput.A06(graphQlCallInput2, "input_field");
        graphQlCallInput3.A06(graphQlCallInput, "task_context");
        c42462K8m.A01.A01(graphQlCallInput3, "params");
        C99824lL c99824lLA00 = C42462K8m.A00(c42462K8m);
        c99824lLA00.setMaxToleratedCacheAgeMs(0L);
        c99824lLA00.setFreshCacheAgeMs(0L);
        c99824lLA00.setOverrideRequestURL(EnumC84823wx.A03);
        return new C36447HTf(AbstractC41827JoK.A02(c41612JkS.A01, c99824lLA00), 13);
    }

    public static final String A01(Integer num) {
        switch (num.intValue()) {
            case 3:
                return "CHAT_SECTIONED_PROMPTS";
            case 4:
                return "Meta AI Poll";
            default:
                return "Meta AI";
        }
    }
}
