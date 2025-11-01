package p000X;

import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59803Txv implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;
    public InterfaceC12750aj A03;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        Executor executor = (Executor) this.A00.get();
        InterfaceC60209UDo interfaceC60209UDo = (InterfaceC60209UDo) this.A03.get();
        InterfaceC60113U8o interfaceC60113U8o = (InterfaceC60113U8o) this.A02.get();
        U74 u74 = (U74) this.A01.get();
        C57165ShX c57165ShX = new C57165ShX();
        c57165ShX.A03 = executor;
        c57165ShX.A01 = interfaceC60209UDo;
        c57165ShX.A00 = interfaceC60113U8o;
        c57165ShX.A02 = u74;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57165ShX;
    }
}
