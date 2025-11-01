package p000X;

import android.view.MotionEvent;
import android.view.View;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.JcF */
/* loaded from: classes8.dex */
public abstract class AbstractC41106JcF {
    public static C38333IHi A00(C1GB c1gb, C41681s6 c41681s6, InterfaceC44453Kwv interfaceC44453Kwv, boolean z) {
        C38616ISi c38616ISi = new C38616ISi();
        C38333IHi c38333IHi = new C38333IHi(c38616ISi, c41681s6, 0, 0);
        c38333IHi.A03 = new String[]{"backgroundProp", "content"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c38333IHi.A02 = bitSetA1D;
        c38333IHi.A01 = c38616ISi;
        c38333IHi.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38616ISi.A00 = AbstractC165627oS.A0U(c1gb);
        BitSet bitSet = c38333IHi.A02;
        bitSet.set(1);
        c38333IHi.A01.A01 = interfaceC44453Kwv;
        bitSet.set(0);
        c38333IHi.A2H(z);
        if (interfaceC44453Kwv instanceof KEL) {
            C38915IcL c38915IcL = (C38915IcL) ((KEL) interfaceC44453Kwv);
            String string = c38915IcL.A04;
            if (string == null) {
                string = Integer.toString(c38915IcL.A02.Aeo());
                c38915IcL.A04 = string;
            }
            c38333IHi.A29(string);
        }
        return c38333IHi;
    }

    public static boolean A01(View view, MotionEvent motionEvent) {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        view.getLocationOnScreen(iArrA1Z);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (iArrA1Z[0] <= rawX && rawX <= r1 + view.getWidth()) {
            if (iArrA1Z[1] <= rawY && rawY <= r1 + view.getHeight()) {
                return true;
            }
        }
        return false;
    }
}
