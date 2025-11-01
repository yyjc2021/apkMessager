package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

@Deprecated
/* renamed from: X.03k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C058903k {
    public static C058903k A05;
    public static final Object A06 = new Object();
    public final Context A00;
    public final Handler A04;
    public final HashMap A03 = new HashMap();
    public final HashMap A02 = new HashMap();
    public final ArrayList A01 = new ArrayList();

    public static C058903k A00(Context context) {
        C058903k c058903k;
        synchronized (A06) {
            c058903k = A05;
            if (c058903k == null) {
                c058903k = new C058903k(context.getApplicationContext());
                A05 = c058903k;
            }
        }
        return c058903k;
    }

    public void A01(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        HashMap map = this.A03;
        synchronized (map) {
            C059303p c059303p = new C059303p(broadcastReceiver, intentFilter);
            ArrayList arrayList = (ArrayList) map.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                map.put(broadcastReceiver, arrayList);
            }
            arrayList.add(c059303p);
            for (int i = 0; i < intentFilter.countActions(); i++) {
                String action = intentFilter.getAction(i);
                HashMap map2 = this.A02;
                ArrayList arrayList2 = (ArrayList) map2.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                    map2.put(action, arrayList2);
                }
                arrayList2.add(c059303p);
            }
        }
    }

    public boolean A02(Intent intent) {
        synchronized (this.A03) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.A00.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            intent.getFlags();
            ArrayList arrayList = (ArrayList) this.A02.get(intent.getAction());
            if (arrayList != null) {
                ArrayList arrayList2 = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    C059303p c059303p = (C059303p) arrayList.get(i);
                    if (!c059303p.A00 && c059303p.A03.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager") >= 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(c059303p);
                        c059303p.A00 = true;
                    }
                }
                if (arrayList2 != null) {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        ((C059303p) arrayList2.get(i2)).A00 = false;
                    }
                    this.A01.add(new C0CZ(intent, arrayList2));
                    Handler handler = this.A04;
                    if (!handler.hasMessages(1)) {
                        handler.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public C058903k(Context context) {
        this.A00 = context;
        final Looper mainLooper = context.getMainLooper();
        this.A04 = new Handler(mainLooper) { // from class: X.03l
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int size;
                C0CZ[] c0czArr;
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                C058903k c058903k = this;
                while (true) {
                    synchronized (c058903k.A03) {
                        ArrayList arrayList = c058903k.A01;
                        size = arrayList.size();
                        if (size <= 0) {
                            return;
                        }
                        c0czArr = new C0CZ[size];
                        arrayList.toArray(c0czArr);
                        arrayList.clear();
                    }
                    int i = 0;
                    do {
                        C0CZ c0cz = c0czArr[i];
                        int size2 = c0cz.A01.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            C059303p c059303p = (C059303p) c0cz.A01.get(i2);
                            if (!c059303p.A01) {
                                c059303p.A02.onReceive(c058903k.A00, c0cz.A00);
                            }
                        }
                        i++;
                    } while (i < size);
                }
            }
        };
    }
}
