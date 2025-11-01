package p000X;

import com.facebook.messaging.analytics.ttrc.surface.notification.event.OnNotification;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1sa */
/* loaded from: classes2.dex */
public final class C41941sa {
    public static final List A06 = AbstractC16250gj.A1H(1, 95, Integer.valueOf(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS));
    public OnNotification A00;
    public final C273418w A01;
    public final ConcurrentHashMap A02 = new ConcurrentHashMap(C05A.A0E());
    public final ConcurrentHashMap A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public C41941sa() {
        Integer num = C0RG.A01;
        this.A05 = AnonymousClass016.A00(num, C41951sb.A00);
        this.A03 = new ConcurrentHashMap();
        this.A01 = C273518x.A00(65663);
        this.A04 = AnonymousClass016.A00(num, C41971sd.A00);
    }
}
