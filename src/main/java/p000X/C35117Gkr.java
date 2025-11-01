package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import java.lang.ref.WeakReference;

/* renamed from: X.Gkr */
/* loaded from: classes7.dex */
public final class C35117Gkr implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        Bundle bundleA0G = C18N.A0G();
        EW6 ew6 = new EW6();
        bundleA0G.putParcelable("arg_page_about_params", parcelable);
        ew6.setArguments(bundleA0G);
        return ew6;
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A0L;
    }

    @Override // p000X.InterfaceC164217lm
    public /* synthetic */ C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        return null;
    }
}
