package p000X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8Gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175438Gx {
    public static int A0E;
    public double A01;
    public double A03;
    public C175458Gz A05;
    public boolean A06;
    public C175428Gw A08;
    public final String A0C;
    public final C175448Gy A09 = new C175448Gy();
    public final C175448Gy A0A = new C175448Gy();
    public final C175448Gy A0B = new C175448Gy();
    public boolean A07 = true;
    public double A02 = 0.005d;
    public double A00 = 0.005d;
    public double A04 = 0.0d;
    public final CopyOnWriteArraySet A0D = new CopyOnWriteArraySet();

    public C175438Gx(C175428Gw c175428Gw) {
        this.A08 = c175428Gw;
        int i = A0E;
        A0E = i + 1;
        this.A0C = AbstractC10760Rg.A0V("spring:", i);
        A04(C175458Gz.A02);
    }

    public void A00() {
        C175448Gy c175448Gy = this.A09;
        double d = c175448Gy.A00;
        this.A01 = d;
        this.A0B.A00 = d;
        c175448Gy.A01 = 0.0d;
    }

    public void A01(double d) {
        C175428Gw c175428Gw = this.A08;
        this.A03 = d;
        this.A09.A00 = d;
        c175428Gw.A01(this.A0C);
        Iterator it = this.A0D.iterator();
        while (it.hasNext()) {
            ((InterfaceC60125U9o) it.next()).CVZ(this);
        }
        A00();
    }

    public void A02(double d) {
        if (this.A01 == d && A06()) {
            return;
        }
        C175428Gw c175428Gw = this.A08;
        this.A03 = this.A09.A00;
        this.A01 = d;
        c175428Gw.A01(this.A0C);
        Iterator it = this.A0D.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public void A03(double d) {
        C175448Gy c175448Gy = this.A09;
        if (d != c175448Gy.A01) {
            C175428Gw c175428Gw = this.A08;
            c175448Gy.A01 = d;
            c175428Gw.A01(this.A0C);
        }
    }

    public void A04(C175458Gz c175458Gz) {
        if (c175458Gz == null) {
            throw AnonymousClass001.A0L("springConfig is required");
        }
        this.A05 = c175458Gz;
    }

    public void A05(InterfaceC60125U9o interfaceC60125U9o) {
        if (interfaceC60125U9o == null) {
            throw AnonymousClass001.A0L("newListener is required");
        }
        this.A0D.add(interfaceC60125U9o);
    }

    public boolean A06() {
        C175448Gy c175448Gy = this.A09;
        if (Math.abs(c175448Gy.A01) <= this.A02) {
            return Math.abs(this.A01 - c175448Gy.A00) <= this.A00 || this.A05.A01 == 0.0d;
        }
        return false;
    }
}
