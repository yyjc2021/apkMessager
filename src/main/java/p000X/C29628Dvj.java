package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Dvj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29628Dvj extends C0RQ implements Function0 {
    public static final C29628Dvj A00 = new C29628Dvj();

    public C29628Dvj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (!D1I.A00() && !D1I.A01()) {
            return null;
        }
        DAK dak = new DAK(null, null, null, null, 7);
        if (dak.A08.isEmpty() || dak.A02) {
            return dak;
        }
        dak.A02 = true;
        DAK.A02(dak);
        return dak;
    }
}
