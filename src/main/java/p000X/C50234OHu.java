package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.OHu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50234OHu implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3029$t;
    public final Object A00;
    public final String A01;

    public C50234OHu(C5KH c5kh, String str, int i) {
        this.f3029$t = i;
        this.A00 = c5kh;
        this.A01 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f3029$t;
        InterfaceC50857OfT interfaceC50857OfTCfC = ((C5KH) this.A00).CfC(this.A01);
        if (i == 0) {
            AbstractC103134ru.A00(interfaceC50857OfTCfC, "PRAGMA query_only = 1");
        }
        return interfaceC50857OfTCfC;
    }
}
