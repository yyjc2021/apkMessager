package p000X;

import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.2Xy */
/* loaded from: classes2.dex */
public final class C52982Xy {
    public static final boolean A00(ThreadSummary threadSummary) {
        ThreadConnectivityData threadConnectivityData = threadSummary.A0u;
        EnumC28011By enumC28011By = threadSummary.A0c;
        return enumC28011By != null && enumC28011By == EnumC28011By.A0M && threadConnectivityData != null && "UNCONNECTED".equals(threadConnectivityData.A00()) && C24750yX.areEqual(String.valueOf(threadSummary.A0i.A05), threadConnectivityData.A03);
    }
}
