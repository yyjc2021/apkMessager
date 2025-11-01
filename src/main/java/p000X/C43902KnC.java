package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.KnC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43902KnC extends C0RQ implements Function1 {
    public static final C43902KnC A00 = new C43902KnC();

    public C43902KnC() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        JWN jwn = (JWN) obj;
        StringBuilder sbA13 = ECI.A13(jwn);
        AbstractC36440HSv.A1D(sbA13, jwn.A00);
        sbA13.append(jwn.A01);
        return sbA13.toString();
    }
}
