package p000X;

import android.content.Context;
import android.database.Cursor;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.4nZ */
/* loaded from: classes4.dex */
public final class C100964nZ implements InterfaceC36432HSm {
    public static final String[] A05 = (String[]) C1AF.A02(C100944nX.A1O, C100974na.A0C);
    public Context A00;
    public Cursor A01;
    public C100944nX A02;
    public JTL A03;
    public C100974na A04;

    @Override // p000X.InterfaceC36432HSm
    public ThreadSummary BlU() {
        if (!this.A01.moveToNext()) {
            return null;
        }
        C100944nX c100944nX = this.A02;
        JTL jtl = this.A03;
        C2MQ c2mqA01 = c100944nX.A01(jtl);
        c100944nX.A02(jtl, c2mqA01);
        this.A04.A00(jtl, c2mqA01);
        ThreadSummary threadSummary = new ThreadSummary(c2mqA01);
        jtl.A01.getLong(c100944nX.A0U);
        return threadSummary;
    }

    @Override // p000X.InterfaceC36432HSm, java.lang.AutoCloseable
    public void close() {
        this.A01.close();
    }
}
