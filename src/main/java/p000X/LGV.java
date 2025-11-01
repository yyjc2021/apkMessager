package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.plugins.banner.data.ThreadViewBannerDataManager;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class LGV implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewBannerDataManager$unsubscribe$1";
    public final /* synthetic */ ThreadViewBannerDataManager A00;

    public LGV(ThreadViewBannerDataManager threadViewBannerDataManager) {
        this.A00 = threadViewBannerDataManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadViewBannerDataManager threadViewBannerDataManager = this.A00;
        threadViewBannerDataManager.A0B.clear();
        if (threadViewBannerDataManager.A00 != null) {
            Iterator it = threadViewBannerDataManager.A02.iterator();
            while (it.hasNext()) {
                OY2 oy2 = ((C44911LBr) it.next()).A00.A00;
                String[] strArrB1f = oy2.B1f();
                ArrayList arrayList = new ArrayList();
                for (String str : strArrB1f) {
                    if (threadViewBannerDataManager.A03.contains(str)) {
                        arrayList.add(str);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    oy2.DHG((String) it2.next());
                }
            }
        }
        threadViewBannerDataManager.A02 = C17700kr.A00;
        threadViewBannerDataManager.A01 = C44910LBq.A02;
        ThreadViewBannerDataManager.A00(threadViewBannerDataManager);
        threadViewBannerDataManager.A00 = null;
        LBl lBl = threadViewBannerDataManager.A09;
        FbUserSession fbUserSession = threadViewBannerDataManager.A05;
        lBl.A00 = null;
        ((C23K) C1C7.A02(null, fbUserSession, 66145)).A01(lBl.A0A);
        lBl.A0F.set(false);
        lBl.A0C.clear();
        lBl.A0D.clear();
        lBl.A0E.clear();
    }
}
