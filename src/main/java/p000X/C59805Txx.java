package p000X;

import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59805Txx implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;
    public InterfaceC12750aj A03;
    public InterfaceC12750aj A04;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        Executor executor = (Executor) this.A02.get();
        InterfaceC60110U8l interfaceC60110U8l = (InterfaceC60110U8l) this.A00.get();
        InterfaceC60113U8o interfaceC60113U8o = (InterfaceC60113U8o) this.A04.get();
        InterfaceC60209UDo interfaceC60209UDo = (InterfaceC60209UDo) this.A01.get();
        U74 u74 = (U74) this.A03.get();
        Tn9 tn9 = new Tn9();
        tn9.A04 = executor;
        tn9.A00 = interfaceC60110U8l;
        tn9.A01 = interfaceC60113U8o;
        tn9.A02 = interfaceC60209UDo;
        tn9.A03 = u74;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tn9;
    }
}
