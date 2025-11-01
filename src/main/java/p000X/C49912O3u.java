package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.O3u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49912O3u implements InterfaceC163317kF {
    public InterfaceC163317kF A00;
    public InterfaceC163317kF A01;

    @Override // p000X.InterfaceC163317kF
    public final /* bridge */ /* synthetic */ Object DNX() {
        int length;
        String strA0m;
        Context context = ((C49910O3s) this.A00).A00.A00;
        if (context == null) {
            throw AnonymousClass001.A0R(C18M.A00(18));
        }
        C47868Mpd c47868Mpd = (C47868Mpd) this.A01.DNX();
        C48126MuE c48126MuE = new C48126MuE();
        c48126MuE.A03 = context.getPackageName();
        c48126MuE.A00 = context;
        c48126MuE.A02 = c47868Mpd;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                if (signatureArr == null || (length = signatureArr.length) == 0) {
                    C48644NEd c48644NEd = AbstractC47537Mk3.A00;
                    if (Log.isLoggable("PlayCore", 5)) {
                        AbstractC44811L6q.A1P(c48644NEd.A00, " : ", "Phonesky package is not signed -- possibly self-built package. Could not verify.", "PlayCore");
                    }
                } else {
                    int i = 0;
                    do {
                        try {
                            strA0m = AbstractC44811L6q.A0m(AbstractC44813L6s.A1a(signatureArr[i].toByteArray()));
                        } catch (NoSuchAlgorithmException unused) {
                            strA0m = "";
                        }
                        if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strA0m)) {
                            String str = Build.TAGS;
                            if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !C18M.A00(134).equals(strA0m)) {
                                i++;
                            }
                        }
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        C48644NEd c48644NEd2 = C48126MuE.A05;
                        Intent intent = C48126MuE.A04;
                        NBA nba = NBA.A00;
                        NG8 ng8 = new NG8();
                        ng8.A09 = AnonymousClass001.A0t();
                        ng8.A0A = AnonymousClass001.A0x();
                        ng8.A07 = AnonymousClass001.A0S();
                        NRS nrs = new NRS();
                        nrs.A00 = ng8;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ng8.A03 = nrs;
                        ng8.A0B = new AtomicInteger(0);
                        ng8.A00 = context;
                        ng8.A05 = c48644NEd2;
                        ng8.A01 = intent;
                        ng8.A06 = nba;
                        ng8.A08 = AbstractC93734aB.A1C(null);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c48126MuE.A01 = ng8;
                    } while (i < length);
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48126MuE;
    }
}
