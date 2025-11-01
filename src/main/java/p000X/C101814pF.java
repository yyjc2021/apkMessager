package p000X;

import android.util.Log;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4pF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101814pF extends C79U {
    public C101814pF(Class cls, TimeUnit timeUnit, long j) {
        super(cls);
        C101824pG c101824pG = this.A00;
        long millis = timeUnit.toMillis(j);
        if (millis < 900000) {
            C101804pE.A01();
            Log.w(C101824pG.A0P, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        millis = millis < 900000 ? 900000L : millis;
        c101824pG.A06 = millis < 900000 ? 900000L : millis;
        if (millis < 300000) {
            C101804pE.A01();
            Log.w(C101824pG.A0P, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (millis > c101824pG.A06) {
            C101804pE.A01();
            Log.w(C101824pG.A0P, AbstractC10760Rg.A0W("Flex duration greater than interval duration; Changed to ", millis));
        }
        c101824pG.A04 = AbstractC066207a.A04(millis, 300000L, c101824pG.A06);
    }
}
