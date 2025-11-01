package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.5la */
/* loaded from: classes4.dex */
public final class C120215la implements C4H3 {
    public long A00;
    public final Context A01;
    public final C0M4 A02;
    public final C0M4 A03;

    public C120215la() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A02 = new C271918d(49305);
        this.A03 = new C271818c(68201);
        this.A00 = 0L;
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
    }

    public static ArrayList A00(C120215la c120215la) {
        try {
            ArrayList arrayListA02 = C118905io.A02(c120215la.A01);
            ArrayList arrayList = new ArrayList(arrayListA02.size());
            Iterator it = arrayListA02.iterator();
            while (it.hasNext()) {
                C122045os c122045os = (C122045os) it.next();
                Set set = c122045os.A0F;
                if (set != null && set.contains("com.facebook.messaging.directshare.SHARE_TARGET_SHORTCUT")) {
                    arrayList.add(c122045os.A0D);
                }
            }
            return arrayList;
        } catch (IllegalArgumentException | IllegalStateException | NullPointerException unused) {
            return AnonymousClass001.A0u(0);
        }
    }

    public int A01(FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A02;
        c0m4.get();
        int iMax = Math.max(0, C1TD.A01(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36597244530593532L)));
        C0M4 c0m42 = this.A03;
        boolean zA07 = ((C31351Sk) c0m42.get()).A07(fbUserSession);
        c0m42.get();
        if (zA07) {
            return Math.min(Math.max(0, (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36603644031998881L)), C118905io.A00(this.A01));
        }
        c0m4.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315769553824019L) ? Math.min(iMax, C118905io.A00(this.A01)) : iMax;
    }

    @Override // p000X.C4H3
    public void AG0() {
        ArrayList arrayListA00 = A00(this);
        if (arrayListA00.isEmpty()) {
            return;
        }
        C118905io.A07(this.A01, arrayListA00);
    }
}
