package p000X;

import com.facebook.messaging.sharing.broadcastflow.model.BatchOperationState;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes7.dex */
public final class GQT {
    public G6C A00;
    public C33940FyV A01;
    public final ReentrantLock A02 = new ReentrantLock();

    public GQT() {
        G6B g6b = new G6B();
        g6b.A0s = true;
        g6b.A0O = ImmutableList.m410of();
        g6b.A09 = new C35453GsX();
        g6b.A0P = ImmutableList.m410of();
        g6b.A0H = EnumC32454FKw.UNSET;
        g6b.A0d = "";
        g6b.A0N = ImmutableList.m410of();
        g6b.A0L = ImmutableList.m410of();
        g6b.A0I = new SendButtonStates();
        g6b.A08 = BatchOperationState.NONE;
        g6b.A0F = new C33932FyL();
        g6b.A0U = "";
        g6b.A0h = true;
        g6b.A0k = false;
        g6b.A0R = RegularImmutableSet.A05;
        g6b.A06 = null;
        g6b.A07 = null;
        g6b.A0c = null;
        g6b.A0V = null;
        g6b.A0S = null;
        g6b.A0x = true;
        g6b.A0E = null;
        g6b.A0Q = RegularImmutableMap.A03;
        g6b.A0J = EnumC32463FLf.A0E;
        g6b.A0e = "";
        g6b.A0M = ImmutableList.m410of();
        g6b.A0l = false;
        g6b.A0j = false;
        g6b.A01 = 0;
        g6b.A0D = null;
        this.A00 = new G6C(g6b);
    }

    public static G6B A00(EW4 ew4, Object obj) {
        Preconditions.checkNotNull(obj);
        return ew4.A0G.A02();
    }

    public static void A01(G6B g6b, GQT gqt) {
        gqt.A03(new G6C(g6b));
    }

    public G6B A02() {
        this.A02.lock();
        G6C g6c = this.A00;
        G6B g6b = new G6B();
        g6b.A0s = g6c.A0s;
        g6b.A09 = g6c.A09;
        g6b.A0O = g6c.A0O;
        g6b.A0M = g6c.A0M;
        g6b.A0Y = g6c.A0Y;
        g6b.A0P = g6c.A0P;
        g6b.A0H = g6c.A0H;
        g6b.A0d = g6c.A0d;
        g6b.A0N = g6c.A0N;
        g6b.A0L = g6c.A0L;
        g6b.A0I = g6c.A0I;
        g6b.A08 = g6c.A08;
        g6b.A0F = g6c.A0F;
        g6b.A0U = g6c.A0U;
        g6b.A0h = g6c.A0h;
        g6b.A0k = g6c.A0k;
        g6b.A04 = g6c.A04;
        g6b.A0R = g6c.A0R;
        g6b.A06 = g6c.A06;
        g6b.A07 = g6c.A07;
        g6b.A0c = g6c.A0c;
        g6b.A0o = g6c.A0o;
        g6b.A0V = g6c.A0V;
        g6b.A0S = g6c.A0S;
        g6b.A0x = g6c.A0x;
        g6b.A0T = g6c.A0T;
        g6b.A0E = g6c.A0E;
        g6b.A0w = g6c.A0w;
        g6b.A0t = g6c.A0t;
        g6b.A0i = g6c.A0i;
        g6b.A00 = g6c.A00;
        g6b.A02 = g6c.A02;
        g6b.A0a = g6c.A0a;
        g6b.A0Z = g6c.A0Z;
        g6b.A05 = g6c.A05;
        g6b.A0G = g6c.A0G;
        g6b.A0f = g6c.A0f;
        g6b.A0Q = g6c.A0Q;
        g6b.A0J = g6c.A0J;
        g6b.A0e = g6c.A0e;
        g6b.A0b = g6c.A0b;
        g6b.A0W = g6c.A0W;
        g6b.A0A = g6c.A0A;
        g6b.A0p = g6c.A0p;
        g6b.A0r = g6c.A0r;
        g6b.A0C = g6c.A0C;
        g6b.A0u = g6c.A0u;
        g6b.A0v = g6c.A0v;
        g6b.A0X = g6c.A0X;
        g6b.A0n = g6c.A0n;
        g6b.A0l = g6c.A0l;
        g6b.A0m = g6c.A0m;
        g6b.A0j = g6c.A0j;
        g6b.A01 = g6c.A01;
        g6b.A0K = g6c.A0K;
        g6b.A0B = g6c.A0B;
        g6b.A03 = g6c.A03;
        g6b.A0D = g6c.A0D;
        g6b.A0q = g6c.A0q;
        g6b.A0g = g6c.A0g;
        return g6b;
    }

    public void A03(G6C g6c) {
        this.A00 = g6c;
        this.A02.unlock();
        C33940FyV c33940FyV = this.A01;
        if (c33940FyV != null) {
            GQ0 gq0 = c33940FyV.A00;
            ECF.A0M(gq0.A03).A06(new HB7(gq0));
        }
    }
}
