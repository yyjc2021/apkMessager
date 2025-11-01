package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59800Txs implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        Context context = (Context) this.A00.get();
        InterfaceC60115U8q interfaceC60115U8q = (InterfaceC60115U8q) this.A02.get();
        InterfaceC60115U8q interfaceC60115U8q2 = (InterfaceC60115U8q) this.A01.get();
        C57150Sh3 c57150Sh3 = new C57150Sh3();
        c57150Sh3.A00 = context;
        c57150Sh3.A02 = interfaceC60115U8q;
        c57150Sh3.A01 = interfaceC60115U8q2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57150Sh3;
    }
}
