package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.base.activity.FbFragmentActivity;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;

/* loaded from: classes9.dex */
public abstract class N7J {
    public static final C0M4 A00 = C271818c.A00(131280);

    public static void A00(Context context, FbFragmentActivity fbFragmentActivity, InterfaceC50505OVw interfaceC50505OVw, InterfaceC165107nL interfaceC165107nL) {
        Integer num;
        if (interfaceC165107nL.BRh("android.permission.CAMERA")) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                if (!packageManager.hasSystemFeature(AbstractC165597oP.A00(47)) && !packageManager.hasSystemFeature(AbstractC50862Ofx.A00(64)) && !packageManager.hasSystemFeature(AbstractC50862Ofx.A00(65))) {
                    interfaceC50505OVw.C4h(C0RG.A00);
                }
                AbstractC44812L6r.A1F(context);
                String str = DateFormat.getDateTimeInstance().format(new Date());
                File fileA08 = ((L9S) A00.get()).A08(C0RG.A00, AbstractC10760Rg.A0Z("BloksMedia_", str), ".jpg");
                if (fileA08 != null) {
                    try {
                        C0MD c0md = new C0MD();
                        c0md.A05 = fileA08;
                        Uri uriA00 = c0md.A0A().A01().A00(context);
                        fbFragmentActivity.A5G(new LWJ(0, fbFragmentActivity, interfaceC50505OVw, fileA08));
                        Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(59));
                        intentA08.putExtra("output", uriA00);
                        AbstractC10200Or.A07(fbFragmentActivity, intentA08, 1);
                        return;
                    } catch (ActivityNotFoundException | IOException unused) {
                        interfaceC50505OVw.C4h(C0RG.A0N);
                        fileA08.delete();
                        return;
                    }
                }
            }
            num = C0RG.A0N;
        } else {
            num = C0RG.A01;
        }
        interfaceC50505OVw.C4h(num);
    }
}
