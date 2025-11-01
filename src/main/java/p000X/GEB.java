package p000X;

import com.google.common.base.Throwables;
import java.io.ByteArrayInputStream;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GEB {
    public Object A00;
    public boolean A01;
    public C4EB A02;
    public final C0NH A03;
    public final C81243pv A04;
    public final String A05;
    public final C49Y A06;
    public final C0Js A07;

    public GEB(C49Y c49y, C0NH c0nh, C0Js c0Js, C81243pv c81243pv, String str) {
        this.A05 = str;
        this.A06 = c49y;
        this.A07 = c0Js;
        this.A04 = c81243pv;
        this.A03 = c0nh;
    }

    public Object A00() {
        if (this instanceof FAq) {
            return ((FAq) this).A00.CjO();
        }
        FAr fAr = (FAr) this;
        return fAr.A00.CjP(fAr.A01);
    }

    public void A01() {
        EGR egr = new EGR(this, 22);
        C1Dq c1Dq = new C1Dq((C4DX) this.A06);
        c1Dq.A05(egr, C18M.A00(1158));
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(c1Dq, egr, AnonymousClass000.A00(63));
        this.A02 = c28301DrA0N;
        c28301DrA0N.Cm1();
    }

    public void A02() {
        C4EB c4eb = this.A02;
        if (c4eb != null) {
            c4eb.DGl();
            this.A02 = null;
        }
    }

    public void A03(byte[] bArr) {
        if (this instanceof FAq) {
            ((FAq) this).A00.D2d(bArr);
            return;
        }
        FAr fAr = (FAr) this;
        try {
            C58952lF c58952lF = new C58952lF();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            C5GC.A00(c58952lF.B82(new C58972lH(byteArrayInputStream)));
            int length = bArr.length - byteArrayInputStream.available();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            fAr.A01 = fAr.A00.ANu(bArr, length);
        } catch (C79233mE e) {
            Throwables.propagate(e);
            throw C0RU.createAndThrow();
        }
    }

    public boolean A04() {
        if (this instanceof FAq) {
            return ((FAq) this).A00.BXD();
        }
        FAr fAr = (FAr) this;
        return fAr.A00.BXE(fAr.A01);
    }

    public synchronized boolean A05(long j) {
        C0Js c0Js = this.A07;
        long jNow = c0Js.now() + j;
        long jNow2 = c0Js.now();
        while (true) {
            long j2 = jNow - jNow2;
            if (j2 <= 0 || this.A00 != null || this.A01) {
                break;
            }
            wait(j2);
            jNow2 = c0Js.now();
        }
        return AnonymousClass001.A1S(this.A00);
    }
}
