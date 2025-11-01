package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

/* renamed from: X.8yG */
/* loaded from: classes5.dex */
public final class C190598yG {
    public int A00;
    public boolean A01;
    public final Context A02;
    public final ArrayList A03;
    public final TreeSet A04;
    public final ArrayList A05;

    public C190598yG(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A04 = new TreeSet();
        this.A03 = AnonymousClass001.A0t();
        this.A05 = AnonymousClass001.A0t();
    }

    public static final void A00(C190598yG c190598yG) {
        if (c190598yG.A01) {
            return;
        }
        ArrayList arrayList = c190598yG.A05;
        if (arrayList.isEmpty()) {
            return;
        }
        TreeSet treeSet = c190598yG.A04;
        if (treeSet.addAll(arrayList) && c190598yG.A00 > treeSet.size() + 10) {
            int size = treeSet.size();
            c190598yG.A00 = size;
            Iterator itA0z = C18N.A0z(treeSet);
            while (itA0z.hasNext()) {
                size--;
                ((C1916991l) C18N.A0o(itA0z)).A00 = size;
            }
        }
        arrayList.clear();
    }

    public static final void A01(C190598yG c190598yG) {
        if (c190598yG.A01) {
            return;
        }
        ArrayList arrayList = c190598yG.A03;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator itA0z = C18N.A0z(c190598yG.A04);
        while (itA0z.hasNext() && !arrayList.isEmpty()) {
            if (arrayList.remove(((C1916991l) itA0z.next()).A02)) {
                itA0z.remove();
            }
        }
        arrayList.clear();
    }

    public void A02(InterfaceC22268Aio interfaceC22268Aio) {
        C24750yX.A0G(interfaceC22268Aio, 0);
        this.A03.add(interfaceC22268Aio);
        Iterator itA0z = C18N.A0z(this.A05);
        while (itA0z.hasNext()) {
            if (C24750yX.areEqual(((C1916991l) itA0z.next()).A02, interfaceC22268Aio)) {
                itA0z.remove();
            }
        }
        A01(this);
    }

    public void A03(InterfaceC22268Aio interfaceC22268Aio, int i) {
        C24750yX.A0G(interfaceC22268Aio, 1);
        int i2 = this.A00;
        C1916991l c1916991l = new C1916991l();
        c1916991l.A01 = i;
        c1916991l.A02 = interfaceC22268Aio;
        c1916991l.A00 = i2;
        if (this.A04.contains(c1916991l) || !this.A05.add(c1916991l)) {
            return;
        }
        Iterator itA0z = C18N.A0z(this.A03);
        while (itA0z.hasNext()) {
            if (C24750yX.areEqual(itA0z.next(), interfaceC22268Aio)) {
                itA0z.remove();
            }
        }
        this.A00++;
        A00(this);
    }

    public final boolean A04() {
        boolean z = false;
        C78343kV.A03.A05("RootGestureBroadcasterImpl", "Detected screen double tapped", new Object[0]);
        this.A01 = true;
        Iterator itA0z = C18N.A0z(this.A04);
        while (true) {
            if (!itA0z.hasNext()) {
                break;
            }
            InterfaceC22268Aio interfaceC22268Aio = ((C1916991l) C18N.A0o(itA0z)).A02;
            if (!this.A03.contains(interfaceC22268Aio) && (interfaceC22268Aio instanceof C91a)) {
                C8GI c8gi = ((C91a) interfaceC22268Aio).A00;
                C0M4 c0m4 = c8gi.A0C.A00;
                if (((C8BY) c0m4.get()).A1T.A01() && (((C175338Gh) C273418w.A0D(c8gi.A0H)).A00 != EnumC174368Cd.FRONT || (!((C8I7) ((C8BY) c0m4.get()).A0P.get()).A0F()))) {
                    AbstractC165627oS.A0m(c8gi.A0b).BfP("SWITCH_CAMERA");
                    ((C8BY) c0m4.get()).A0Z();
                }
                z = true;
            }
        }
        this.A01 = false;
        A00(this);
        A01(this);
        return z;
    }

    public final boolean A05() {
        boolean z = false;
        C78343kV.A03.A05("RootGestureBroadcasterImpl", "Detected screen single tapped", new Object[0]);
        this.A01 = true;
        Iterator itA0z = C18N.A0z(this.A04);
        while (true) {
            if (!itA0z.hasNext()) {
                break;
            }
            InterfaceC22268Aio interfaceC22268Aio = ((C1916991l) C18N.A0o(itA0z)).A02;
            if (!this.A03.contains(interfaceC22268Aio) && (interfaceC22268Aio instanceof C91a)) {
                C8GI c8gi = ((C91a) interfaceC22268Aio).A00;
                if (C8GI.A09(c8gi).A0P()) {
                    ((C1918191y) C273418w.A0D(c8gi.A0L)).A03(c8gi.A07, false);
                }
                InterfaceC22286Aj6 interfaceC22286Aj6 = ((C8GR) C8GI.A07(c8gi)).A08;
                InterfaceC22289Aj9 interfaceC22289Aj9A07 = C8GI.A07(c8gi);
                if (interfaceC22286Aj6 != null) {
                    interfaceC22289Aj9A07.CrE();
                } else if (((C8GR) interfaceC22289Aj9A07).A05 != 1) {
                    c8gi.A0f();
                }
                z = true;
            }
        }
        this.A01 = false;
        A00(this);
        A01(this);
        return z;
    }

    public final boolean A06(MotionEvent motionEvent) {
        boolean z;
        View view;
        CoordinatorLayout coordinatorLayout;
        this.A01 = true;
        Iterator itA0z = C18N.A0z(this.A04);
        while (true) {
            if (!itA0z.hasNext()) {
                z = false;
                break;
            }
            Object next = itA0z.next();
            C24750yX.A0C(next);
            InterfaceC22268Aio interfaceC22268Aio = ((C1916991l) next).A02;
            if (!this.A03.contains(interfaceC22268Aio) && (interfaceC22268Aio instanceof C176068Jv)) {
                DrawerBehavior drawerBehavior = ((C176068Jv) interfaceC22268Aio).A00;
                WeakReference weakReference = drawerBehavior.A08;
                ViewParent parent = null;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                    if (view != null) {
                        parent = view.getParent();
                    }
                } else {
                    view = null;
                }
                if ((parent instanceof CoordinatorLayout) && (coordinatorLayout = (CoordinatorLayout) parent) != null) {
                    C176058Ju c176058Ju = drawerBehavior.A0N;
                    coordinatorLayout.getLocationInWindow(new int[2]);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setLocation(motionEvent.getX() - r4[0], motionEvent.getY() - r4[1]);
                    if (c176058Ju.A01(coordinatorLayout, view, motionEventObtain)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        this.A01 = false;
        A00(this);
        A01(this);
        return z;
    }
}
