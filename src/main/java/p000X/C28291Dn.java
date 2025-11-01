package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import com.google.common.collect.ArrayListMultimap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1Dn */
/* loaded from: classes2.dex */
public final class C28291Dn {
    public static C28291Dn A06;
    public static final Object A07 = new Object();
    public final Context A00;
    public final C058903k A01;
    public final Map A05 = new HashMap();
    public final Map A03 = new HashMap();
    public final C4G6 A02 = new ArrayListMultimap();
    public final Map A04 = new HashMap();

    public C28291Dn(Context context) {
        this.A00 = context;
        this.A01 = C058903k.A00(context);
    }

    public static C28291Dn A00(Context context) {
        C28291Dn c28291Dn;
        synchronized (A07) {
            c28291Dn = A06;
            if (c28291Dn == null) {
                c28291Dn = new C28291Dn(context.getApplicationContext());
                A06 = c28291Dn;
            }
        }
        return c28291Dn;
    }

    public void A01(BroadcastReceiver broadcastReceiver) {
        Map map = this.A05;
        synchronized (map) {
            C058903k c058903k = this.A01;
            HashMap map2 = c058903k.A03;
            synchronized (map2) {
                ArrayList arrayList = (ArrayList) map2.remove(broadcastReceiver);
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        C059303p c059303p = (C059303p) arrayList.get(size);
                        c059303p.A01 = true;
                        for (int i = 0; i < c059303p.A03.countActions(); i++) {
                            String action = c059303p.A03.getAction(i);
                            HashMap map3 = c058903k.A02;
                            ArrayList arrayList2 = (ArrayList) map3.get(action);
                            if (arrayList2 != null) {
                                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                    C059303p c059303p2 = (C059303p) arrayList2.get(size2);
                                    if (c059303p2.A02 == broadcastReceiver) {
                                        c059303p2.A01 = true;
                                        arrayList2.remove(size2);
                                    }
                                }
                                if (arrayList2.size() <= 0) {
                                    map3.remove(action);
                                }
                            }
                        }
                    }
                }
            }
            List list = (List) map.remove(broadcastReceiver);
            if (list != null) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    IntentFilter intentFilter = (IntentFilter) list.get(i2);
                    for (int i3 = 0; i3 < intentFilter.countActions(); i3++) {
                        String action2 = intentFilter.getAction(i3);
                        Map map4 = this.A03;
                        List list2 = (List) map4.get(action2);
                        if (list2 != null) {
                            int i4 = 0;
                            while (i4 < list2.size()) {
                                if (((C1TC) list2.get(i4)).A02 == broadcastReceiver) {
                                    C1TC c1tc = (C1TC) list2.remove(i4);
                                    if (c1tc.A04.A01.decrementAndGet() <= 0) {
                                        this.A04.remove(Long.valueOf(c1tc.A04.A00));
                                    }
                                    i4--;
                                }
                                i4++;
                            }
                            if (list2.isEmpty()) {
                                map4.remove(action2);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(Intent intent) {
        boolean z;
        boolean z2;
        synchronized (this.A05) {
            boolean zA02 = this.A01.A02(intent);
            C4G6 c4g6 = this.A02;
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.A00.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            intent.getFlags();
            List list = (List) this.A03.get(intent.getAction());
            ArrayListMultimap arrayListMultimap = null;
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    C1TC c1tc = (C1TC) list.get(i);
                    if (!c1tc.A00 && c1tc.A03.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager") >= 0) {
                        if (arrayListMultimap == null) {
                            arrayListMultimap = new ArrayListMultimap();
                        }
                        arrayListMultimap.Cjv(Long.valueOf(c1tc.A01), c1tc);
                        c1tc.A00 = true;
                    }
                }
                if (arrayListMultimap != null) {
                    Iterator it = arrayListMultimap.values().iterator();
                    while (it.hasNext()) {
                        ((C1TC) it.next()).A00 = false;
                    }
                    for (Long l : arrayListMultimap.keySet()) {
                        c4g6.Cjv(l, new C95034cc(intent, arrayListMultimap.AWR(l)));
                    }
                    HashSet hashSetA04 = C27C.A04(arrayListMultimap.keySet());
                    if (hashSetA04 != null) {
                        Iterator it2 = hashSetA04.iterator();
                        while (true) {
                            z = true;
                            if (!it2.hasNext()) {
                                break;
                            }
                            Handler handler = (Handler) this.A04.get((Long) it2.next());
                            if (handler != null && !handler.hasMessages(1)) {
                                handler.sendEmptyMessage(1);
                            }
                        }
                    } else {
                        z = false;
                    }
                }
            }
            z2 = z | zA02;
        }
        return z2;
    }
}
