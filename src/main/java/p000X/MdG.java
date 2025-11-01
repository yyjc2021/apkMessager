package p000X;

import com.facebook.graphservice.tree.PandoGraphServiceLegacyModel;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class MdG {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4LW A00(InterfaceC89604Fx interfaceC89604Fx, C4LW c4lw) {
        String str;
        boolean z;
        InterfaceC93174Yd query = interfaceC89604Fx.getQuery();
        Preconditions.checkState(query instanceof C84783ws);
        C84783ws c84783ws = (C84783ws) query;
        Class cls = c84783ws.A04;
        if (cls != null && cls != PandoGraphServiceLegacyModel.class) {
            return c4lw;
        }
        Class<TreeJNI> cls2 = c84783ws.A05;
        Preconditions.checkNotNull(cls2);
        O4W o4w = new O4W();
        o4w.A02 = c4lw;
        o4w.A04 = cls2;
        o4w.A01 = c84783ws.A03;
        o4w.A00 = c84783ws.A02;
        boolean z2 = c84783ws.A0A;
        if (z2) {
            str = null;
        } else {
            str = c84783ws.A06;
            if (str == null) {
                str = "";
            }
        }
        o4w.A05 = str;
        if (z2) {
            cls2 = null;
        } else if (cls2 == null || !TreeJNI.class.isAssignableFrom(cls2)) {
            cls2 = TreeJNI.class;
        }
        o4w.A03 = cls2;
        if (!z2) {
            z = c84783ws.A0B;
        }
        o4w.A07 = z;
        o4w.A06 = c84783ws instanceof C84803wu ? "Mutation" : c84783ws instanceof C85253y2 ? "Subscription" : "Query";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return o4w;
    }
}
