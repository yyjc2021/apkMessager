package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.4VF */
/* loaded from: classes3.dex */
public final class C4VF {
    public final Context A00 = FbInjector.A00();
    public final C273418w A01 = C273518x.A00(65727);

    public static final boolean A00(Intent intent, C4VF c4vf, boolean z) {
        String string;
        C92884Wz c92884Wz = new C92884Wz(c4vf, 1);
        C061604x c061604x = new C061604x();
        c061604x.A01 = AbstractC061404v.A00();
        c061604x.A04(ECE.A00(z ? 118 : 115));
        C061704y c061704yA00 = c061604x.A00();
        Context context = c4vf.A00;
        if (c061704yA00.A04(context, intent, c92884Wz)) {
            return true;
        }
        C0H5 c0h5A00 = AbstractC07730Ca.A00(context, intent);
        if (c0h5A00 == null || (string = c0h5A00.toString()) == null) {
            string = StrictModeDI.empty;
        }
        C273418w.A06(c4vf.A01).DBI("CallIntentHandlerPermissionChecker", AbstractC10760Rg.A0Z("Killing intent without valid domain: ", string));
        return false;
    }
}
