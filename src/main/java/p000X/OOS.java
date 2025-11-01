package p000X;

import com.fbpay.w3c.security.SecurityProviderEphemeral;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OOS extends C0RQ implements Function0 {
    public static final OOS A00 = new OOS();

    public OOS() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C46768MPa c46768MPa;
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Enumeration<String> enumerationAliases = C48460N6a.A00().aliases();
            C24750yX.A0C(enumerationAliases);
            C09R c09r = new C09R(C09O.A05(OQ3.A00, C09O.A06(C09O.A0A(OQ2.A00, C09O.A05(OQ1.A00, C0K9.A0C(new C12530aF(enumerationAliases)))))));
            while (c09r.hasNext()) {
                C48460N6a.A00().deleteEntry(AbstractC10760Rg.A0W("W3C_PAYMENT_ENCRYPTION_KEY_", AnonymousClass001.A07(c09r.next())));
            }
            Enumeration<String> enumerationAliases2 = C48460N6a.A00().aliases();
            C24750yX.A0C(enumerationAliases2);
            Iterator it = C0K9.A0C(new C12530aF(enumerationAliases2)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (C24750yX.areEqual(next, AbstractC10760Rg.A0W("W3C_PAYMENT_ENCRYPTION_KEY_", jCurrentTimeMillis))) {
                    if (next != null) {
                        throw new SecurityException(AbstractC10760Rg.A0W("Please throttle your call, not more than one key per millisecond. Timestamp:", jCurrentTimeMillis));
                    }
                }
            }
            SecurityProviderEphemeral securityProviderEphemeral = new SecurityProviderEphemeral(AbstractC10760Rg.A0W("W3C_PAYMENT_ENCRYPTION_KEY_", jCurrentTimeMillis), OQ0.A00, 2, true);
            c46768MPa = new C46768MPa();
            c46768MPa.A00 = securityProviderEphemeral;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return c46768MPa;
    }
}
