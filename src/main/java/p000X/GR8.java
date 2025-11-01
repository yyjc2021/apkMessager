package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public abstract class GR8 {
    public static /* synthetic */ void A00(Activity activity, Function0 function0, int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        NotificationManager notificationManager;
        Integer num;
        String str;
        Function0 function02 = function0;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        boolean z5 = (i & 16) == 0 ? z3 : false;
        if ((i & 32) != 0) {
            function02 = C36212HJo.A00;
        }
        C36213HJp c36213HJp = C36213HJp.A00;
        C36214HJq c36214HJq = C36214HJq.A00;
        C36215HJr c36215HJr = C36215HJr.A00;
        AbstractC93764aE.A14(function02, c36213HJp, c36214HJq);
        C24750yX.A0G(c36215HJr, 8);
        Context contextA08 = AbstractC22353AkE.A08(activity);
        C28051Cd c28051Cd = AbstractC84983xE.A00;
        NotificationManager notificationManager2 = (NotificationManager) contextA08.getSystemService("notification");
        boolean zAreNotificationsEnabled = notificationManager2 != null ? notificationManager2.areNotificationsEnabled() : true;
        C51p c51p = (C51p) AbstractC272018e.A05(49243);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        GJ1 gj1 = (GJ1) C272118f.A01(99098);
        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(activity);
        if (!z2 || zAreNotificationsEnabled) {
            z4 = false;
        } else {
            z4 = true;
            C3MJ.A00.A01();
        }
        Dialog dialog = null;
        if (z5 && Build.VERSION.SDK_INT >= 33 && activity.getApplicationInfo().targetSdkVersion >= 33 && (notificationManager = (NotificationManager) AbstractC22353AkE.A08(activity).getSystemService("notification")) != null && !notificationManager.areNotificationsEnabled()) {
            String strA00 = AnonymousClass000.A00(6);
            boolean zA1P = AnonymousClass001.A1P(AbstractC08530Ft.A00(activity, strA00), -1);
            if (((FbSharedPreferences) C272118f.A01(65663)).Atr(AbstractC83223tV.A0k, 0) <= 0 || !zA1P || activity.shouldShowRequestPermissionRationale(strA00)) {
                Dialog dialog2 = new Dialog(activity);
                View viewA0F = AbstractC22353AkE.A0F(LayoutInflater.from(activity), null, C01932._name_removed__res_0x7f1e0687, false);
                TextView textViewA0D = ECF.A0D(viewA0F, R.id._name_removed__res_0x7f0b1258);
                Object objA01 = C272118f.A01(99097);
                C0M4 c0m4 = GKC.A04.A00;
                String strA0k = C18O.A0k((InterfaceC90164Io) c0m4.get(), 36887266493597405L);
                Integer[] numArrA1b = AbstractC22354AkF.A1b();
                int length = numArrA1b.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        num = numArrA1b[i2];
                        switch (num.intValue()) {
                            case 1:
                                str = "DARK";
                                break;
                            case 2:
                                str = "LIGHT";
                                break;
                            default:
                                str = "DEFAULT";
                                break;
                        }
                        if (!C24750yX.A04(str).equals(strA0k)) {
                            i2++;
                        }
                    } else {
                        num = C0RG.A00;
                    }
                }
                int iIntValue = num.intValue();
                EnumC41571rt enumC41571rt = iIntValue != 1 ? iIntValue != 2 ? EnumC41571rt.A05 : EnumC41571rt.A2V : EnumC41571rt.A15;
                C41611rx c41611rx = C41601rw.A02;
                int iA03 = c41611rx.A03(activity, enumC41571rt);
                int iA01 = c41611rx.A01(activity);
                String strA0t = C18N.A0t(activity, 2132031237);
                if (objA01 == null) {
                    C272118f.A01(99097);
                }
                textViewA0D.setText(C18O.A0l((InterfaceC90164Io) c0m4.get(), strA0t, 1189808771099723480L));
                textViewA0D.setTextColor(iA01);
                dialog2.setContentView(viewA0F);
                Window window = dialog2.getWindow();
                if (window != null) {
                    window.setWindowAnimations(0);
                }
                Window window2 = dialog2.getWindow();
                if (window2 != null) {
                    window2.setBackgroundDrawable(new ColorDrawable(iA03));
                }
                Window window3 = dialog2.getWindow();
                if (window3 != null) {
                    window3.setLayout(-1, -1);
                }
                dialog = dialog2;
                dialog2.show();
            }
        }
        c51p.A00(activity).AHe(ECJ.A0U(), new FDM(activity, dialog, fbUserSessionA0B, gj1, fbSharedPreferences, c36213HJp, function02, c36214HJq, c36215HJr, z4, zAreNotificationsEnabled, z), new String[]{AnonymousClass000.A00(6)});
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.CkB(AbstractC83223tV.A0p, interfaceC17960lNA0P.now());
        c48cEdit.commit();
        GJ1.A00(fbUserSessionA0B, gj1, false, Boolean.valueOf(zAreNotificationsEnabled), "dialog_show");
    }

    public static final /* synthetic */ void A01(FbSharedPreferences fbSharedPreferences) {
        C28051Cd c28051Cd = AbstractC83223tV.A0k;
        int iA05 = C18N.A05(fbSharedPreferences, c28051Cd) + 1;
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.Ck8(c28051Cd, iA05);
        c48cEdit.commit();
    }

    public static final /* synthetic */ void A02(FbSharedPreferences fbSharedPreferences) {
        C28051Cd c28051Cd = AbstractC83223tV.A0n;
        int iA05 = C18N.A05(fbSharedPreferences, c28051Cd) + 1;
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.Ck8(c28051Cd, iA05);
        c48cEdit.commit();
    }

    public static final /* synthetic */ void A03(boolean z) {
        if (z) {
            C3MJ.A00.A02();
        }
    }
}
