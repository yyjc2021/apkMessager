package p000X;

import android.database.Cursor;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AC7 implements InterfaceC36432HSm {
    public static final String[] A05;
    public static final String[] A06;
    public Cursor A00;
    public C100944nX A01;
    public JTL A02;
    public C100954nY A03;
    public C100974na A04;

    static {
        String[] strArr = (String[]) C1AF.A02(C100944nX.A1O, C100954nY.A16);
        A06 = strArr;
        A05 = (String[]) C1AF.A02(strArr, C100974na.A0C);
    }

    public C7Q0 A00() {
        if (!this.A00.moveToNext()) {
            return null;
        }
        C100944nX c100944nX = this.A01;
        JTL jtl = this.A02;
        C2MQ c2mqA01 = c100944nX.A01(jtl);
        c100944nX.A02(jtl, c2mqA01);
        this.A03.A00(jtl, c2mqA01);
        this.A04.A00(jtl, c2mqA01);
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
