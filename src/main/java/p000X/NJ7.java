package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import com.facebook.orca.R;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;

/* loaded from: classes9.dex */
public final class NJ7 {
    public static NJ7 A00;

    public static Intent A00(Context context, LGO lgo, C49946O5f c49946O5f, LG4 lg4, String str) {
        Bundle bundle = new Bundle();
        N4M.A01(bundle, c49946O5f);
        LGO.A04(bundle, lgo);
        Intent intent = new Intent(context, (Class<?>) MSGBloksActivity.class);
        intent.putExtras(bundle);
        intent.putExtra("foa_bottom_sheet_config", lg4.A00().A00());
        intent.putExtra("app_id", str);
        Bundle bundle2 = new Bundle();
        N4M.A01(bundle2, c49946O5f);
        intent.putExtra("app_data_config", bundle2);
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(Context context, final LGO lgo, final C49946O5f c49946O5f, final HTZ htz, final InterfaceC50496OVj interfaceC50496OVj, Integer num, String str, final int i, boolean z) {
        String strA05;
        Activity activityA00;
        int iIntValue;
        int iIntValue2;
        Integer num2;
        int i2;
        String strA052;
        C36687Hba.A03.A03(context);
        LG4 lg4A03 = c49946O5f.A07;
        if (lg4A03 == null) {
            lg4A03 = AbstractC44978LFp.A03();
        }
        String strA053 = htz == null ? "unspecified_screen_id" : LFN.A05(htz);
        Bundle bundleA0G = C18N.A0G();
        AbstractC48466N6g.A01(bundleA0G, c49946O5f, lg4A03.A00(), str, strA053);
        final MsgCdsBottomSheetFragment msgCdsBottomSheetFragmentA00 = AbstractC48466N6g.A00(bundleA0G, EnumC46564MFr.A02);
        Activity activityA002 = LBN.A00(context);
        if (!(activityA002 instanceof FragmentActivity)) {
            throw AnonymousClass001.A0P(C18M.A00(864));
        }
        final FragmentActivity fragmentActivity = (FragmentActivity) activityA002;
        EnumC44982LFw enumC44982LFw = lg4A03.A0G;
        if (enumC44982LFw == EnumC44982LFw.A0A) {
            C06I c06iA0p = AbstractC44812L6r.A0p();
            Intent intentA00 = A00(context, lgo, c49946O5f, lg4A03, str);
            intentA00.putExtra("target_fragment", 5);
            if (htz != null) {
                strA052 = LFN.A05(htz);
            } else {
                strA052 = c49946O5f.A0A;
                if (strA052 == null) {
                    strA052 = "unspecified_screen_id";
                }
            }
            intentA00.putExtra("screen_id", strA052);
            Integer numA00 = AbstractC47455MiP.A00(i);
            C24750yX.A0G(numA00, 1);
            intentA00.putExtra("initial_keyboard_mode", AbstractC48468N6i.A01(numA00));
            AbstractC22354AkF.A10(context, intentA00, c06iA0p);
            Activity activityA003 = LBN.A00(context);
            if (activityA003 != null) {
                activityA003.overridePendingTransition(R.anim._name_removed__res_0x7f01001a, R.anim._name_removed__res_0x7f01001a);
                return;
            }
            return;
        }
        if (enumC44982LFw != EnumC44982LFw.A06) {
            NP3.A06(msgCdsBottomSheetFragmentA00, fragmentActivity, lgo, c49946O5f.A04, c49946O5f, new LE7(interfaceC50496OVj, null, i), strA053);
            return;
        }
        LG4 lg4 = c49946O5f.A07;
        EnumC36980HgU enumC36980HgU = lg4 != null ? lg4.A00 : EnumC36980HgU.A02;
        InterfaceC875145m interfaceC875145m = c49946O5f.A02;
        if (interfaceC875145m != null) {
            interfaceC875145m.DA6(msgCdsBottomSheetFragmentA00, enumC36980HgU == EnumC36980HgU.A04 ? C0RG.A0u : C0RG.A0j, strA053);
            AnonymousClass001.A09().post(new Runnable() { // from class: X.OFt
                public static final String __redex_internal_original_name = "MsgFoABloksNavigation$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    Fragment fragment = msgCdsBottomSheetFragmentA00;
                    HTZ htz2 = htz;
                    int i3 = i;
                    InterfaceC50496OVj interfaceC50496OVj2 = interfaceC50496OVj;
                    LGO lgo2 = lgo;
                    C49946O5f c49946O5f2 = c49946O5f;
                    C09Z c09z = (C09Z) fragment;
                    String strA054 = htz2 == null ? "unspecified_screen_id" : LFN.A05(htz2);
                    LE7 le7 = new LE7(interfaceC50496OVj2, null, i3);
                    HYD hyd = c49946O5f2.A04;
                    C24750yX.A0I(fragmentActivity2, c09z);
                    RunnableC50183OFr runnableC50183OFr = new RunnableC50183OFr(c09z, fragmentActivity2, lgo2, hyd, c49946O5f2, le7, strA054);
                    Handler handlerA09 = AnonymousClass001.A09();
                    handlerA09.post(new RunnableC93134Xz(handlerA09, c09z, runnableC50183OFr));
                }
            });
            return;
        }
        C06I c06iA0p2 = AbstractC44812L6r.A0p();
        Intent intentA002 = A00(context, lgo, c49946O5f, lg4A03, str);
        intentA002.putExtra("new_full_screen_activity", true);
        intentA002.putExtra(AnonymousClass000.A00(21), true);
        intentA002.putExtra("target_fragment", 1);
        if (htz != null) {
            strA05 = LFN.A05(htz);
        } else {
            strA05 = c49946O5f.A0A;
            if (strA05 == null) {
                strA05 = "unspecified_screen_id";
            }
        }
        intentA002.putExtra("screen_id", strA05);
        Integer numA002 = AbstractC47455MiP.A00(i);
        C24750yX.A0G(numA002, 1);
        intentA002.putExtra("initial_keyboard_mode", AbstractC48468N6i.A01(numA002));
        intentA002.putExtra("is_limited_theme", z);
        if (interfaceC50496OVj != null) {
            intentA002.putExtra("back_button_override", AbstractC42008Jth.A00(interfaceC50496OVj));
        }
        if (num != null) {
            intentA002.putExtra("renders_in_unsafe_area", AbstractC48475N6s.A00(num));
        }
        if (!lg4A03.A0S) {
            i2 = lg4A03.A0P ? 268468224 : 67108864;
            AbstractC22354AkF.A10(context, intentA002, c06iA0p2);
            activityA00 = LBN.A00(context);
            if (activityA00 == null) {
                if (enumC36980HgU == EnumC36980HgU.A04) {
                    activityA00.overridePendingTransition(R.anim._name_removed__res_0x7f01001a, R.anim._name_removed__res_0x7f01001a);
                    return;
                }
                Integer num3 = c49946O5f.A08;
                if (num3 == null || (num2 = c49946O5f.A09) == null) {
                    iIntValue = R.anim._name_removed__res_0x7f01001b;
                    iIntValue2 = R.anim._name_removed__res_0x7f01001a;
                } else {
                    iIntValue = num3.intValue();
                    iIntValue2 = num2.intValue();
                }
                activityA00.overridePendingTransition(iIntValue, iIntValue2);
                return;
            }
            return;
        }
        intentA002.addFlags(i2);
        AbstractC22354AkF.A10(context, intentA002, c06iA0p2);
        activityA00 = LBN.A00(context);
        if (activityA00 == null) {
        }
    }
}
