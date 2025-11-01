package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.userinteraction.UserInteractionHistory;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Calendar;
import java.util.Random;
import java.util.TimeZone;

/* renamed from: X.4yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C106024yc {
    public final C4BJ A00;
    public final C1GO A01;
    public final C99234kL A02;
    public final UserInteractionHistory A03;
    public final C105944yT A04;
    public final C105994yZ A05;

    public C106024yc(C4BJ c4bj, C1GO c1go, C99234kL c99234kL, UserInteractionHistory userInteractionHistory, C105944yT c105944yT, C105994yZ c105994yZ) {
        this.A01 = c1go;
        this.A04 = c105944yT;
        this.A00 = c4bj;
        this.A02 = c99234kL;
        this.A03 = userInteractionHistory;
        this.A05 = c105994yZ;
    }

    public static void A00(C106024yc c106024yc, C106104yk c106104yk) {
        Intent intentA00 = C99234kL.A00(c106024yc.A02);
        if (intentA00 != null) {
            int intExtra = intentA00.getIntExtra("status", 1);
            if (intExtra == 2 || intExtra == 5) {
                c106104yk.A01.add(AnonymousClass513.A01);
            }
        }
    }

    public static void A01(C106024yc c106024yc, C106104yk c106104yk) {
        long j;
        C105994yZ c105994yZ = c106024yc.A05;
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis2 = timeInMillis - calendar.getTimeInMillis();
        C0M4 c0m4 = c105994yZ.A01;
        long jAxI = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxI(36591811397157021L);
        ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxI(36591811397222558L);
        synchronized (c105994yZ) {
            if (c105994yZ.A00 == -1) {
                c105994yZ.A00 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxI(36591811397222558L);
                long jAxI2 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxI(36591811397288095L);
                if (jAxI2 != -1) {
                    c105994yZ.A00 += (long) (((Random) AbstractC272018e.A05(131137)).nextFloat() * jAxI2);
                }
            }
            j = c105994yZ.A00;
        }
        if (timeInMillis2 < jAxI || timeInMillis2 > j) {
            c106104yk.A01.add(EnumC106834zy.A01);
        }
    }

    public static void A02(C106024yc c106024yc, C106104yk c106104yk) {
        Integer num;
        C1GO c1go = c106024yc.A01;
        if (c1go.A0b > 0 || c1go.A0j > 0) {
            num = C0RG.A00;
        } else {
            UserInteractionHistory userInteractionHistory = c106024yc.A03;
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C0M4 c0m4 = userInteractionHistory.A01;
            c0m4.get();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0M4 c0m42 = userInteractionHistory.A00;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m42.get();
            C28051Cd c28051Cd = UserInteractionHistory.A02;
            if (jCurrentTimeMillis - fbSharedPreferences.AxM(c28051Cd, 0L) <= 86400000) {
                num = C0RG.A01;
            } else {
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                c0m4.get();
                if (System.currentTimeMillis() - C18N.A0Q(c0m42).AxM(c28051Cd, 0L) <= 604800000) {
                    num = C0RG.A0C;
                } else {
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                    c0m4.get();
                    num = System.currentTimeMillis() - C18N.A0Q(c0m42).AxM(c28051Cd, 0L) <= 2592000000L ? C0RG.A0N : C0RG.A0Y;
                }
            }
        }
        c106104yk.A00 = num;
    }
}
