package p000X;

import android.content.Context;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59807Txz implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;
    public InterfaceC12750aj A03;
    public InterfaceC12750aj A04;
    public InterfaceC12750aj A05;
    public InterfaceC12750aj A06;
    public InterfaceC12750aj A07;
    public InterfaceC12750aj A08;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        Context context = (Context) this.A03.get();
        InterfaceC60110U8l interfaceC60110U8l = (InterfaceC60110U8l) this.A00.get();
        InterfaceC60209UDo interfaceC60209UDo = (InterfaceC60209UDo) this.A04.get();
        InterfaceC60113U8o interfaceC60113U8o = (InterfaceC60113U8o) this.A08.get();
        Executor executor = (Executor) this.A05.get();
        U74 u74 = (U74) this.A06.get();
        InterfaceC60115U8q interfaceC60115U8q = (InterfaceC60115U8q) this.A02.get();
        InterfaceC60115U8q interfaceC60115U8q2 = (InterfaceC60115U8q) this.A07.get();
        InterfaceC60114U8p interfaceC60114U8p = (InterfaceC60114U8p) this.A01.get();
        C57206Sio c57206Sio = new C57206Sio();
        c57206Sio.A00 = context;
        c57206Sio.A01 = interfaceC60110U8l;
        c57206Sio.A04 = interfaceC60209UDo;
        c57206Sio.A02 = interfaceC60113U8o;
        c57206Sio.A08 = executor;
        c57206Sio.A05 = u74;
        c57206Sio.A06 = interfaceC60115U8q;
        c57206Sio.A07 = interfaceC60115U8q2;
        c57206Sio.A03 = interfaceC60114U8p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57206Sio;
    }
}
