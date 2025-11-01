package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.MXk */
/* loaded from: classes9.dex */
public final class C46943MXk {
    public Handler A00;
    public C48734NOj A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;

    public final ArrayList A00(Context context, WeakReference weakReference, ArrayList arrayList) {
        View view;
        View viewA00;
        View view2;
        View viewA002;
        C48734NOj c48734NOj = this.A01;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Handler handler = c48734NOj.A00;
        if (context != null) {
            C48220MwF c48220MwF = c48734NOj.A03;
            Activity activityA00 = C0A0.A00(context);
            if (activityA00 != null && ((activityA00.getParent() == null || (activityA00 = activityA00.getParent()) != null) && (viewA002 = c48220MwF.A00(activityA00)) != null)) {
                hashSetA0x.add(viewA002);
                arrayListA0t.addAll(C48734NOj.A01(activityA00, handler, viewA002, c48734NOj));
            }
        }
        if (weakReference != null && weakReference.get() != null && (view2 = (View) weakReference.get()) != null) {
            hashSetA0x.add(view2);
            arrayListA0t.addAll(C48734NOj.A01(null, handler, view2, c48734NOj));
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator itA0z = C18N.A0z(arrayList);
            while (itA0z.hasNext()) {
                View view3 = (View) ((Reference) C18N.A0o(itA0z)).get();
                if (view3 != null && view3.getVisibility() == 0 && !hashSetA0x.contains(view3)) {
                    hashSetA0x.add(view3);
                    arrayListA0t.addAll(C48734NOj.A01(null, handler, view3, c48734NOj));
                }
            }
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayListA0t);
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        if (context != null) {
            C48220MwF c48220MwF2 = c48734NOj.A03;
            Activity activityA002 = C0A0.A00(context);
            if (activityA002 != null && ((activityA002.getParent() == null || (activityA002 = activityA002.getParent()) != null) && (viewA00 = c48220MwF2.A00(activityA002)) != null && viewA00.getVisibility() == 0)) {
                hashSetA0x2.add(viewA00);
                arrayListA0g.addAll(C48734NOj.A02(viewA00, c48734NOj));
            }
        }
        if (weakReference != null && weakReference.get() != null && (view = (View) weakReference.get()) != null && view.getVisibility() == 0 && !hashSetA0x2.contains(view)) {
            hashSetA0x2.add(view);
            arrayListA0g.addAll(C48734NOj.A02(view, c48734NOj));
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator itA0z2 = C18N.A0z(arrayList);
            while (itA0z2.hasNext()) {
                View view4 = (View) ((Reference) C18N.A0o(itA0z2)).get();
                if (view4 != null && view4.getVisibility() == 0 && !hashSetA0x2.contains(view4)) {
                    hashSetA0x2.add(view4);
                    arrayListA0g.addAll(C48734NOj.A02(view4, c48734NOj));
                }
            }
        }
        return arrayListA0g;
    }
}
