package p000X;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.view.Window;
import com.facebook.common.dextricks.Constants;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.runtimepermissions.RuntimePermissionsNeverAskAgainDialogFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class A4V {
    public static final String[] A05 = {"android.permission.RECORD_AUDIO"};
    public static final String[] A06 = {"android.permission.RECORD_AUDIO", "android.permission.CAMERA"};
    public Context A00;
    public Context A01;
    public C273418w A02;
    public C51q A03;
    public C0K4 A04;

    public static final void A00(Activity activity, A4V a4v, InterfaceC44533KyF interfaceC44533KyF, String str, String str2, String[] strArr, boolean z, boolean z2) {
        EnumC78313kS enumC78313kS;
        DialogC37024HhJ dialogC37024HhJ;
        C51q c51q = a4v.A03;
        RuntimePermissionsNeverAskAgainDialogFragment runtimePermissionsNeverAskAgainDialogFragment = c51q.A03;
        if (runtimePermissionsNeverAskAgainDialogFragment == null || (dialogC37024HhJ = runtimePermissionsNeverAskAgainDialogFragment.A01) == null || !dialogC37024HhJ.isShowing()) {
            int i = z2 ? 0 : 2;
            for (String str3 : strArr) {
                if (C24750yX.areEqual(str3, "android.permission.RECORD_AUDIO")) {
                    enumC78313kS = EnumC78313kS.A0V;
                } else if (C24750yX.areEqual(str3, "android.permission.CAMERA")) {
                    enumC78313kS = EnumC78313kS.A0U;
                }
                AbstractC78323kT.A00(enumC78313kS, null, null, null, null);
            }
            if (!a4v.A03.BRi(strArr) && ((KeyguardManager) C273418w.A0D(a4v.A02)).isDeviceLocked()) {
                Window window = activity.getWindow();
                if (window == null) {
                    throw AnonymousClass001.A0O();
                }
                window.clearFlags(Constants.LOAD_RESULT_WITH_VDEX_ODEX);
                window.addFlags(4194304);
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (String str4 : strArr) {
                if (!c51q.BRh(str4)) {
                    arrayListA0t.add(str4);
                }
            }
            C42659KGd c42659KGd = new C42659KGd(2, interfaceC44533KyF, a4v, arrayListA0t);
            C6F3 c6f3 = new C6F3();
            c6f3.A03 = str;
            c6f3.A00(str2);
            c6f3.A00 = Integer.valueOf(i);
            c6f3.A05 = z;
            c6f3.A04 = false;
            c51q.AHe(new RequestPermissionsConfig(c6f3), c42659KGd, strArr);
        }
    }

    public static final void A01(List list, boolean z) {
        EnumC78313kS enumC78313kS;
        for (Object obj : list) {
            if (C24750yX.areEqual(obj, "android.permission.RECORD_AUDIO")) {
                enumC78313kS = z ? EnumC78313kS.A0S : EnumC78313kS.A0M;
            } else if (C24750yX.areEqual(obj, "android.permission.CAMERA")) {
                enumC78313kS = z ? EnumC78313kS.A0R : EnumC78313kS.A0L;
            }
            AbstractC78323kT.A00(enumC78313kS, null, null, null, null);
        }
    }
}
