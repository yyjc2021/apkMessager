package p000X;

import com.facebook.multiusermqtt.utils.ClientSubscriptionCollector;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Set;

/* renamed from: X.Tux, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59667Tux implements Runnable {
    public static final String __redex_internal_original_name = "ClientSubscriptionCollector$1";
    public final /* synthetic */ TB3 A00;
    public final /* synthetic */ ClientSubscriptionCollector A01;

    public RunnableC59667Tux(TB3 tb3, ClientSubscriptionCollector clientSubscriptionCollector) {
        this.A01 = clientSubscriptionCollector;
        this.A00 = tb3;
    }

    @Override // java.lang.Runnable
    public void run() {
        ClientSubscriptionCollector clientSubscriptionCollector = this.A01;
        TB3 tb3 = this.A00;
        Set set = clientSubscriptionCollector.A04;
        Set set2 = clientSubscriptionCollector.A05;
        C57161ShR c57161ShR = tb3.A00;
        c57161ShR.A00.execute(new RunnableC59697Tvj(c57161ShR, ImmutableList.copyOf((Collection) set), ImmutableList.copyOf((Collection) set2)));
    }
}
