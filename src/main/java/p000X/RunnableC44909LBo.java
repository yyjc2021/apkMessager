package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.plugins.banner.data.ThreadViewBannerDataManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* renamed from: X.LBo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC44909LBo implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewBannerDataManager$subscribe$1";
    public final /* synthetic */ ThreadViewBannerDataManager A00;

    public RunnableC44909LBo(ThreadViewBannerDataManager threadViewBannerDataManager) {
        this.A00 = threadViewBannerDataManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadViewBannerDataManager threadViewBannerDataManager = this.A00;
        ThreadKey threadKey = threadViewBannerDataManager.A08;
        threadViewBannerDataManager.A00 = threadKey;
        LBl lBl = threadViewBannerDataManager.A09;
        FbUserSession fbUserSession = threadViewBannerDataManager.A05;
        lBl.A00 = threadKey;
        ((C23K) C1C7.A05(fbUserSession, 66145)).A00(lBl.A0A);
        Context context = threadViewBannerDataManager.A04;
        InterfaceC165037nE interfaceC165037nE = threadViewBannerDataManager.A0A;
        AbstractC90674Kz abstractC90674Kz = threadViewBannerDataManager.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        C44911LBr c44911LBr = new C44911LBr((C44908LBn) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_banner_ThreadViewBannerInterfaceSpec", "Status", new Object[]{context, fbUserSession, threadKey, interfaceC165037nE, abstractC90674Kz}));
        arrayListA0t.add(c44911LBr);
        AbstractC11850Vz.A06(linkedHashSetA1B, c44911LBr.A00.A00.B1f());
        C44911LBr c44911LBr2 = new C44911LBr((C44908LBn) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_banner_ThreadViewBannerInterfaceSpec", "QuickPromotions", new Object[]{context, fbUserSession, threadKey, interfaceC165037nE, abstractC90674Kz}));
        arrayListA0t.add(c44911LBr2);
        AbstractC11850Vz.A06(linkedHashSetA1B, c44911LBr2.A00.A00.B1f());
        C44911LBr c44911LBr3 = new C44911LBr((C44908LBn) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_banner_ThreadViewBannerInterfaceSpec", "ActivityBanners", new Object[]{context, fbUserSession, threadKey, interfaceC165037nE, abstractC90674Kz}));
        arrayListA0t.add(c44911LBr3);
        if (C18N.A1X(C1CO.A08(), 2342157052190728249L)) {
            AbstractC11850Vz.A06(linkedHashSetA1B, c44911LBr3.A00.A00.B1f());
        } else {
            linkedHashSetA1B.addAll(AbstractC47507MjH.A00);
        }
        C44911LBr c44911LBr4 = new C44911LBr((C44908LBn) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_banner_ThreadViewBannerInterfaceSpec", "ContextBanner", new Object[]{context, fbUserSession, threadKey, interfaceC165037nE, abstractC90674Kz}));
        arrayListA0t.add(c44911LBr4);
        AbstractC11850Vz.A06(linkedHashSetA1B, c44911LBr4.A00.A00.B1f());
        threadViewBannerDataManager.A02 = arrayListA0t;
        threadViewBannerDataManager.A03 = linkedHashSetA1B;
        C44910LBq c44910LBq = C44910LBq.A02;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it = arrayListA0t.iterator();
        int i = 0;
        while (it.hasNext()) {
            for (String str : ((C44911LBr) it.next()).A00.A00.B1f()) {
                linkedHashMapA10.put(str, Integer.valueOf(i));
                i++;
            }
        }
        threadViewBannerDataManager.A01 = new C44910LBq(linkedHashMapA10);
        Iterator it2 = threadViewBannerDataManager.A02.iterator();
        while (it2.hasNext()) {
            OY2 oy2 = ((C44911LBr) it2.next()).A00.A00;
            String[] strArrB1f = oy2.B1f();
            ArrayList<String> arrayList = new ArrayList();
            for (String str2 : strArrB1f) {
                if (threadViewBannerDataManager.A03.contains(str2)) {
                    arrayList.add(str2);
                }
            }
            for (String str3 : arrayList) {
                if (str3 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                Map map = threadViewBannerDataManager.A0B;
                if (!map.containsKey(str3)) {
                    map.put(str3, new LC1(threadViewBannerDataManager, str3));
                }
                Object obj = map.get(str3);
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                oy2.DDx((LC1) obj, str3);
            }
        }
    }
}
