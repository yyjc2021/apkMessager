package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;
import java.util.List;

/* renamed from: X.ATq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21618ATq implements Runnable {
    public static final String __redex_internal_original_name = "CoplayImplementation$showNewPlayerJoinGameNotification$1";
    public final /* synthetic */ CoplayImplementation A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ List A02;

    public RunnableC21618ATq(CoplayImplementation coplayImplementation, String str, List list) {
        this.A00 = coplayImplementation;
        this.A01 = str;
        this.A02 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoplayImplementation coplayImplementation = this.A00;
        C8KB c8kb = ((AbstractC199529br) coplayImplementation).A00;
        if (c8kb != null) {
            c8kb.A03(new C194939Hi(null, null, null, EnumC45771zl.SIZE_32, null, null, C9Z8.A0F, AbstractC165627oS.A14(coplayImplementation.A00, this.A01, 2132020997), null, this.A02, 0, 0, 3000L, false));
        }
        C27792D4l c27792D4lA03 = ((C22539AnJ) C273418w.A0D(coplayImplementation.A02)).A03(coplayImplementation.A01);
        c27792D4lA03.A00 = CO3.A07;
        c27792D4lA03.A01();
    }
}
