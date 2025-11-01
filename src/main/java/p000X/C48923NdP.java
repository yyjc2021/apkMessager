package p000X;

import android.content.Context;
import android.os.PowerManager;
import java.util.concurrent.Executor;

/* renamed from: X.NdP */
/* loaded from: classes9.dex */
public final class C48923NdP implements InterfaceC21925Acj, ORE {
    public int A00;
    public int A01;
    public Context A02;
    public PowerManager.WakeLock A03;
    public C5KQ A04;
    public C48920NdM A05;
    public C102814r1 A06;
    public C103674t1 A07;
    public Object A08;
    public Executor A09;
    public Executor A0A;
    public AbstractC63382tr A0B;
    public boolean A0C;
    public volatile InterfaceC880948m A0D;

    static {
        C101804pE.A00("DelayMetCommandHandler");
    }

    public static void A00(C48923NdP c48923NdP) {
        synchronized (c48923NdP.A08) {
            if (c48923NdP.A0D != null) {
                c48923NdP.A0D.ADv(null);
            }
            c48923NdP.A05.A08.A00(c48923NdP.A07);
            PowerManager.WakeLock wakeLock = c48923NdP.A03;
            if (wakeLock != null && wakeLock.isHeld()) {
                C101804pE.A01();
                C0HT.A01(c48923NdP.A03);
            }
        }
    }

    @Override // p000X.InterfaceC21925Acj
    public void Bxk(MMO workSpec, C101824pG state) {
        this.A0A.execute(workSpec instanceof C111395Kh ? new RunnableC49975O6v(this) : new RunnableC49974O6u(this));
    }
}
