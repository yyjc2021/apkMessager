package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class TsK implements Serializable {
    public static final TsK A00 = new TsK();
    public static final long serialVersionUID = 1;

    /* JADX WARN: Multi-variable type inference failed */
    public static TsK A00(Class[] clsArr) {
        SQb sQb;
        int length = clsArr.length;
        if (length == 0) {
            return A00;
        }
        if (length != 1) {
            SQc sQc = new SQc();
            sQc._views = clsArr;
            sQb = sQc;
        } else {
            Class cls = clsArr[0];
            SQb sQb2 = new SQb();
            sQb2._view = cls;
            sQb = sQb2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sQb;
    }

    public boolean A01(Class cls) {
        if (!(this instanceof SQb)) {
            if (!(this instanceof SQc)) {
                return false;
            }
            SQc sQc = (SQc) this;
            int length = sQc._views.length;
            for (int i = 0; i < length; i++) {
                Class cls2 = sQc._views[i];
                if (cls != cls2 && !cls2.isAssignableFrom(cls)) {
                }
            }
            return false;
        }
        Class cls3 = ((SQb) this)._view;
        if (cls != cls3 && !cls3.isAssignableFrom(cls)) {
            return false;
        }
        return true;
    }
}
