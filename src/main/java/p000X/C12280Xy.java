package p000X;

import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;

/* renamed from: X.0Xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12280Xy extends C0UI {
    public C061504w A00;

    @Override // p000X.C0V8
    public C0QS A0D() {
        return C0QS.THIRD_PARTY;
    }

    @Override // p000X.C0V8
    public boolean A0K() {
        return false;
    }

    @Override // p000X.C0UI
    public boolean A0M(Context context, ComponentInfo componentInfo) {
        if (componentInfo.applicationInfo == null) {
            this.A01.CqP("ThirdPartyIntentScope", "Null application info.", null);
            return false;
        }
        try {
            return !C061504w.A01(context, C0H5.A00(context, r0.uid), this.A00);
        } catch (SecurityException e) {
            this.A01.CqP("ThirdPartyIntentScope", AbstractC10760Rg.A0Z("Unexpected exception in checking trusted app for ", ((PackageItemInfo) componentInfo).packageName), e);
            return !A0H();
        }
    }
}
