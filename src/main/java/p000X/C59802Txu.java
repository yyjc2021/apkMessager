package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59802Txu implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;
    public InterfaceC12750aj A03;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        Context context = (Context) this.A02.get();
        InterfaceC60209UDo interfaceC60209UDo = (InterfaceC60209UDo) this.A03.get();
        SZe sZe = (SZe) this.A01.get();
        this.A00.get();
        C59370TnA c59370TnA = new C59370TnA();
        c59370TnA.A00 = context;
        c59370TnA.A02 = interfaceC60209UDo;
        c59370TnA.A01 = sZe;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59370TnA;
    }
}
