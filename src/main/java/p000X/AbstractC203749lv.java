package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.9lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203749lv {
    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public static final InterfaceC22124Ag8 A00(C185738oN c185738oN, boolean z) {
        AGR agr;
        C24750yX.A0G(c185738oN, 1);
        if (z) {
            AGQ agq = new AGQ();
            agq.A00 = c185738oN;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            agr = agq;
        } else {
            agr = new AGR();
        }
        return agr;
    }
}
