package p000X;

import android.os.Build;
import android.os.StrictMode;
import com.facebook.common.strictmode.StrictModeHelper$OreoStrictModeCompat;
import com.facebook.common.strictmode.StrictModeHelper$PieStrictModeCompat;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.3jF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC77693jF {
    public static final AtomicReference A01 = new AtomicReference();
    public static final ThreadLocal A00 = new ThreadLocal();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C77683jE c77683jE) {
        StrictMode.ThreadPolicy.Builder builderPenaltySoftError;
        StrictMode.ThreadPolicy.Builder builderConfigureThreadPolicy;
        StrictMode.ThreadPolicy threadPolicyBuild;
        boolean z = c77683jE.A09;
        ThreadLocal threadLocal = A00;
        if (z) {
            C4SU c4su = c77683jE.A00;
            threadLocal.set(c4su);
            StrictModeHelper$PieStrictModeCompat strictModeHelper$PieStrictModeCompat = StrictModeHelper$PieStrictModeCompat.A00;
            if (!strictModeHelper$PieStrictModeCompat.canPenaltySoftError()) {
                return;
            }
            StrictMode.ThreadPolicy.Builder builder = new StrictMode.ThreadPolicy.Builder();
            if (C24750yX.areEqual(c4su, C91554Pg.A00)) {
                builderPenaltySoftError = builder.penaltyLog();
            } else if (C24750yX.areEqual(c4su, C91544Pf.A00)) {
                builderPenaltySoftError = builder.penaltyDeath();
            } else {
                builderPenaltySoftError = strictModeHelper$PieStrictModeCompat.penaltySoftError((C77673jD) c4su, builder);
                if (c77683jE.A03) {
                    builderPenaltySoftError = builderPenaltySoftError.detectDiskReads();
                }
                if (c77683jE.A04) {
                    builderPenaltySoftError = builderPenaltySoftError.detectDiskWrites();
                }
                if (c77683jE.A06) {
                    builderPenaltySoftError = builderPenaltySoftError.detectNetwork();
                }
                builderConfigureThreadPolicy = StrictModeHelper$OreoStrictModeCompat.A00.configureThreadPolicy(c77683jE, builderPenaltySoftError);
                if (Build.VERSION.SDK_INT >= 34 && c77683jE.A05) {
                    builderConfigureThreadPolicy = builderConfigureThreadPolicy.detectExplicitGc();
                }
                if (c77683jE.A02) {
                    builderConfigureThreadPolicy = builderConfigureThreadPolicy.detectCustomSlowCalls();
                }
                if (c77683jE.A07) {
                    builderConfigureThreadPolicy = builderConfigureThreadPolicy.detectResourceMismatches();
                }
                if (c77683jE.A01) {
                    builderConfigureThreadPolicy = builderConfigureThreadPolicy.detectAll();
                }
                threadPolicyBuild = builderConfigureThreadPolicy.build();
            }
            C24750yX.A0C(builderPenaltySoftError);
            if (c77683jE.A03) {
            }
            if (c77683jE.A04) {
            }
            if (c77683jE.A06) {
            }
            builderConfigureThreadPolicy = StrictModeHelper$OreoStrictModeCompat.A00.configureThreadPolicy(c77683jE, builderPenaltySoftError);
            if (Build.VERSION.SDK_INT >= 34) {
                builderConfigureThreadPolicy = builderConfigureThreadPolicy.detectExplicitGc();
            }
            if (c77683jE.A02) {
            }
            if (c77683jE.A07) {
            }
            if (c77683jE.A01) {
            }
            threadPolicyBuild = builderConfigureThreadPolicy.build();
        } else {
            threadLocal.set(null);
            threadPolicyBuild = AbstractC54612c2.A00;
        }
        StrictMode.setThreadPolicy(threadPolicyBuild);
    }
}
