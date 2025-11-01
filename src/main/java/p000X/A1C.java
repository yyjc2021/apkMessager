package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.inject.FbInjector;

/* loaded from: classes5.dex */
public final class A1C {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public A1C() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        C24750yX.A0C(contextA00);
        this.A06 = C273318u.A01(contextA00, 65552);
        this.A03 = C273318u.A01(contextA00, 67056);
        this.A02 = C273518x.A00(49204);
        this.A01 = AbstractC165607oQ.A0O();
        this.A04 = AbstractC165607oQ.A0M();
        this.A05 = C273318u.A01(contextA00, 67054);
    }

    public static final PendingIntent A00(A1C a1c, Enum r6, String str) {
        String strA01 = ((C104894vt) C273418w.A0D(a1c.A02)).A01(str);
        C24750yX.A0C(strA01);
        Intent intentA08 = AnonymousClass001.A08(strA01);
        C072409y c072409y = new C072409y();
        Context context = a1c.A00;
        c072409y.A0D(intentA08, context.getClassLoader());
        c072409y.A0A();
        c072409y.A08 = new C83953vD(C273418w.A06(a1c.A01), "SecurePendingIntent");
        if (r6 != null) {
            String strName = r6.name();
            Bundle bundleA0G = c072409y.A07;
            if (bundleA0G == null) {
                bundleA0G = C18N.A0G();
                c072409y.A07 = bundleA0G;
            }
            bundleA0G.putString("INCALL_NOTIFICATION_TYPE_KEY", strName);
        }
        return c072409y.A02(context, 0, 134217728);
    }
}
