package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KoK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43967KoK extends C0RQ implements Function1 {
    public static final C43967KoK A00 = new C43967KoK();

    public C43967KoK() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C10610Qo c10610Qo = (C10610Qo) obj;
        C24750yX.A0G(c10610Qo, 0);
        int i = c10610Qo.A02().A00;
        int i2 = c10610Qo.A02().A01;
        String strA0w = C18N.A0w(c10610Qo.A01(), 3);
        C24750yX.A0G(strA0w, 3);
        C40328J9x c40328J9x = new C40328J9x();
        c40328J9x.A01 = i;
        c40328J9x.A00 = i2;
        c40328J9x.A02 = strA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40328J9x;
    }
}
