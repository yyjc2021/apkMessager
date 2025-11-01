package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.K4e, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42350K4e implements InterfaceC90384Js {
    public Context A00;
    public JTF A01;
    public C2DT A02;

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        Context context = this.A00;
        JTF jtf = this.A01;
        C2DT c2dt = this.A02;
        C37854Hyt c37854Hyt = new C37854Hyt(context, null, null);
        c37854Hyt.A01 = c2dt;
        c37854Hyt.A00 = jtf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37854Hyt;
    }
}
