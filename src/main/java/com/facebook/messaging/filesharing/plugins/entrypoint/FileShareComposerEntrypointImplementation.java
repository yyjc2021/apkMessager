package com.facebook.messaging.filesharing.plugins.entrypoint;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.DexStore;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.runtimepermissions.RuntimePermissionsNeverAskAgainDialogFragment;
import java.util.ArrayList;
import p000X.AbstractC105624xc;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C197709Ug;
import p000X.C21296AGc;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C6F3;
import p000X.EBB;
import p000X.ECE;
import p000X.GM1;
import p000X.InterfaceC165107nL;
import p000X.L77;

/* loaded from: classes5.dex */
public final class FileShareComposerEntrypointImplementation {
    public static final String[] A04 = {"application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.mspowerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"};
    public final Context A00;
    public final C273418w A01;
    public final MigColorScheme A02;
    public final FbUserSession A03;

    public FileShareComposerEntrypointImplementation(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(context, 3);
        this.A03 = fbUserSession;
        this.A02 = migColorScheme;
        this.A00 = context;
        this.A01 = C273518x.A00(67939);
    }

    public static final void A00(EBB ebb) {
        Intent intentA08 = AnonymousClass001.A08(ECE.A00(10));
        intentA08.setType("*/*");
        intentA08.addCategory("android.intent.category.OPENABLE");
        intentA08.putExtra("android.intent.extra.LOCAL_ONLY", true);
        intentA08.putExtra(AnonymousClass000.A00(57), A04);
        ebb.BdG(intentA08, 1920394);
    }

    public final void A01(Context context, C0X0 c0x0, EBB ebb, InterfaceC165107nL interfaceC165107nL) {
        boolean zA0U = C24750yX.A0U(context, ebb);
        C18O.A1L(interfaceC165107nL, 2, c0x0);
        String[] strArrA01 = AbstractC105624xc.A01(context, Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.READ_EXTERNAL_STORAGE", AbstractC93724aA.A00(28)} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, !GM1.A02(interfaceC165107nL));
        L77 l77 = (L77) C272118f.A01(65777);
        for (String str : strArrA01) {
            if (!l77.A07(str)) {
                if (interfaceC165107nL.BRi(strArrA01)) {
                    A00(ebb);
                    return;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (String str2 : strArrA01) {
                    if (!interfaceC165107nL.BRh(str2)) {
                        arrayListA0t.add(str2);
                    }
                }
                String[] strArrA1b = C18N.A1b(arrayListA0t, zA0U ? 1 : 0);
                C6F3 c6f3 = new C6F3();
                c6f3.A00 = 2;
                c6f3.A01 = Integer.valueOf(zA0U ? 1 : 0);
                RequestPermissionsConfig requestPermissionsConfig = new RequestPermissionsConfig(c6f3);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putStringArray(AbstractC93724aA.A00(438), strArrA1b);
                bundleA0G.putParcelable(DexStore.CONFIG_FILENAME, requestPermissionsConfig);
                RuntimePermissionsNeverAskAgainDialogFragment runtimePermissionsNeverAskAgainDialogFragment = new RuntimePermissionsNeverAskAgainDialogFragment();
                runtimePermissionsNeverAskAgainDialogFragment.setArguments(bundleA0G);
                runtimePermissionsNeverAskAgainDialogFragment.A05 = new C21296AGc(l77);
                runtimePermissionsNeverAskAgainDialogFragment.A0x(c0x0, null);
                return;
            }
        }
        interfaceC165107nL.AHf(new C197709Ug(ebb, this), strArrA01);
    }
}
