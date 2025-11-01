package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;

/* renamed from: X.0FL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0FL extends C0UI {
    @Override // p000X.C0V8
    public C0QS A0D() {
        return C0QS.EXTERNAL;
    }

    @Override // p000X.C0V8
    public boolean A0K() {
        return false;
    }

    @Override // p000X.C0UI
    public boolean A0M(Context context, ComponentInfo componentInfo) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        ApplicationInfo applicationInfo2 = componentInfo.applicationInfo;
        if (applicationInfo != null && applicationInfo2 != null) {
            try {
                return !C0DR.A04(context, applicationInfo.uid, applicationInfo2.uid);
            } catch (SecurityException e) {
                this.A01.CqP("ExternalIntentScope", AbstractC10760Rg.A0Z("Unexpected exception in verifying signature for: ", ((PackageItemInfo) componentInfo).packageName), e);
                return !A0H();
            }
        }
        AnonymousClass119 anonymousClass119 = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Null app info, current app: ");
        sbA0k.append(applicationInfo);
        anonymousClass119.CqP("ExternalIntentScope", AnonymousClass001.A0Z(applicationInfo2, ", target app: ", sbA0k), null);
        return false;
    }
}
