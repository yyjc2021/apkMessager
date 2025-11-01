package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* renamed from: X.21L */
/* loaded from: classes2.dex */
public final class C21L {
    public final C0M4 A00 = new C271818c(163863);
    public final C0M4 A01 = new C271918d(115196);

    private void A00(Context context, C32650FTk c32650FTk, InterfaceC44466Kx8 interfaceC44466Kx8, String str, boolean z) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C56280RzY c56280RzY = (C56280RzY) this.A00.get();
        AbstractC272018e.A0F(c56280RzY.A01);
        try {
            HUO huo = new HUO(context, fbUserSessionA06, c32650FTk, interfaceC44466Kx8, str);
            AbstractC272018e.A0D();
            huo.A04 = z;
            c56280RzY.A05.offer(huo);
            if (c56280RzY.A00) {
                c56280RzY.A00 = false;
                C56280RzY.A00(c56280RzY);
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public void A01(Context context, C32650FTk c32650FTk, InterfaceC44466Kx8 interfaceC44466Kx8, String str) {
        A00(context, c32650FTk, interfaceC44466Kx8, str, false);
    }

    public void A02(Context context, C32650FTk c32650FTk, String str) {
        A00(context, c32650FTk, (InterfaceC44466Kx8) this.A01.get(), str, true);
    }

    @NeverInline
    public void A03(Context context, C32650FTk c32650FTk, String str) {
        A01(context, c32650FTk, (InterfaceC44466Kx8) this.A01.get(), str);
    }

    @NeverInline
    public void A04(Context context, String str) {
        HashMap mapA0w = AnonymousClass001.A0w();
        C32650FTk c32650FTk = new C32650FTk();
        c32650FTk.A00 = mapA0w;
        A01(context, c32650FTk, (InterfaceC44466Kx8) this.A01.get(), str);
    }
}
