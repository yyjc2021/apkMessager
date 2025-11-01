package p000X;

import android.content.Context;
import com.google.common.base.Supplier;

/* loaded from: classes7.dex */
public final class FG2 extends M2m {
    public C1Ae A00;
    public Supplier A01;

    @Override // android.preference.ListPreference, android.preference.DialogPreference
    public void onDialogClosed(boolean z) {
        super.onDialogClosed(z);
        if (z) {
            Context context = getContext();
            C24750yX.A0C(context);
            C41804Jnv c41804Jnv = new C41804Jnv(context, 5);
            c41804Jnv.A0A("App will now restart to allow changes to take place.");
            c41804Jnv.A08(GU1.A00, "RESTART APP");
            c41804Jnv.A0C(false);
            c41804Jnv.A01();
        }
    }
}
