package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class S4M extends AbstractC57231SjI {
    public S4M(Function0 function0) {
        C58621TZu c58621TZu = new C58621TZu();
        c58621TZu.A00 = AnonymousClass016.A01(function0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c58621TZu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public TDS A02(Object obj) {
        boolean zA1T;
        U7U u7u;
        S4M s4m;
        boolean z;
        S4M s4m2;
        S4M s4m3 = this;
        if (this instanceof S4J) {
            zA1T = AnonymousClass001.A1T(obj);
            u7u = null;
            z = false;
            s4m2 = s4m3;
        } else {
            if (this instanceof S4L) {
                S4L s4l = (S4L) s4m3;
                zA1T = AnonymousClass001.A1T(obj);
                u7u = s4l.A00;
                s4m = s4l;
            } else {
                zA1T = AnonymousClass001.A1T(obj);
                u7u = null;
                s4m = s4m3;
            }
            z = true;
            s4m2 = s4m;
        }
        return new TDS(s4m2, u7u, obj, zA1T, z);
    }
}
