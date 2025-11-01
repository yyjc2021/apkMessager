package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.exoserviceclient.FbVpsController;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Oh8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50926Oh8 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C189208vl A01;

    public C50926Oh8(FbUserSession fbUserSession, C189208vl c189208vl) {
        this.A01 = c189208vl;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(String str, String str2) {
        boolean zA0V;
        C189208vl c189208vl = this.A01;
        C50927Oh9 c50927Oh9 = c189208vl.A08;
        FbUserSession fbUserSession = this.A00;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        AtomicInteger atomicInteger = c189208vl.A0B;
        C18O.A1N(fbUserSession, 0, atomicInteger);
        atomicInteger.set(0);
        C0M4 c0m4 = c50927Oh9.A00.A00;
        if (C18N.A1X(C103434sb.A01((C103434sb) c0m4.get()), 36310894806369996L)) {
            FbVpsController fbVpsController = c50927Oh9.A03;
            C115635cD c115635cD = fbVpsController.A0Y;
            if (c115635cD != null) {
                C0T6.A01("HeroManager.cancelPrefetchForModule", -2032217262);
                try {
                    AbstractC116665e2.A02("cancelPrefetchForModule: %s", str);
                    C116475dj c116475dj = c115635cD.A0C;
                    C02M.A05("UnifiedPrefetchManager.cancelPrefetchForModule", -423801174);
                    try {
                        C116475dj.A0B(c116475dj, c116475dj.A03.A03(new QPa(c116475dj, c116475dj.A09.Ahl(), str), "CANCELED_FOR_MODULE"));
                        C02M.A00(1654418434);
                        C0T6.A00(1782253324);
                    } catch (Throwable th) {
                        C02M.A00(-83372776);
                        throw th;
                    }
                } catch (Throwable th2) {
                    C0T6.A00(-1890669064);
                    throw th2;
                }
            }
            fbVpsController.A0I(str2);
            return;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        if (!((C103434sb) c0m4.get()).A0f) {
            zA0V = AbstractC18130li.A0V(lowerCase, "fb_shorts", false);
        } else if (C18M.A00(414).equals(lowerCase) || C18M.A00(599).equals(lowerCase)) {
            zA0V = true;
        } else {
            zA0V = false;
            if (C18M.A00(614).equals(lowerCase)) {
            }
        }
        if (lowerCase.length() > 0 && zA0V) {
            C50927Oh9.A00(c50927Oh9, AbstractC23750vr.A05(lowerCase), false, false, false);
        }
        if (str2.length() > 0) {
            String lowerCase2 = str2.toLowerCase(locale);
            C24750yX.A0C(lowerCase2);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            hashSetA0x.add(lowerCase2);
            C50927Oh9.A00(c50927Oh9, hashSetA0x, true, true, true);
            c50927Oh9.A03.A0I(lowerCase2);
        }
    }
}
