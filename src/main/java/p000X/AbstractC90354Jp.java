package p000X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.ImmutableSet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4Jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC90354Jp extends C43751w7 {
    public static final ImmutableSet A05 = ImmutableSet.A03(Integer.valueOf(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH), 4096);
    public View A00;
    public InterfaceC88554As A01;
    public ScheduledExecutorService A02;
    public ScheduledFuture A03;
    public final Runnable A04;

    public AbstractC90354Jp(RecyclerView recyclerView, ScheduledExecutorService scheduledExecutorService) {
        super(recyclerView);
        this.A04 = new Runnable() { // from class: X.1xk
            public static final String __redex_internal_original_name = "UpdatableRecyclerViewAccessibilityDelegate$1";

            @Override // java.lang.Runnable
            public void run() {
                AbstractC90354Jp abstractC90354Jp = this.A00;
                ImmutableSet immutableSet = AbstractC90354Jp.A05;
                ScheduledFuture scheduledFuture = abstractC90354Jp.A03;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                String strA0e = abstractC90354Jp.A0e();
                View view = abstractC90354Jp.A00;
                if (view != null) {
                    AbstractC49542Gf.A07(view, strA0e);
                }
                abstractC90354Jp.A01.clear();
            }
        };
        this.A02 = scheduledExecutorService;
        this.A01 = A0d();
    }

    @Override // p000X.C0U5
    public void A0S(View view, int i) {
        if (A0g(i)) {
            return;
        }
        super.A0S(view, i);
    }

    @Override // p000X.C0U5
    public void A0V(View view, AccessibilityEvent accessibilityEvent) {
        if (A0g(accessibilityEvent.getEventType())) {
            return;
        }
        super.A0V(view, accessibilityEvent);
    }

    public long A0c() {
        return 1500L;
    }

    public abstract InterfaceC88554As A0d();

    public abstract String A0e();

    public void A0f(Object obj) {
        if (A0h(obj)) {
            InterfaceC88554As interfaceC88554As = this.A01;
            interfaceC88554As.add(obj);
            if (interfaceC88554As.isEmpty()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.A03;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.A03 = this.A02.schedule(this.A04, A0c(), TimeUnit.MILLISECONDS);
        }
    }

    public boolean A0g(int i) {
        return A05.contains(Integer.valueOf(i)) && !this.A01.isEmpty();
    }

    public abstract boolean A0h(Object obj);
}
