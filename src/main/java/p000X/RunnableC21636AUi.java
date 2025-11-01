package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;

/* renamed from: X.AUi */
/* loaded from: classes5.dex */
public final class RunnableC21636AUi implements Runnable {
    public static final String __redex_internal_original_name = "CoplayImplementation$coplayPlayerSharedStateListener$1$onGenericNotificationRequested$1";
    public final /* synthetic */ C209299xJ A00;
    public final /* synthetic */ CoplayImplementation A01;
    public final /* synthetic */ Long A02;
    public final /* synthetic */ String A03;

    public RunnableC21636AUi(C209299xJ c209299xJ, CoplayImplementation coplayImplementation, Long l, String str) {
        this.A01 = coplayImplementation;
        this.A02 = l;
        this.A03 = str;
        this.A00 = c209299xJ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8KB c8kb = ((AbstractC199529br) this.A01).A00;
        if (c8kb != null) {
            C9Z8 c9z8 = C9Z8.A0E;
            Long l = this.A02;
            long jLongValue = l != null ? l.longValue() : 3000L;
            c8kb.A03(new C194939Hi(null, null, null, EnumC45771zl.SIZE_32, this.A00, null, c9z8, this.A03, null, C17700kr.A00, 0, 0, jLongValue, false));
        }
    }
}
