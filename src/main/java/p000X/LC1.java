package p000X;

import com.facebook.messaging.threadview.plugins.banner.data.ThreadViewBannerDataManager;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LC1 {
    public final /* synthetic */ ThreadViewBannerDataManager A00;
    public final /* synthetic */ String A01;

    public LC1(ThreadViewBannerDataManager threadViewBannerDataManager, String str) {
        this.A00 = threadViewBannerDataManager;
        this.A01 = str;
    }

    public void A00() {
        boolean zA1S;
        ThreadViewBannerDataManager threadViewBannerDataManager = this.A00;
        Map map = threadViewBannerDataManager.A0B;
        String str = this.A01;
        if (map.get(str) != this) {
            C18960nH.A0N("ThreadViewBanner", "Possible leak, \"%s\" banner attempted to post/hide after it was unsubscribed. Make sure async queries are canceled.", str);
            return;
        }
        if (threadViewBannerDataManager.A00 != null) {
            C44910LBq c44910LBq = threadViewBannerDataManager.A01;
            synchronized (c44910LBq) {
                zA1S = AnonymousClass001.A1S(c44910LBq.A01.remove(str));
            }
            if (zA1S) {
                ThreadViewBannerDataManager.A00(threadViewBannerDataManager);
            }
        }
    }

    public void A01(InterfaceC165447ny interfaceC165447ny) {
        C24750yX.A0G(interfaceC165447ny, 0);
        ThreadViewBannerDataManager threadViewBannerDataManager = this.A00;
        Map map = threadViewBannerDataManager.A0B;
        String str = this.A01;
        if (map.get(str) != this) {
            C18960nH.A0N("ThreadViewBanner", "Possible leak, \"%s\" banner attempted to post/hide after it was unsubscribed. Make sure async queries are canceled.", str);
            return;
        }
        if (threadViewBannerDataManager.A00 != null) {
            C44910LBq c44910LBq = threadViewBannerDataManager.A01;
            synchronized (c44910LBq) {
                if (!c44910LBq.A00.containsKey(str)) {
                    throw C18O.A0S("Key (", str, ") was not specified in banner key ordering");
                }
                c44910LBq.A01.put(str, interfaceC165447ny);
            }
            ThreadViewBannerDataManager.A00(threadViewBannerDataManager);
        }
    }
}
