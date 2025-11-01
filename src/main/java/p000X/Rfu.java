package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class Rfu extends C0RQ implements Function1 {
    public static final Rfu A00 = new Rfu();

    public Rfu() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C52811Ptn c52811Ptn = (C52811Ptn) obj;
        StringBuilder sbA13 = ECI.A13(c52811Ptn);
        sbA13.append(c52811Ptn.A01.A02);
        sbA13.append(':');
        return AbstractC93734aB.A1A(sbA13, c52811Ptn.A00);
    }
}
