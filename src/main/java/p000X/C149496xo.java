package p000X;

import android.net.Uri;
import android.webkit.URLUtil;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.6xo */
/* loaded from: classes4.dex */
public final class C149496xo implements InterfaceC22192AhL {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final C149516xq A02 = (C149516xq) AbstractC272018e.A05(68355);

    public C149496xo(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A01 = threadKey;
        this.A00 = fbUserSession;
    }

    public static final void A00(CallerContext callerContext, String str) {
        final C2CD c2cdA04 = C2F8.A01(C0C4.A04(str)).A04();
        C2DT c2dt = (C2DT) C272118f.A01(32785);
        c2dt.A09(c2cdA04, callerContext).DDv(new C4JS() { // from class: X.31D
            @Override // p000X.C4JS
            public void A03(C4AG c4ag) {
                C24750yX.A0G(c4ag, 0);
                if (c4ag.BXc()) {
                    try {
                        C272118f.A01(68357);
                        C2D2 c2d2 = (C2D2) c4ag.BAr();
                        if (c2d2 != null) {
                            C2CD c2cd = c2cdA04;
                            C24750yX.A0G(c2cd, 0);
                            C54862cU.A00(c2d2, c2cd);
                        }
                    } finally {
                        C2D2.A04((C2D2) c4ag.BAr());
                    }
                }
            }

            @Override // p000X.C4JS
            public void A04(C4AG c4ag) {
            }
        }, AbstractC93734aB.A1F(16437));
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C149496xo c149496xo, Photo photo, Long l, String str, String str2, long j, boolean z, boolean z2) {
        boolean z3;
        int i;
        boolean zA15 = c149496xo.A01.A15();
        if ((zA15 && (l == null || l.longValue() <= 0)) || str == null || str.length() == 0) {
            return;
        }
        if (str2 == null) {
            str2 = z2 ? photo.A0G : photo.A0H;
            C24750yX.A0F(str2);
        }
        FbUserSession fbUserSession = c149496xo.A00;
        C46973MYs c46973MYsA00 = AbstractC47238Mel.A00(fbUserSession);
        synchronized (c46973MYsA00) {
            C24750yX.A0G(str2, 0);
            if (!c46973MYsA00.A02.containsKey(str2)) {
                z3 = c46973MYsA00.A01.containsKey(str2);
            }
        }
        if (z3 || (i = photo.A00) == 2 || i == 4) {
            return;
        }
        String str3 = photo.A0D;
        C24750yX.A0C(str3);
        C46087Lpo c46087Lpo = new C46087Lpo();
        c46087Lpo.A00 = j;
        c46087Lpo.A03 = str;
        c46087Lpo.A02 = str3;
        c46087Lpo.A01 = l;
        c46087Lpo.A05 = z;
        c46087Lpo.A04 = zA15;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (c46973MYsA00) {
            c46973MYsA00.A02.put(str2, c46087Lpo);
        }
        if (z) {
            return;
        }
        if (!zA15) {
            ((C140186hC) AbstractC29061Hl.A06(fbUserSession, 66927)).A02(str, str3, 1, j);
        } else if (l != null) {
            ((C37781kC) AbstractC29061Hl.A06(fbUserSession, 65700)).A0C(1, l.longValue());
        }
    }

