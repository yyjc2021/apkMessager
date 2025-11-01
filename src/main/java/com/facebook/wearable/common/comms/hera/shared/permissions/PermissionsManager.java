package com.facebook.wearable.common.comms.hera.shared.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.res.Resources;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC08530Ft;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36434HSp;
import p000X.AbstractC44809L6o;
import p000X.AbstractC460220k;
import p000X.AnonymousClass001;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C51q;
import p000X.C6F3;
import p000X.ECJ;
import p000X.InterfaceC44533KyF;

/* loaded from: classes7.dex */
public final class PermissionsManager {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(PermissionsManager.class, "activityRuntimePermissionsManagerProvider", "getActivityRuntimePermissionsManagerProvider()Lcom/facebook/runtimepermissions/ActivityRuntimePermissionsManagerProvider;")};
    public final C273418w activityRuntimePermissionsManagerProvider$delegate = C273318u.A00(135);

    private final C186188pa getActivityRuntimePermissionsManagerProvider() {
        return (C186188pa) C273418w.A0D(this.activityRuntimePermissionsManagerProvider$delegate);
    }

    private final String[] getBTCPermissions() {
        int i;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = Build.VERSION.SDK_INT;
        if (29 <= i2) {
            if (i2 >= 31) {
                i = i2 < 10001 ? 266 : 93;
            }
            arrayListA0t.add(AbstractC36434HSp.A00(i));
            if (i2 == 34) {
                arrayListA0t.add("android.permission.FOREGROUND_SERVICE_CONNECTED_DEVICE");
            }
        }
        return C18O.A1b(arrayListA0t, 0);
    }

    private final boolean hasPermission(Context context, String str) {
        return AbstractC08530Ft.A00(context, str) == 0;
    }

    public final void maybeRequestRequiredPermission(FbUserSession fbUserSession, Context context, Function0 function0, final Function0 function02, final Function0 function03, final Function0 function04) throws Resources.NotFoundException {
        C24750yX.A0H(context, 1, function0);
        AbstractC22361AkM.A0y(3, function02, function03, function04);
        String[] bTCPermissions = getBTCPermissions();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (String str : bTCPermissions) {
            if (!hasPermission(context, str)) {
                arrayListA0t.add(str);
            }
        }
        if (arrayListA0t.isEmpty()) {
            function0.invoke();
            return;
        }
        Activity activityA00 = AbstractC460220k.A00(context);
        C24750yX.A0K(activityA00, AbstractC44809L6o.A00(482));
        C51q c51qA0C = getActivityRuntimePermissionsManagerProvider().A0C(activityA00);
        String strA11 = AbstractC22359AkK.A11(context.getResources(), C18N.A0t(context.getApplicationContext(), ((PackageItemInfo) context.getApplicationContext().getApplicationInfo()).labelRes), R.string._name_removed__res_0x7f1401b7);
        C6F3 c6f3 = new C6F3();
        c6f3.A03 = strA11;
        c51qA0C.AHe(ECJ.A0V(context.getResources(), c6f3, R.string._name_removed__res_0x7f1401b6, 3, true), new InterfaceC44533KyF() { // from class: com.facebook.wearable.common.comms.hera.shared.permissions.PermissionsManager.maybeRequestRequiredPermission.1
            @Override // p000X.InterfaceC44533KyF
            public void onPermissionsCheckCanceled() {
                function04.invoke();
            }

            @Override // p000X.InterfaceC44533KyF
            public void onPermissionsGranted() {
                function02.invoke();
            }

            @Override // p000X.InterfaceC44533KyF
            public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
                function03.invoke();
            }
        }, C18N.A1b(arrayListA0t, 0));
    }
}
