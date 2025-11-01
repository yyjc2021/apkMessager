package p000X;

import com.facebook.mobileconfig.MobileConfigCxxChangeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: X.4jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C98804jZ implements MobileConfigCxxChangeListener {
    public final Map A00 = new HashMap();
    public final InterfaceC12750aj A01;
    public final ExecutorService A02;

    public C98804jZ(Set set, ExecutorService executorService, InterfaceC12750aj interfaceC12750aj) {
        this.A02 = executorService;
        this.A01 = interfaceC12750aj;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C46a c46a = (C46a) it.next();
            int iAfn = c46a.Afn();
            Map map = this.A00;
            Integer numValueOf = Integer.valueOf(iAfn);
            List arrayList = (List) map.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.A00.put(numValueOf, arrayList);
            }
            arrayList.add(c46a);
        }
    }

    @Override // com.facebook.mobileconfig.MobileConfigCxxChangeListener
    public void onConfigChanged(final String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        this.A02.execute(new Runnable() { // from class: X.3YL
            public static final String __redex_internal_original_name = "MobileConfigChangeRegistry$1";

            @Override // java.lang.Runnable
            public void run() throws NumberFormatException {
                int i;
                C98804jZ c98804jZ = this.A00;
                for (String str : strArr) {
                    try {
                        i = Integer.parseInt(str);
                    } catch (NumberFormatException unused) {
                    }
                    if (i > 0) {
                        Map map = c98804jZ.A00;
                        List<C46a> list = (List) map.get(Integer.valueOf(i));
                        if (list != null) {
                            for (C46a c46a : list) {
                                try {
                                    c46a.Bwy(c46a.Afn());
                                } catch (Exception e) {
                                    ((C1072952e) c98804jZ.A01.get()).A01(c46a.getClass().toString(), e, 13634358);
                                }
                            }
                        }
                        List<C46a> list2 = (List) map.get(-1);
                        if (list2 != null) {
                            for (C46a c46a2 : list2) {
                                try {
                                    c46a2.Bwy(i);
                                } catch (Exception e2) {
                                    ((C1072952e) c98804jZ.A01.get()).A01(AbstractC10760Rg.A0h(c46a2.getClass().toString(), ", config: ", i), e2, 13634358);
                                }
                            }
                        }
                    } else {
                        C18960nH.A0O("MobileConfigChangeRegistry", "dispatchConfigsChanged received non_config_key change: %s", str);
                    }
                }
            }
        });
    }

    @Override // com.facebook.mobileconfig.MobileConfigCxxChangeListener
    public /* synthetic */ void onConfigChanged(String[] strArr, String str) {
        onConfigChanged(strArr);
    }
}
