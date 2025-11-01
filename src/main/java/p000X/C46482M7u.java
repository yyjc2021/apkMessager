package p000X;

import android.content.Context;
import android.os.Looper;
import redex.C$StoreFenceHelper;

/* renamed from: X.M7u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46482M7u extends L7I {
    @Override // p000X.L7I
    public final /* bridge */ /* synthetic */ InterfaceC880048b A01(Context context, Looper looper, C4H9 c4h9, InterfaceC881648u interfaceC881648u, C34951f2 c34951f2, Object obj) {
        C46496M8l c46496M8l = new C46496M8l(context, looper, c4h9, interfaceC881648u, c34951f2, 45);
        c46496M8l.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46496M8l;
    }
}
