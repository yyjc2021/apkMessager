package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tnh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59400Tnh implements InterfaceC89484Fk {
    public static final /* synthetic */ C59400Tnh A00 = new C59400Tnh();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        TCG tcg = (TCG) c49z.A02(TCG.class);
        C57110Sed c57110Sed = new C57110Sed();
        c57110Sed.A00 = tcg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57110Sed;
    }
}
