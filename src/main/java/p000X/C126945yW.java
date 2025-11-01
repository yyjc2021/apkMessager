package p000X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: X.5yW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126945yW {
    public static final /* synthetic */ AtomicIntegerFieldUpdater A01 = AtomicIntegerFieldUpdater.newUpdater(C126945yW.class, "notCompletedCount$volatile");
    public final C4BV[] A00;
    public volatile /* synthetic */ int notCompletedCount$volatile;

    public C126945yW(C4BV[] c4bvArr) {
        this.A00 = c4bvArr;
        this.notCompletedCount$volatile = c4bvArr.length;
    }

    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        C4BV[] c4bvArr = this.A00;
        int length = c4bvArr.length;
        C126955yX[] c126955yXArr = new C126955yX[length];
        for (int i = 0; i < length; i++) {
            C4BV c4bv = c4bvArr[i];
            c4bv.start();
            C126955yX c126955yX = new C126955yX(this, c42811uK);
            c126955yX.A00 = AbstractC42901uW.A01(c4bv, c126955yX, true);
            c126955yXArr[i] = c126955yX;
        }
        C126965yY c126965yY = new C126965yY(this, c126955yXArr);
        for (int i2 = 0; i2 < length; i2++) {
            C126955yX.A03.set(c126955yXArr[i2], c126965yY);
        }
        if (c42811uK.BVw()) {
            c126965yY.A00();
        } else {
            AbstractC43171uy.A01(c126965yY, c42811uK);
        }
        return c42811uK.A0F();
    }
}
