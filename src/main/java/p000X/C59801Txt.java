package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59801Txt implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        Context context = (Context) this.A00.get();
        String strA00 = InterfaceC12750aj.A00(this.A01);
        int iA01 = AnonymousClass001.A01(this.A02.get());
        C56347S2c c56347S2c = new C56347S2c(context, strA00, null, iA01);
        c56347S2c.A01 = false;
        c56347S2c.A00 = iA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56347S2c;
    }
}
