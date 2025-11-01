package p000X;

import android.content.res.Resources;
import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* renamed from: X.28d */
/* loaded from: classes2.dex */
public final class C477228d {
    public final C273418w A00 = C273518x.A00(65574);

    public final C477428f A00(StaticUnitConfig staticUnitConfig, EnumC37081iu enumC37081iu) throws Resources.NotFoundException {
        Integer num;
        C24750yX.A0G(staticUnitConfig, 0);
        int iOrdinal = enumC37081iu.ordinal();
        String string = "";
        if (iOrdinal == 2) {
            num = C0RG.A0C;
        } else if (iOrdinal == 1) {
            num = C0RG.A00;
        } else {
            if (iOrdinal != 0) {
                return null;
            }
            num = C0RG.A01;
            string = ((Resources) C273418w.A0D(this.A00)).getString(2132023820);
            C24750yX.A0C(string);
        }
        return new C477428f(staticUnitConfig, num, string);
    }
}
