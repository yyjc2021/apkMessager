package com.facebook.common.activitycleaner;

import android.app.Activity;
import com.google.common.collect.MapMakerInternalMap;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import p000X.AbstractC28041Cc;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C28051Cd;
import p000X.C41431rY;
import p000X.C461220v;

/* loaded from: classes2.dex */
public final class ActivityStackManager {
    public static final C28051Cd A06 = (C28051Cd) AbstractC28041Cc.A02.A06("user_left_app_at");
    public long A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final LinkedList A04 = new LinkedList();
    public final Map A05;

    public ActivityStackManager() {
        C41431rY c41431rY = new C41431rY();
        c41431rY.A01(MapMakerInternalMap.Strength.A01);
        this.A05 = c41431rY.A00();
        this.A03 = new C271818c(65663);
        this.A01 = new C271818c(65725);
        this.A02 = new C271818c(131160);
        this.A00 = 0L;
    }

    public Activity A00() {
        LinkedList linkedList = this.A04;
        synchronized (linkedList) {
            if (linkedList.isEmpty()) {
                return null;
            }
            return (Activity) ((C461220v) linkedList.getLast()).A01.get();
        }
    }

    public void A01() {
        LinkedList linkedList = this.A04;
        synchronized (linkedList) {
            ListIterator listIterator = linkedList.listIterator(0);
            while (listIterator.hasNext()) {
                if (((Activity) ((C461220v) listIterator.next()).A01.get()) == null) {
                    listIterator.remove();
                }
            }
        }
    }

    public void A02(Activity activity) {
        LinkedList linkedList = this.A04;
        synchronized (linkedList) {
            Map map = this.A05;
            C461220v c461220v = (C461220v) map.get(activity);
            if (c461220v != null) {
                linkedList.remove(c461220v);
                map.remove(activity);
            }
        }
    }
}
