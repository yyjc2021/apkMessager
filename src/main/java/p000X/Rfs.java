package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class Rfs extends C0RQ implements Function1 {
    public static final Rfs A00 = new Rfs();

    public Rfs() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C52809Ptl c52809Ptl = (C52809Ptl) obj;
        StringBuilder sbA13 = ECI.A13(c52809Ptl);
        sbA13.append(c52809Ptl.A00.A02);
        sbA13.append(':');
        return AnonymousClass001.A0b(c52809Ptl.A01, sbA13);
    }
}
