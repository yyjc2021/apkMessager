package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Kmb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43865Kmb extends C0RQ implements Function1 {
    public static final C43865Kmb A00 = new C43865Kmb();

    public C43865Kmb() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        JSK jsk = (JSK) obj;
        StringBuilder sbA13 = ECI.A13(jsk);
        sbA13.append(jsk.A00);
        sbA13.append('_');
        sbA13.append(jsk.A02);
        return sbA13.toString();
    }
}
