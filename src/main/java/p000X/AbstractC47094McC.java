package p000X;

import android.content.Context;
import com.facebook.base.activity.FbPreferenceActivity;

/* renamed from: X.McC */
/* loaded from: classes9.dex */
public abstract class AbstractC47094McC {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C0X0 A00(Context context) {
        if (context == 0) {
            return null;
        }
        if (context instanceof InterfaceC879547v) {
            return ((InterfaceC879547v) context).BH4();
        }
        if (context instanceof FbPreferenceActivity) {
            return ((FbPreferenceActivity) context).A0E();
        }
        InterfaceC879547v interfaceC879547v = (InterfaceC879547v) AnonymousClass039.A00(context, InterfaceC879547v.class);
        if (interfaceC879547v != null) {
            return interfaceC879547v.BH4();
        }
        FbPreferenceActivity fbPreferenceActivity = (FbPreferenceActivity) AnonymousClass039.A00(context, FbPreferenceActivity.class);
        if (fbPreferenceActivity != null) {
            return fbPreferenceActivity.A0E();
        }
        return null;
    }
}
