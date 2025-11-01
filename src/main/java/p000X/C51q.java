package p000X;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.dextricks.DexStore;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.runtimepermissions.RuntimePermissionsNeverAskAgainDialogFragment;
import com.facebook.runtimepermissions.RuntimePermissionsRationaleDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.51q */
/* loaded from: classes4.dex */
public final class C51q implements InterfaceC165107nL {
    public Activity A00;
    public RequestPermissionsConfig A01;
    public InterfaceC44533KyF A02;
    public RuntimePermissionsNeverAskAgainDialogFragment A03;
    public boolean A04;
    public final C0M4 A07 = new C271818c(65777);
    public final C0M4 A08 = new C271818c(164052);
    public final C0M4 A06 = new C271818c(114755);
    public C1071751r A05 = new C1071751r(this);

    public C51q(Activity activity) {
        this.A00 = activity;
    }

    public static void A00(C51q c51q, String str, String[] strArr) {
        C36559HYm c36559HYm = (C36559HYm) c51q.A06.get();
        Activity activity = c51q.A00;
        for (String str2 : strArr) {
            c36559HYm.A00(activity, str, "NEVER_ASK_AGAIN", str2);
        }
    }

    public static void A01(C51q c51q, String[] strArr) {
        for (String str : strArr) {
            if ("android.permission.READ_EXTERNAL_STORAGE".equals(str) && ((L77) c51q.A07.get()).A08("android.permission.READ_EXTERNAL_STORAGE")) {
                ((AbstractC36448HTg) c51q.A08.get()).A04(new C49290NlQ());
                return;
            }
        }
    }

    public static void A02(C51q c51q, String[] strArr) {
        StringLocaleUtil.A00("Unsupported API Level: minimum %d required but %d found", 23, Integer.valueOf(Build.VERSION.SDK_INT));
        String[] strArrA04 = A04(c51q, strArr);
        if (strArrA04.length != 0) {
            c51q.A00.requestPermissions(strArrA04, 0);
        }
    }

    public static String[] A03(C51q c51q, String[] strArr) {
        L77 l77 = (L77) c51q.A07.get();
        Activity activity = c51q.A00;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        for (String str : strArr) {
            if (str.equals("android.permission.ACCESS_COARSE_LOCATION") && l77.A08(str)) {
                z = true;
            }
            if (str.equals("android.permission.ACCESS_FINE_LOCATION") && !l77.A08(str)) {
                z2 = true;
            }
            if (l77.A06(activity, str)) {
                arrayList.add(str);
            }
        }
        if (z && z2) {
            arrayList.remove("android.permission.ACCESS_FINE_LOCATION");
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String[] A04(C51q c51q, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!((L77) c51q.A07.get()).A08(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // p000X.InterfaceC165107nL
    public void AHd(InterfaceC44533KyF interfaceC44533KyF, String str) {
        AHe(InterfaceC165107nL.A00, interfaceC44533KyF, new String[]{str});
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0089 A[LOOP:1: B:125:0x0087->B:126:0x0089, LOOP_END] */
    @Override // p000X.InterfaceC165107nL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHe(RequestPermissionsConfig requestPermissionsConfig, InterfaceC44533KyF interfaceC44533KyF, String[] strArr) {
        int i;
        int i2;
        this.A01 = requestPermissionsConfig;
        this.A02 = interfaceC44533KyF;
        this.A04 = A03(this, strArr).length > 0;
        Activity activity = this.A00;
        if (activity instanceof FbFragmentActivity) {
            C1071751r c1071751r = this.A05;
            C07Y c07yA2i = ((FbFragmentActivity) activity).A2i();
            if (c07yA2i == null) {
                C0OO.A00(c07yA2i);
                throw C0RU.createAndThrow();
            }
            c07yA2i.A0j(c1071751r);
        }
        if (BRi(strArr)) {
            this.A02.onPermissionsGranted();
            return;
        }
        int i3 = this.A01.A00;
        if (i3 != 3) {
            if (i3 == 2) {
                for (String str : strArr) {
                    C0M4 c0m4 = this.A07;
                    if (!((L77) c0m4.get()).A08(str) && !((L77) c0m4.get()).A06(activity, str)) {
                        RequestPermissionsConfig requestPermissionsConfig2 = this.A01;
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putStringArray(AnonymousClass000.A00(143), strArr);
                        bundleA0G.putParcelable(DexStore.CONFIG_FILENAME, requestPermissionsConfig2);
                        RuntimePermissionsRationaleDialogFragment runtimePermissionsRationaleDialogFragment = new RuntimePermissionsRationaleDialogFragment();
                        runtimePermissionsRationaleDialogFragment.setArguments(bundleA0G);
                        runtimePermissionsRationaleDialogFragment.A01 = new JWH(this, strArr);
                        C36559HYm c36559HYm = (C36559HYm) this.A06.get();
                        while (i2 < i) {
                        }
                        runtimePermissionsRationaleDialogFragment.A0x(((FragmentActivity) activity).BH4(), null);
                        return;
                    }
                }
            }
            A02(this, strArr);
        }
        for (String str2 : strArr) {
            C0M4 c0m42 = this.A07;
            if (!((L77) c0m42.get()).A08(str2) && !((L77) c0m42.get()).A05(activity, str2)) {
                RequestPermissionsConfig requestPermissionsConfig22 = this.A01;
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putStringArray(AnonymousClass000.A00(143), strArr);
                bundleA0G2.putParcelable(DexStore.CONFIG_FILENAME, requestPermissionsConfig22);
                RuntimePermissionsRationaleDialogFragment runtimePermissionsRationaleDialogFragment2 = new RuntimePermissionsRationaleDialogFragment();
                runtimePermissionsRationaleDialogFragment2.setArguments(bundleA0G2);
                runtimePermissionsRationaleDialogFragment2.A01 = new JWH(this, strArr);
                C36559HYm c36559HYm2 = (C36559HYm) this.A06.get();
                for (i2 = 0; i2 < i; i2++) {
                    c36559HYm2.A00(activity, "IMPRESSION", "RATIONALE", strArr[i2]);
                }
                runtimePermissionsRationaleDialogFragment2.A0x(((FragmentActivity) activity).BH4(), null);
                return;
            }
        }
        A02(this, strArr);
    }

    @Override // p000X.InterfaceC165107nL
    public void AHf(InterfaceC44533KyF interfaceC44533KyF, String[] strArr) {
        AHe(InterfaceC165107nL.A00, interfaceC44533KyF, strArr);
    }

    @Override // p000X.InterfaceC165107nL
    public boolean BRh(String str) {
        return ((L77) this.A07.get()).A08(str);
    }

    @Override // p000X.InterfaceC165107nL
    @NeverInline
    public boolean BRi(String[] strArr) {
        return ((L77) this.A07.get()).A09(strArr);
    }
}
