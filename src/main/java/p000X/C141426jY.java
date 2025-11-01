package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.6jY */
/* loaded from: classes4.dex */
public final class C141426jY {
    public final Context A00;
    public final C273418w A01;

    public C141426jY() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = C273518x.A00(16710);
    }

    public final C114015Wm A00(S2B s2b, S2B s2b2, MigColorScheme migColorScheme) throws Resources.NotFoundException {
        C24750yX.A0G(migColorScheme, 3);
        int i = AbstractC93944aY.A00;
        String string = this.A00.getResources().getString(2132034149);
        C24750yX.A0C(string);
        C141436jZ c141436jZ = new C141436jZ(string);
        c141436jZ.A06 = migColorScheme;
        c141436jZ.A04 = s2b;
        c141436jZ.A05 = s2b2;
        c141436jZ.A00 = ((C45761zk) this.A01.A00.get()).A05(EnumC34131dQ.A4U, EnumC45771zl.SIZE_32);
        c141436jZ.A08 = "settings_button";
        c141436jZ.A07 = "settings_button";
        return new C114015Wm(c141436jZ);
    }
}
