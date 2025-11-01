package p000X;

import android.content.Context;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qzk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54290Qzk implements C6LM {
    public InterfaceC55596RlJ A00;
    public final C52632Pqe A01;

    public C54290Qzk(Context context) {
        C54234Qym c54234Qym = new C54234Qym();
        C54233Qyl c54233Qyl = new C54233Qyl();
        c54233Qyl.A00 = context.getApplicationContext();
        c54233Qyl.A01 = c54234Qym;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC56065RvF interfaceC56065RvF = InterfaceC56065RvF.A00;
        this.A00 = c54233Qyl;
        C52632Pqe c52632Pqe = new C52632Pqe();
        c52632Pqe.A01 = interfaceC56065RvF;
        HashMap mapA0w = AnonymousClass001.A0w();
        c52632Pqe.A03 = mapA0w;
        c52632Pqe.A04 = AnonymousClass001.A0x();
        c52632Pqe.A02 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c52632Pqe;
        if (c54233Qyl != c52632Pqe.A00) {
            c52632Pqe.A00 = c54233Qyl;
            mapA0w.clear();
            c52632Pqe.A02.clear();
        }
    }
}
