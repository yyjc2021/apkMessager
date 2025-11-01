package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.Qq0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54137Qq0 implements Handler.Callback {
    public InterfaceC56156Rwv A00;
    public final Handler A01;
    public final SparseArray A02 = AbstractC36435HSq.A0f();
    public final QjH A03;
    public final InterfaceC55994Rtv A04;
    public final boolean A05;
    public final QYK A06;

    public C54137Qq0(QYK qyk, QjH qjH, InterfaceC55994Rtv interfaceC55994Rtv, boolean z) {
        Handler handler = new Handler(qjH.A00.getLooper(), this);
        this.A01 = handler;
        this.A03 = qjH;
        this.A04 = interfaceC55994Rtv;
        interfaceC55994Rtv.CE0(this);
        this.A06 = qyk;
        this.A05 = z;
        Thread threadA0x = AbstractC50863Ofy.A0x(handler);
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(this);
        C54992RWa c54992RWa = new C54992RWa();
        c54992RWa.A00 = weakReferenceA1C;
        threadA0x.setUncaughtExceptionHandler(c54992RWa);
    }

    private void A00(InterfaceC56156Rwv interfaceC56156Rwv) {
        InterfaceC56156Rwv interfaceC56156Rwv2 = this.A00;
        if (interfaceC56156Rwv2 != interfaceC56156Rwv) {
            if (interfaceC56156Rwv2 != null) {
                this.A03.A04(interfaceC56156Rwv2);
            }
            this.A00 = interfaceC56156Rwv;
            if (interfaceC56156Rwv != null) {
                this.A03.A03(interfaceC56156Rwv);
            }
            InterfaceC56156Rwv interfaceC56156Rwv3 = this.A00;
            if (interfaceC56156Rwv3 != null) {
                SparseArray sparseArray = this.A02;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    int iKeyAt = sparseArray.keyAt(i);
                    Object objValueAt = sparseArray.valueAt(i);
                    C06D.A02(objValueAt);
                    C52643Pqp c52643Pqp = (C52643Pqp) objValueAt;
                    interfaceC56156Rwv3.DIl(iKeyAt, c52643Pqp.A01, c52643Pqp.A00, c52643Pqp.A03, c52643Pqp.A02, c52643Pqp.A04);
                }
            }
        }
    }

    public void A01(int i, int i2, int i3, int i4, int i5, boolean z) {
        SparseArray sparseArray = this.A02;
        C52643Pqp c52643Pqp = new C52643Pqp();
        c52643Pqp.A01 = i2;
        c52643Pqp.A00 = i3;
        c52643Pqp.A03 = i4;
        c52643Pqp.A02 = i5;
        c52643Pqp.A04 = z;
        sparseArray.put(i, c52643Pqp);
        InterfaceC56156Rwv interfaceC56156Rwv = this.A00;
        if (interfaceC56156Rwv != null) {
            try {
                interfaceC56156Rwv.DIl(i, i2, i3, i4, i5, z);
            } catch (Exception e) {
                this.A04.CE5(e);
            }
        }
    }

    public void A02(InterfaceC56156Rwv interfaceC56156Rwv) {
        Handler handler = this.A01;
        if (handler.getLooper() != Looper.myLooper()) {
            handler.sendMessage(Message.obtain(this.A03.A00, 4, interfaceC56156Rwv));
        } else {
            A00(interfaceC56156Rwv);
        }
    }

    public void A03(InterfaceC55984Rtl interfaceC55984Rtl, Long l) {
        if (this.A01.getLooper() != Looper.myLooper()) {
            this.A06.A00(PhV.A0n);
            throw AnonymousClass001.A0P("render() can be only called if you already are in the render thread");
        }
        if (!this.A03.A05()) {
            this.A06.A00(PhV.A0m);
            this.A04.CE8();
            return;
        }
        InterfaceC55994Rtv interfaceC55994Rtv = this.A04;
        interfaceC55994Rtv.CEB();
        try {
            try {
                AbstractC53794QbQ.A01("MediaGraphHost.mMediaGraph.render()");
                InterfaceC56156Rwv interfaceC56156Rwv = this.A00;
                C06D.A02(interfaceC56156Rwv);
                interfaceC56156Rwv.Cps(interfaceC55984Rtl.AyT(), l);
                AbstractC53794QbQ.A00();
                AbstractC53794QbQ.A01("MediaGraphHost.mMediaGraph.render().listeners()");
                interfaceC55994Rtv.CE6();
            } catch (Exception e) {
                interfaceC55994Rtv.CE5(e);
            }
        } finally {
            AbstractC53794QbQ.A00();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i;
        int i2 = message.what;
        if (i2 != 1) {
            if (i2 == 2) {
                this.A04.CE2(this);
                QjH qjH = this.A03;
                if (qjH.A0G) {
                    qjH.A0G = false;
                    qjH.A02();
                }
                synchronized (qjH.A0B) {
                    if (qjH.A0D) {
                        QjH.A00(qjH);
                    }
                }
                return false;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    return false;
                }
                A00((InterfaceC56156Rwv) message.obj);
                return false;
            }
            InterfaceC55994Rtv interfaceC55994Rtv = this.A04;
            interfaceC55994Rtv.CE4(this);
            QjH qjH2 = this.A03;
            synchronized (qjH2.A0B) {
                QjH.A00(qjH2);
                C8F9 c8f9 = qjH2.A0A;
                List list = c8f9.A00;
                c8f9.A00();
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((InterfaceC55910RsC) list.get(i3)).release();
                }
            }
            this.A00 = null;
            interfaceC55994Rtv.CE3();
            return false;
        }
        QjH qjH3 = this.A03;
        synchronized (qjH3.A0B) {
            AnonymousClass066.A00(qjH3.A0E);
            if (qjH3.A0F == null) {
                QjH qjH4 = (QjH) QjH.A0I.get(qjH3.A00.getLooper());
                if (qjH4 != null) {
                    QjH.A00(qjH4);
                }
                AnonymousClass066.A00(qjH3.A0E);
                if (qjH3.A0F == null) {
                    try {
                        InterfaceC55681Rmi interfaceC55681Rmi = qjH3.A08;
                        Context context = qjH3.A03;
                        QH2 qh2 = qjH3.A07;
                        C8DN c8dn = qjH3.A05;
                        InterfaceC55992Rtt interfaceC55992RttAJI = interfaceC55681Rmi.AJI(context, c8dn, qjH3.A06, qh2, qjH3);
                        qjH3.A0F = interfaceC55992RttAJI;
                        List list2 = qjH3.A0A.A00;
                        int size2 = list2.size();
                        for (int i4 = 0; i4 < size2; i4++) {
                            try {
                                ((InterfaceC55910RsC) list2.get(i4)).AAP(interfaceC55992RttAJI);
                            } catch (Throwable th) {
                                C55178Rbr.A00(qjH3, "GlHostImpl.attachGlElement() failed.", th);
                            }
                        }
                        int i5 = c8dn.A01;
                        if (qjH3.A0C && i5 != (i = qjH3.A02)) {
                            throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i, i5, "Unsupported OpenGL version. Expected is ", " but got "));
                        }
                    } finally {
                        try {
                            this.A04.CED(this);
                            return false;
                        } finally {
                        }
                    }
                }
            }
        }
        this.A04.CED(this);
        return false;
    }
}
