package p000X;

import android.app.PendingIntent;
import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.5fE */
/* loaded from: classes4.dex */
public final class C117245fE {
    public PendingIntent A00;
    public InterfaceC76673fl A01;
    public final Context A02;
    public final C0M4 A06;
    public final C0M4 A04 = new C271918d((InterfaceC76673fl) null, 132856);
    public final C0M4 A05 = new C271818c(65727);
    public final C0M4 A03 = new C271818c(49204);

    public C117245fE(C45U c45u) {
        this.A02 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A06 = new C271818c(131236);
        this.A01 = c45u.BBz();
    }

    public static void A00(C117245fE c117245fE, Integer num) {
        Integer num2;
        long jA0B;
        long jA0B2;
        InterfaceC90164Io interfaceC90164IoA00;
        long j;
        C072409y c072409y = new C072409y();
        c072409y.A0A = ((C104894vt) c117245fE.A03.get()).A01("FOREGROUND_LOCATION_LISTENER_INTENT_ACTION");
        c072409y.A09();
        c072409y.A08();
        c117245fE.A00 = c072409y.A02(c117245fE.A02, 0, 134217728);
        try {
            C41593Jk9 c41593Jk9 = (C41593Jk9) AbstractC272018e.A09(c117245fE.A01, 82532);
            if (num.intValue() != 1) {
                num2 = C0RG.A0N;
                jA0B = C18N.A0B(C41593Jk9.A00(c41593Jk9), 36594564473096507L);
                jA0B2 = C18N.A0B(C41593Jk9.A00(c41593Jk9), 36594564473227581L);
                interfaceC90164IoA00 = C41593Jk9.A00(c41593Jk9);
                j = 36594564473162044L;
            } else {
                num2 = C0RG.A0C;
                jA0B = C18N.A0B(C41593Jk9.A00(c41593Jk9), 36594564471720242L);
                jA0B2 = C18N.A0B(C41593Jk9.A00(c41593Jk9), 36594564471851316L);
                interfaceC90164IoA00 = C41593Jk9.A00(c41593Jk9);
                j = 36594564471785779L;
            }
            float fA0B = C18N.A0B(interfaceC90164IoA00, j);
            C46855MTa c46855MTa = new C46855MTa();
            Preconditions.checkNotNull(num2);
            Preconditions.checkArgument(C18O.A1S((jA0B > jA0B2 ? 1 : (jA0B == jA0B2 ? 0 : -1))));
            Preconditions.checkArgument(C18O.A1T((jA0B > 0L ? 1 : (jA0B == 0L ? 0 : -1))));
            Preconditions.checkArgument(C18O.A1T((jA0B2 > 0L ? 1 : (jA0B2 == 0L ? 0 : -1))));
            Preconditions.checkArgument(C18O.A1S((fA0B > 0.0f ? 1 : (fA0B == 0.0f ? 0 : -1))));
            c46855MTa.A03 = num2;
            c46855MTa.A01 = jA0B;
            c46855MTa.A02 = jA0B2;
            c46855MTa.A00 = fA0B;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((InterfaceC44514Kxw) c117245fE.A04.get()).DCJ(c117245fE.A00, c46855MTa);
        } catch (MM8 e) {
            C18N.A0I(c117245fE.A05).softReport("live_location_start_sharing", e);
        }
    }

    public boolean A01() {
        C112915Rb c112915RbA02 = ((C99214kJ) this.A06.get()).A02(C0RG.A0C, false);
        if (c112915RbA02.A03.contains("gps")) {
            return true;
        }
        int iIntValue = c112915RbA02.A01.intValue();
        C18960nH.A0E("BackgroundLocationManager", iIntValue != 2 ? iIntValue != 0 ? "LIVE_LOCATION_ERROR" : "PERMISSION_DENIED" : "LOCATION_DISABLED");
        return false;
    }
}
