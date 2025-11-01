package p000X;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R63 implements InterfaceC55992Rtt {
    public C8DN A00;
    public AbstractC51048OjA A01;
    public InterfaceC55907Rs9 A02;
    public QH2 A03;
    public InterfaceC55802Rpw A04;
    public C53584QPs A05;
    public C52453Pnd A06;
    public C8DN A07;
    public boolean A08;

    @Override // p000X.InterfaceC55992Rtt
    public void AUb() {
        GLES20.glFinish();
    }

    @Override // p000X.InterfaceC55992Rtt
    public C8DN Akx() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55992Rtt
    public C8DN Aky() {
        C8DN c8dn = this.A00;
        if (0 == (c8dn.A00 & 32)) {
            return c8dn;
        }
        C8DN c8dn2 = this.A07;
        if (c8dn2 != null) {
            return c8dn2;
        }
        QH2 qh2 = this.A03;
        Object objA0t = AbstractC50864Ofz.A0t(qh2, QH2.A02, QX0.A05);
        Object obj = qh2.A00.get(QH2.A09);
        AnonymousClass066.A00(obj);
        C24750yX.A0C(obj);
        C8DN c8dnA02 = C8DM.A02(objA0t, AnonymousClass001.A01(obj));
        C24750yX.A0K(c8dnA02, "null cannot be cast to non-null type com.facebook.gl.EGLCore<android.opengl.EGLContext>");
        c8dnA02.A0C(c8dn, 5);
        this.A07 = c8dnA02;
        return c8dnA02;
    }

    @Override // p000X.InterfaceC55992Rtt
    public InterfaceC55907Rs9 B7k() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55992Rtt
    public C53584QPs B9n() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55992Rtt
    public C52453Pnd BHD() {
        return this.A06;
    }

    @Override // p000X.InterfaceC55992Rtt
    public InterfaceC55802Rpw BIj() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55992Rtt
    public void flush() {
        GLES20.glFlush();
    }

    @Override // p000X.InterfaceC55992Rtt
    public void makeCurrent() {
        if (this.A08) {
            return;
        }
        this.A01.A05();
    }

    @Override // p000X.InterfaceC55992Rtt
    public void release() {
        if (this.A08) {
            return;
        }
        this.A08 = true;
        C53584QPs c53584QPs = this.A05;
        QKQ qkq = c53584QPs.A03;
        if (qkq != null) {
            Map map = qkq.A02;
            Iterator itA0u = C18O.A0u(map);
            while (itA0u.hasNext()) {
                ((C51047Oj9) itA0u.next()).A02();
            }
            map.clear();
        }
        HashMap map2 = c53584QPs.A04;
        Iterator itA10 = AnonymousClass001.A10(map2);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            ((InterfaceC55910RsC) entryA13.getValue()).AO1();
            ((InterfaceC55910RsC) entryA13.getValue()).release();
        }
        map2.clear();
        c53584QPs.A00 = null;
        C8DN c8dn = this.A00;
        c8dn.A09();
        this.A01.A02();
        c8dn.A0A();
        C8DN c8dn2 = this.A07;
        if (c8dn2 != null) {
            c8dn2.A0A();
        }
    }
}
