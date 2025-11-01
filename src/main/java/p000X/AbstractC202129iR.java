package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.9iR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202129iR {
    @NeverInline
    public static final ABH A00(U9Q u9q) {
        EnumC41021qm enumC41021qm = EnumC41021qm.A0H;
        ABH abh = new ABH();
        abh.A01 = u9q;
        abh.A00 = enumC41021qm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return abh;
    }
}
