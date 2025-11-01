package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;

/* loaded from: classes7.dex */
public final class FDZ extends C10E {
    public final C10E A00;
    public final /* synthetic */ C34809Gfg A01;

    public FDZ(C34809Gfg c34809Gfg, C10E c10e) {
        this.A01 = c34809Gfg;
        this.A00 = c10e;
    }

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        Intent intentA00 = C34809Gfg.A00(intent, this.A01);
        if (intentA00 == null) {
            return false;
        }
        return this.A00.A0A(activity, intentA00, i);
    }

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        Intent intentA00 = C34809Gfg.A00(intent, this.A01);
        if (intentA00 == null) {
            return false;
        }
        return this.A00.A0B(context, intentA00);
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        Intent intentA00 = C34809Gfg.A00(intent, this.A01);
        if (intentA00 == null) {
            return false;
        }
        return this.A00.A0D(intentA00, fragment, i);
    }
}
