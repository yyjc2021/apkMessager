package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import java.util.AbstractMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public abstract class QQ6 {
    public long A00;
    public Context A01;
    public MotionEvent A02;
    public MotionEvent A03;
    public WindowManager A04;
    public C54021QmJ A05;
    public Object A06;
    public boolean A07;

    public static double A03(Object obj, AbstractMap abstractMap, List list) {
        C52659Pr7 c52659Pr7 = (C52659Pr7) abstractMap.get(new C51372Ors(obj, list.get(1)));
        return Math.toDegrees(Math.abs(Math.atan2(c52659Pr7.A02, c52659Pr7.A00)));
    }

    public boolean A04(int i) {
        if (this.A06 != null && this.A07) {
            C54021QmJ c54021QmJ = this.A05;
            for (Set set : c54021QmJ.mutuallyExclusiveGestures) {
                if (set.contains(Integer.valueOf(i))) {
                    for (Object obj : set) {
                        for (QQ6 qq6 : c54021QmJ.detectors) {
                            if (qq6 instanceof PaN) {
                                PaN paN = (PaN) qq6;
                                if (!paN.A05.contains(obj) || !paN.A03) {
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public abstract boolean A05(MotionEvent motionEvent);
}
