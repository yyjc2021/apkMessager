package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.RfC */
/* loaded from: classes10.dex */
public final class C55313RfC extends C0RQ implements Function0 {
    public static final C55313RfC A00 = new C55313RfC();

    public C55313RfC() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C55351RgH c55351RgH = C55351RgH.A00;
        QMo qMo = new QMo();
        RZ2 rz2 = new RZ2();
        rz2.A00 = qMo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c55351RgH.invoke(rz2);
        C55394RhA c55394RhAA00 = RZH.A00(rz2);
        C55388Rh4 c55388Rh4 = new C55388Rh4();
        c55388Rh4.A00 = c55394RhAA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55388Rh4;
    }
}
