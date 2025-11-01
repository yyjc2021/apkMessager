package p000X;

import android.os.Handler;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tcc */
/* loaded from: classes11.dex */
public final class C58784Tcc implements InterfaceC89374Eu {
    public static volatile C58784Tcc A08;
    public int A00;
    public long A01;
    public Handler A02;
    public Runnable A03;
    public Map A04;
    public Set A05;
    public Set A06;
    public boolean A07;

    public static synchronized C58784Tcc A00(Handler handler, int i, long j, boolean z) {
        if (A08 == null) {
            C58784Tcc c58784Tcc = new C58784Tcc();
            Tt3 tt3 = new Tt3(c58784Tcc);
            c58784Tcc.A03 = tt3;
            c58784Tcc.A04 = AnonymousClass001.A0w();
            c58784Tcc.A05 = AnonymousClass001.A0x();
            c58784Tcc.A06 = AnonymousClass001.A0x();
            c58784Tcc.A02 = handler;
            c58784Tcc.A01 = j;
            c58784Tcc.A00 = i;
            handler.postDelayed(tt3, j);
            c58784Tcc.A07 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A08 = c58784Tcc;
        }
        return A08;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0053  */
    @Override // p000X.InterfaceC89374Eu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean Bbx(String str) {
        boolean z;
        Map map = this.A04;
        C57157ShA c57157ShA = (C57157ShA) map.get(str);
        if (c57157ShA == null) {
            int i = this.A00;
            c57157ShA = new C57157ShA();
            c57157ShA.A03 = str;
            c57157ShA.A02 = new C106694zk(C17980lP.A00, i, 1000L);
            c57157ShA.A00 = 0;
            c57157ShA.A01 = 0;
            map.put(str, c57157ShA);
        }
        c57157ShA.A00++;
        boolean zA00 = c57157ShA.A02.A00();
        boolean z2 = !zA00;
        if (!zA00) {
            c57157ShA.A01++;
        }
        if (z2 && !this.A06.contains(str)) {
            this.A05.add(c57157ShA);
        }
        if (this.A07) {
            z = z2;
        }
        return z;
    }
}
