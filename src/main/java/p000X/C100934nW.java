package p000X;

import android.database.Cursor;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.4nW */
/* loaded from: classes4.dex */
public final class C100934nW implements InterfaceC36432HSm {
    public static final String[] A04 = (String[]) C1AF.A02(C100944nX.A1O, C100954nY.A16);
    public Cursor A00;
    public C100944nX A01;
    public JTL A02;
    public C100954nY A03;

    public C7Q0 A00() {
        if (!this.A00.moveToNext()) {
            return null;
        }
        C100944nX c100944nX = this.A01;
        JTL jtl = this.A02;
        C2MQ c2mqA01 = c100944nX.A01(jtl);
        c100944nX.A02(jtl, c2mqA01);
        this.A03.A00(jtl, c2mqA01);
        ThreadSummary threadSummary = new ThreadSummary(c2mqA01);
        long j = jtl.A01.getLong(c100944nX.A0U);
        C7Q0 c7q0 = new C7Q0();
        c7q0.A01 = threadSummary;
        c7q0.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7q0;
    }

    @Override // p000X.InterfaceC36432HSm
    public ThreadSummary BlU() {
        C7Q0 c7q0A00 = A00();
        if (c7q0A00 != null) {
            return c7q0A00.A01;
        }
        return null;
    }

    @Override // p000X.InterfaceC36432HSm, java.lang.AutoCloseable
    public void close() {
        this.A00.close();
    }
}
