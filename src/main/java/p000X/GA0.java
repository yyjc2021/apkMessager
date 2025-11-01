package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;

/* loaded from: classes7.dex */
public final class GA0 {
    public final Context A00;
    public final Resources A01;
    public final InterfaceC17960lN A02;

    public GA0() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = C18N.A0F(contextA00);
        this.A02 = C18P.A0P();
    }

    public final String A00(long j) {
        if (j <= 0) {
            return null;
        }
        int iA07 = ((int) AbstractC93734aB.A07(this.A02.now() - j)) / 60;
        int i = iA07 / 60;
        int i2 = i / 24;
        if (iA07 < 60) {
            return AbstractC22360AkL.A0r(this.A01, iA07, R.plurals._name_removed__res_0x7f1200d8);
        }
        if (i < 24) {
            return AbstractC22360AkL.A0r(this.A01, i, R.plurals._name_removed__res_0x7f1200d7);
        }
        Resources resources = this.A01;
        return i2 < 7 ? AbstractC22360AkL.A0r(resources, i2, R.plurals._name_removed__res_0x7f1200d6) : resources.getString(2132029809);
    }
}
