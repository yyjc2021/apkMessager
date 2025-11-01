package p000X;

import com.facebook.messaging.threadview.plugins.banner.data.ThreadViewBannerDataManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LCV implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewBannerDataManager$notifyPrimaryDataChangedForUI$1";
    public final /* synthetic */ C60P A00;
    public final /* synthetic */ ThreadViewBannerDataManager A01;

    public LCV(C60P c60p, ThreadViewBannerDataManager threadViewBannerDataManager) {
        this.A01 = threadViewBannerDataManager;
        this.A00 = c60p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadViewBannerDataManager threadViewBannerDataManager = this.A01;
        if (threadViewBannerDataManager.A00 != null) {
            C60P c60p = this.A00;
            Iterator it = threadViewBannerDataManager.A02.iterator();
            while (it.hasNext()) {
                OY2 oy2 = ((C44911LBr) it.next()).A00.A00;
                String[] strArrB1f = oy2.B1f();
                ArrayList<String> arrayList = new ArrayList();
                for (String str : strArrB1f) {
                    if (threadViewBannerDataManager.A03.contains(str)) {
                        arrayList.add(str);
                    }
                }
                for (String str2 : arrayList) {
                    if (str2 == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    Map map = threadViewBannerDataManager.A0B;
                    if (!map.containsKey(str2)) {
                        map.put(str2, new LC1(threadViewBannerDataManager, str2));
                    }
                    Object obj = map.get(str2);
                    if (obj == null) {
                        throw AnonymousClass001.A0O();
                    }
                    oy2.CMP(c60p, (LC1) obj, str2);
                }
            }
        }
    }
}
