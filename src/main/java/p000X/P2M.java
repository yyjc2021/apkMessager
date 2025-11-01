package p000X;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.util.Iterator;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P2M extends P38 implements ComponentCallbacks2, InterfaceC56136Rwb {
    public static final int[] A03;
    public InterfaceC56158Rwx A00;
    public final C52374PmC A01;
    public final LinkedList A02;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 80;
        iArrA1Z[1] = 15;
        A03 = iArrA1Z;
    }

    public P2M(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A02 = C18N.A11();
        ActivityManager activityManagerA0C = AbstractC165637oT.A0C(((P38) this).A00.getContext());
        C24750yX.A0G(activityManagerA0C, 1);
        C52374PmC c52374PmC = new C52374PmC();
        c52374PmC.A00 = activityManagerA0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c52374PmC;
    }

    private final void A00() {
        LinkedList linkedList = this.A02;
        synchronized (linkedList) {
            Iterator itA0z = C18N.A0z(linkedList);
            if (itA0z.hasNext()) {
                C24750yX.A0C(itA0z.next());
                throw AnonymousClass001.A0R("onLowMemory");
            }
        }
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        this.A00 = InterfaceC56103Rvt.A02(((P38) this).A00, InterfaceC56158Rwx.A00);
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return InterfaceC56136Rwb.A00;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        A00();
        InterfaceC56158Rwx interfaceC56158Rwx = this.A00;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.B3I().onEvent(15, null, true);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        int[] iArr = A03;
        int i2 = 0;
        while (i != iArr[i2]) {
            i2++;
            if (i2 >= 2) {
                return;
            }
        }
        A00();
        InterfaceC56158Rwx interfaceC56158Rwx = this.A00;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.B3I().onEvent(15, null, true);
        }
    }
}
