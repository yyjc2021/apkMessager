package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Rgc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55366Rgc extends C0RQ implements Function1 {
    public static final C55366Rgc A00 = new C55366Rgc();

    public C55366Rgc() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        QIC qic = (QIC) obj;
        StringBuilder sbA13 = ECI.A13(qic);
        sbA13.append("position ");
        sbA13.append(qic.A00);
        sbA13.append(": '");
        sbA13.append((String) qic.A01.invoke());
        return AnonymousClass001.A0g(sbA13, '\'');
    }
}
