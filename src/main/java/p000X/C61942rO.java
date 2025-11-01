package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61942rO extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f126$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61942rO(int i, int i2, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f126$t = i2;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f126$t != 0) {
            return Boolean.valueOf(!C24750yX.areEqual(this.A02, ((C37381jQ) ((C36651i7) this.A03).A02.A00.get()).A07((C32471a2) this.A01, this.A00)));
        }
        C1W0 c1w0 = (C1W0) this.A02;
        C61642qt c61642qt = (C61642qt) this.A01;
        if (!C24750yX.areEqual(c1w0.A0A, c61642qt.A04) || !C24750yX.areEqual(c1w0.A08, c61642qt.A02) || !C24750yX.areEqual(c1w0.A09, c61642qt.A03) || !C24750yX.areEqual(c1w0.A0B, c61642qt.A06)) {
            c1w0.A08 = (Boolean) c61642qt.A02;
            c1w0.A0A = (Boolean) c61642qt.A04;
            c1w0.A09 = (Boolean) c61642qt.A03;
            c1w0.A0B = (Boolean) c61642qt.A06;
            int i = c1w0.A03;
            if (i <= 5) {
                c1w0.A03 = i + 1;
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) this.A03;
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerAnnotate(729356106, this.A00, AbstractC10760Rg.A0V("network_prop_change_", c1w0.A03), MessagingConnectionBlackoutLogger.A04(messagingConnectionBlackoutLogger.A04.A04));
            }
        }
        return C0Es.A00;
    }
}
