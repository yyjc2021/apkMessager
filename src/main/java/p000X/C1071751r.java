package p000X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.dextricks.DexStore;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.runtimepermissions.RuntimePermissionsNeverAskAgainDialogFragment;
import java.util.ArrayList;

/* renamed from: X.51r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1071751r {
    public final /* synthetic */ C51q A00;

    public C1071751r(C51q c51q) {
        this.A00 = c51q;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(int i, String[] strArr, int[] iArr) {
        String[] strArr2;
        String[] strArrA0A;
        String[] strArrA03;
        RequestPermissionsConfig requestPermissionsConfig;
        int i2;
        int length;
        C36559HYm c36559HYm;
        int i3;
        C51q c51q = this.A00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        boolean z = true;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320064522305505L) && strArr.length == 0) {
            z = false;
        }
        Activity activity = c51q.A00;
        if ((activity instanceof FbFragmentActivity) && z) {
            C07Y c07yA2i = ((FbFragmentActivity) activity).A2i();
            if (c07yA2i == null) {
                C0OO.A00(c07yA2i);
                throw C0RU.createAndThrow();
            }
            c07yA2i.A0j(null);
        }
        if (i == 0) {
            int length2 = strArr.length;
            int length3 = iArr.length;
            if (length2 != length3) {
                C18960nH.A0P("ActivityRuntimePermissionsManager", "Mismatch of array lengths between permissions (%d) and grantResults (%d)", AnonymousClass001.A1a(Integer.valueOf(length2), length3));
            } else {
                for (int i4 = 0; i4 < length2; i4++) {
                    ((C36559HYm) c51q.A06.get()).A00(activity, iArr[i4] == 0 ? "PRIMARY" : "SECONDARY", "SYSTEM", strArr[i4]);
                }
            }
            for (int i5 = 0; i5 < length2; i5++) {
                String str = strArr[i5];
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342163073735933920L) || (((L77) c51q.A07.get()).A07(str) && i5 < length3 && (iArr[i5] == 0 || activity.shouldShowRequestPermissionRationale(str)))) {
                    L77 l77 = (L77) c51q.A07.get();
                    C48c c48cA0V = C18P.A0V(l77.A02);
                    c48cA0V.putBoolean(C18N.A0S(l77.A03, str), true);
                    c48cA0V.commit();
                }
            }
            if (length3 >= 1) {
                int i6 = 0;
                while (iArr[i6] == 0) {
                    i6++;
                    if (i6 >= length3) {
                        c51q.A02.onPermissionsGranted();
                        break;
                    }
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (String str2 : strArr) {
                    if (((L77) c51q.A07.get()).A08(str2)) {
                        arrayListA0t.add(str2);
                    }
                }
                strArr2 = (String[]) arrayListA0t.toArray(new String[arrayListA0t.size()]);
                strArrA0A = ((L77) c51q.A07.get()).A0A(activity, strArr);
                strArrA03 = C51q.A03(c51q, strArr);
                requestPermissionsConfig = c51q.A01;
                i2 = requestPermissionsConfig.A00;
                if ((i2 != 2 || i2 == 3 || i2 == 1) && (length = strArrA03.length) > 0 && c51q.A04) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putStringArray("permissions_never_ask_again", strArrA03);
                    bundleA0G.putParcelable(DexStore.CONFIG_FILENAME, requestPermissionsConfig);
                    RuntimePermissionsNeverAskAgainDialogFragment runtimePermissionsNeverAskAgainDialogFragment = new RuntimePermissionsNeverAskAgainDialogFragment();
                    runtimePermissionsNeverAskAgainDialogFragment.setArguments(bundleA0G);
                    runtimePermissionsNeverAskAgainDialogFragment.A05 = new C49801Nze(c51q, strArrA03, strArr2, strArrA0A);
                    c51q.A03 = runtimePermissionsNeverAskAgainDialogFragment;
                    c36559HYm = (C36559HYm) c51q.A06.get();
                    i3 = 0;
                    do {
                        c36559HYm.A00(activity, "IMPRESSION", "NEVER_ASK_AGAIN", strArrA03[i3]);
                        i3++;
                    } while (i3 < length);
                    runtimePermissionsNeverAskAgainDialogFragment.A0x(((FragmentActivity) activity).BH4(), null);
                } else if (!c51q.A04) {
                    boolean z2 = strArrA03.length > 0;
                    c51q.A04 = z2;
                    c51q.A02.onPermissionsNotGranted(strArrA0A, strArrA03);
                }
            } else {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                while (i < length2) {
                }
                strArr2 = (String[]) arrayListA0t2.toArray(new String[arrayListA0t2.size()]);
                strArrA0A = ((L77) c51q.A07.get()).A0A(activity, strArr);
                strArrA03 = C51q.A03(c51q, strArr);
                requestPermissionsConfig = c51q.A01;
                i2 = requestPermissionsConfig.A00;
                if (i2 != 2) {
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putStringArray("permissions_never_ask_again", strArrA03);
                    bundleA0G2.putParcelable(DexStore.CONFIG_FILENAME, requestPermissionsConfig);
                    RuntimePermissionsNeverAskAgainDialogFragment runtimePermissionsNeverAskAgainDialogFragment2 = new RuntimePermissionsNeverAskAgainDialogFragment();
                    runtimePermissionsNeverAskAgainDialogFragment2.setArguments(bundleA0G2);
                    runtimePermissionsNeverAskAgainDialogFragment2.A05 = new C49801Nze(c51q, strArrA03, strArr2, strArrA0A);
                    c51q.A03 = runtimePermissionsNeverAskAgainDialogFragment2;
                    c36559HYm = (C36559HYm) c51q.A06.get();
                    i3 = 0;
                    do {
                        c36559HYm.A00(activity, "IMPRESSION", "NEVER_ASK_AGAIN", strArrA03[i3]);
                        i3++;
                    } while (i3 < length);
                    runtimePermissionsNeverAskAgainDialogFragment2.A0x(((FragmentActivity) activity).BH4(), null);
                } else {
                    Bundle bundleA0G22 = C18N.A0G();
                    bundleA0G22.putStringArray("permissions_never_ask_again", strArrA03);
                    bundleA0G22.putParcelable(DexStore.CONFIG_FILENAME, requestPermissionsConfig);
                    RuntimePermissionsNeverAskAgainDialogFragment runtimePermissionsNeverAskAgainDialogFragment22 = new RuntimePermissionsNeverAskAgainDialogFragment();
                    runtimePermissionsNeverAskAgainDialogFragment22.setArguments(bundleA0G22);
                    runtimePermissionsNeverAskAgainDialogFragment22.A05 = new C49801Nze(c51q, strArrA03, strArr2, strArrA0A);
                    c51q.A03 = runtimePermissionsNeverAskAgainDialogFragment22;
                    c36559HYm = (C36559HYm) c51q.A06.get();
                    i3 = 0;
                    do {
                        c36559HYm.A00(activity, "IMPRESSION", "NEVER_ASK_AGAIN", strArrA03[i3]);
                        i3++;
                    } while (i3 < length);
                    runtimePermissionsNeverAskAgainDialogFragment22.A0x(((FragmentActivity) activity).BH4(), null);
                }
            }
        }
        C51q.A01(c51q, strArr);
    }
}
