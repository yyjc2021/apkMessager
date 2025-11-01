package p000X;

import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: X.Jkq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41635Jkq {
    public InterfaceC873944w A00;
    public final HandlerC37154HjY A03;
    public final C36474HUq A04;
    public final boolean A07;
    public final FbUserSession A08;
    public final /* synthetic */ C36477HUt A09;
    public final Object A05 = AnonymousClass001.A0S();
    public J5V A02 = null;
    public J5V A01 = null;
    public final boolean A06 = true;

    public C41635Jkq(Looper looper, FbUserSession fbUserSession, C36477HUt c36477HUt, C36474HUq c36474HUq, boolean z) {
        this.A09 = c36477HUt;
        this.A04 = c36474HUq;
        this.A03 = new HandlerC37154HjY(looper, this);
        this.A07 = z;
        this.A08 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C41635Jkq c41635Jkq, int i, long j) {
        ArrayList arrayListA0u;
        C36474HUq c36474HUq = c41635Jkq.A04;
        C36474HUq.A00(c36474HUq);
        int i2 = c36474HUq.A02;
        C36477HUt c36477HUt = c41635Jkq.A09;
        C02M.A05("FrameRateLogger.logFrameInfo", 1791714137);
        try {
            int iMax = Math.max(Math.round(i / i2) - 1, 0);
            int iMin = Math.min(iMax, c36477HUt.A01);
            C36477HUt.A01(c36477HUt.A0C, Math.min(iMax, 100), i2);
            C36477HUt.A01(c36477HUt.A0B, iMin, i2);
            C41698Jm0 c41698Jm0 = c36477HUt.A05;
            synchronized (c41698Jm0.A03) {
                Set<JII> set = c41698Jm0.A07;
                arrayListA0u = AnonymousClass001.A0u(set.size() / 2);
                for (JII jii : set) {
                    long j2 = 1 << 0;
                    if ((j & j2) == j2) {
                        arrayListA0u.add(jii);
                    }
                }
            }
            int i3 = 0;
            if (iMin > 0) {
                JII jii2 = null;
                for (int i4 = 0; i4 < arrayListA0u.size(); i4++) {
                    JII jii3 = (JII) arrayListA0u.get(i4);
                    if (jii2 != null) {
                        EnumC39828IvZ enumC39828IvZ = EnumC39828IvZ.GARBAGE_COLLECTION;
                        if (enumC39828IvZ.compareTo(enumC39828IvZ) < 0) {
                            jii2 = jii3;
                        }
                    }
                }
                if (jii2 == null) {
                    C02M.A05("FrameRateLogger.updateBlameMarker.notBlamed", -125302931);
                    C02M.A00(53700429);
                } else {
                    C36477HUt.A02(jii2, c36477HUt.A0P, iMin);
                    if (iMin >= 4) {
                        C36477HUt.A02(jii2, c36477HUt.A0O, iMin);
                    }
                    int i5 = iMin + 1;
                    while (i3 < arrayListA0u.size()) {
                        JII jii4 = (JII) arrayListA0u.get(i3);
                        C36477HUt.A02(jii4, c36477HUt.A0Q, iMin);
                        if (iMin >= 4) {
                            C36477HUt.A02(jii4, c36477HUt.A0N, iMin);
                        }
                        C36477HUt.A02(jii4, c36477HUt.A0R, i5);
                        i3++;
                    }
                }
            } else {
                while (i3 < arrayListA0u.size()) {
                    C36477HUt.A02((JII) arrayListA0u.get(i3), c36477HUt.A0R, 1);
                    i3++;
                }
            }
            C02M.A00(1561263365);
        } catch (Throwable th) {
            C02M.A00(748355690);
            throw th;
        }
    }
}
