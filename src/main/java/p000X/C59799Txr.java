package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59799Txr implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        Context context = (Context) this.A00.get();
        C57150Sh3 c57150Sh3 = (C57150Sh3) this.A01.get();
        C57131Sfl c57131Sfl = new C57131Sfl();
        c57131Sfl.A01 = null;
        c57131Sfl.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Tn7 tn7 = new Tn7();
        tn7.A02 = AnonymousClass001.A0w();
        tn7.A01 = c57131Sfl;
        tn7.A00 = c57150Sh3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tn7;
    }
}