    public static final boolean A02(C149496xo c149496xo, Long l, boolean z) {
        if (z || l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        FbUserSession fbUserSession = c149496xo.A00;
        if (jLongValue >= AbstractC93754aD.A0A((Number) ((C7p7) AbstractC29061Hl.A06(new C165727oc(fbUserSession).A01.A00, 68337)).A01.get("NUDITY_PROTECTION"))) {
            return C149516xq.A00(fbUserSession);
        }
        return false;
    }

    @Override // p000X.InterfaceC22192AhL
    public void Bj7(Photo photo, Long l, String str, String str2, boolean z) {
        boolean zContainsKey;
        String strA0c;
        C24750yX.A0G(str, 1);
        ThreadKey threadKey = this.A01;
        if (threadKey.A15() && A02(this, l, false)) {
            String str3 = photo.A0G;
            Uri uriA0F = AbstractC93734aB.A0F(str3);
            long jA00 = C66I.A00(uriA0F);
            if (!z) {
                Uri uriBuild = uriA0F.buildUpon().appendQueryParameter("rl", String.valueOf(2)).build();
                C24750yX.A0C(uriBuild);
                A01(this, photo, Long.valueOf(jA00), str, C24750yX.A03(uriBuild), threadKey.A0x(), false, false);
                return;
            }
            FbUserSession fbUserSession = this.A00;
            C46973MYs c46973MYsA00 = AbstractC47238Mel.A00(fbUserSession);
            if (URLUtil.isFileUrl(str3)) {
                if (str2 != null) {
                    if (str2.length() != 0) {
                        C24750yX.A0C(str3);
                        synchronized (c46973MYsA00) {
                            c46973MYsA00.A03.put(str2, str3);
                        }
                    }
                }
                return;
            }
            if (str2 == null) {
                return;
            }
            synchronized (c46973MYsA00) {
                zContainsKey = c46973MYsA00.A03.containsKey(str2);
            }
            if (zContainsKey) {
                synchronized (c46973MYsA00) {
                    strA0c = AnonymousClass001.A0c(str2, c46973MYsA00.A03);
                }
                if (strA0c != null) {
                    A01(this, photo, Long.valueOf(jA00), str, null, threadKey.A0x(), z, true);
                    C24750yX.A0C(str3);
                    if (c46973MYsA00.A01(str3)) {
                        C26183CWr c26183CWr = (C26183CWr) C1C7.A02(null, fbUserSession, 83141);
                        c26183CWr.A02.A00(str3);
                        Executor executorA0E = C273418w.A0E(c26183CWr.A01);
                        FbUserSession fbUserSession2 = c26183CWr.A00;
                        C24750yX.A0G(fbUserSession2, 1);
                        RunnableC28566Dcu runnableC28566Dcu = new RunnableC28566Dcu();
                        runnableC28566Dcu.A00 = fbUserSession2;
                        runnableC28566Dcu.A02 = str3;
                        runnableC28566Dcu.A01 = strA0c;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        executorA0E.execute(runnableC28566Dcu);
                        synchronized (c46973MYsA00) {
                            c46973MYsA00.A03.remove(str2);
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC22192AhL
    public void Bj8(Long l, Long l2, Object obj, String str, boolean z, boolean z2) {
        ThreadKey threadKey;
        C2M9 c2m9;
        C24750yX.A0G(obj, 0);
        if ((obj instanceof Photo) && (c2m9 = (threadKey = this.A01).A06) != null && C5OR.A06(ThreadKey.A00(c2m9))) {
            Photo photo = (Photo) obj;
            if (A02(this, l2, photo.A0K)) {
                A01(this, photo, l, str, null, threadKey.A0x(), z, z2);
            }
        }
    }

    @Override // p000X.InterfaceC22192AhL
    public void BjN(CallerContext callerContext, Photo photo, Long l) {
        C2M9 c2m9;
        int i;
        C46087Lpo c46087Lpo;
        C24750yX.A0G(callerContext, 1);
        ThreadKey threadKey = this.A01;
        if (threadKey.A15() || (c2m9 = threadKey.A06) == null || !C5OR.A06(ThreadKey.A00(c2m9)) || (i = photo.A00) == 2 || i == 4 || !A02(this, l, photo.A0K)) {
            return;
        }
        C46973MYs c46973MYsA00 = AbstractC47238Mel.A00(this.A00);
        String str = photo.A0H;
        C24750yX.A0C(str);
        if (c46973MYsA00.A01(str)) {
            synchronized (c46973MYsA00) {
                c46087Lpo = (C46087Lpo) c46973MYsA00.A02.get(str);
            }
            if (C24750yX.areEqual(c46087Lpo != null ? c46087Lpo.A02 : null, photo.A0D)) {
                A00(callerContext, str);
            }
        }
    }
}
