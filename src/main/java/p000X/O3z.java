package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O3z implements OVW {
    public OVW A00;
    public OVW A01;

    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    @Override // p000X.OVW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object A3Z() {
        int length;
        String strA0m;
        Object objA3Z = this.A00.A3Z();
        C46918MWg c46918MWg = (C46918MWg) this.A01.A3Z();
        Context context = (Context) objA3Z;
        MTC mtc = new MTC();
        mtc.A02 = context.getPackageName();
        mtc.A00 = c46918MWg;
        if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
            if (signatureArr != null && (length = signatureArr.length) != 0) {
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
                    Intent intent = AbstractC47539Mk5.A00;
                    NBB nbb = NBB.A00;
                    NFU nfu = new NFU();
                    nfu.A09 = AnonymousClass001.A0t();
                    nfu.A0A = AnonymousClass001.A0x();
                    nfu.A07 = AnonymousClass001.A0S();
                    NRU nru = new NRU();
                    nru.A00 = nfu;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    nfu.A03 = nru;
                    nfu.A0B = new AtomicInteger(0);
                    nfu.A00 = context;
                    nfu.A06 = c46918MWg;
                    nfu.A01 = intent;
                    nfu.A05 = nbb;
                    nfu.A08 = AbstractC93734aB.A1C(null);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mtc.A01 = nfu;
                    break;
                } while (i < length);
            }
            C46918MWg c46918MWg2 = AbstractC47541Mk7.A00;
            if (Log.isLoggable("PlayCore", 5)) {
                AbstractC44811L6q.A1P(c46918MWg2.A00, " : ", "Phonesky package is not signed -- possibly self-built package. Could not verify.", "PlayCore");
            }
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", AbstractC10760Rg.A0k(c46918MWg.A00, " : ", "Phonesky is not installed."));
            }
        } else if (Log.isLoggable("PlayCore", 6)) {
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mtc;
    }
}
