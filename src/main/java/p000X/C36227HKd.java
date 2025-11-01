package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.HKd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36227HKd extends C0RQ implements Function1 {
    public static final C36227HKd A00 = new C36227HKd();

    public C36227HKd() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        FSz fSz = (FSz) obj;
        C24750yX.A0G(fSz, 0);
        boolean z = true;
        if ((fSz instanceof F2q) && AbstractC118605iD.A01(((F2q) fSz).A01)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
