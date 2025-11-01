package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62052rZ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f137$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62052rZ(Object obj, Object obj2, String str, String str2, String str3, int i, int i2) {
        super(0);
        this.f137$t = i2;
        this.A02 = obj;
        this.A00 = i;
        this.A01 = obj2;
        this.A05 = str;
        this.A04 = str2;
        this.A03 = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f137$t != 0) {
            C1T1 c1t1 = (C1T1) this.A02;
            int i = this.A00;
            if (C1T1.A05(c1t1, i)) {
                C1T2 c1t2 = (C1T2) this.A01;
                if (c1t2.A00 <= 5) {
                    C1T1.A00(c1t1).markerAnnotate(729351308, i, AbstractC10760Rg.A0V("connect_reason_", c1t2.A00), this.A03);
                    String str = this.A05;
                    if (str != null) {
                        C1T1.A00(c1t1).markerAnnotate(729351308, i, AbstractC10760Rg.A0V("connect_change_source_", c1t2.A00), str);
                    }
                    String str2 = this.A04;
                    if (str2 != null) {
                        C1T1.A00(c1t1).markerAnnotate(729351308, i, AbstractC10760Rg.A0V("connect_change_reason_", c1t2.A00), str2);
                    }
                    if (i == 1) {
                        C1T1.A00(c1t1).markerAnnotate(729351308, i, AbstractC10760Rg.A0V("connect_hostname_", c1t2.A00), ((AbstractC63262tc) C273418w.A0D(c1t1.A04)).A01);
                    }
                    C1T1.A00(c1t1).markerPoint(729351308, i, AbstractC10760Rg.A0V("connecting_", c1t2.A00));
                }
            }
        } else {
            MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) this.A02;
            int i2 = this.A00;
            if (MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).isMarkerOn(729356106, i2)) {
                ((C1W0) this.A01).A00++;
            }
            Iterator it = messagingConnectionBlackoutLogger.A0I.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MessagingConnectionBlackoutLogger.A08(messagingConnectionBlackoutLogger, new C57052gz((C1W0) this.A01, messagingConnectionBlackoutLogger, this.A03, this.A05, this.A04, iIntValue, i2), iIntValue);
            }
        }
        return C0Es.A00;
    }
}
