package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.78f */
/* loaded from: classes4.dex */
public final class C1517578f {
    public final Context A00;
    public final C0M4 A01;

    public C1517578f() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = new C271818c(66954);
    }

    @NeverInline
    public static String A00(C1517578f c1517578f, int i, int i2) {
        return c1517578f.A00.getResources().getString(i, Integer.valueOf(i2));
    }

    public String A01(FbUserSession fbUserSession, long j) {
        int i;
        if (j <= 0) {
            return null;
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - j) / 1000);
        int i2 = iCurrentTimeMillis / 60;
        int i3 = i2 / 60;
        int i4 = i3 / 24;
        this.A01.get();
        C24750yX.A0G(fbUserSession, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342166432399249614L)) {
            if (iCurrentTimeMillis >= 60) {
                if (i2 == 1) {
                    i = 2132030933;
                } else {
                    if (i2 < 60) {
                        return A00(this, 2132030939, i2);
                    }
                    if (i3 == 1) {
                        i = 2132030931;
                    } else {
                        if (i3 < 24) {
                            return A00(this, 2132030937, i3);
                        }
                        if (i4 != 1) {
                            return A00(this, 2132030935, i4);
                        }
                        i = 2132030929;
                    }
                }
            }
            return this.A00.getResources().getString(i);
        }
        if (iCurrentTimeMillis >= 60) {
            return i2 < 60 ? A00(this, 2132033395, i2) : i3 < 24 ? A00(this, 2132033394, i3) : A00(this, 2132033393, i4);
        }
        i = 2132030925;
        return this.A00.getResources().getString(i);
    }

    @NeverInline
    public String A02(Integer num) {
        return this.A00.getResources().getString(num == C0RG.A01 ? 2132030926 : 2132030925);
    }
}
