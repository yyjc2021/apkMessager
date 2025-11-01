package p000X;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.R6h */
/* loaded from: classes10.dex */
public final class C54448R6h implements InterfaceC55993Rtu {
    public Handler A00;
    public QYK A01;
    public InterfaceC56158Rwx A02;
    public QjH A03;
    public C54448R6h A04;
    public C54448R6h A05;
    public QMX A06;
    public C53537QNc A07;

    public C54448R6h(QYK qyk, InterfaceC56158Rwx interfaceC56158Rwx, QjH qjH) {
        QMX qmx = new QMX();
        C53537QNc c53537QNc = new C53537QNc();
        c53537QNc.A01 = AbstractC36435HSq.A0f();
        c53537QNc.A00 = AbstractC36435HSq.A0f();
        c53537QNc.A02 = qyk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = qyk;
        this.A03 = qjH;
        this.A00 = qjH.A00;
        this.A06 = qmx;
        this.A07 = c53537QNc;
        this.A02 = interfaceC56158Rwx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC55993Rtu
    public void A65(InterfaceC56016RuM interfaceC56016RuM, int i) {
        C53537QNc c53537QNc = this.A07;
        QjH qjH = this.A03;
        C53537QNc.A00(qjH, c53537QNc, i).A01(qjH, interfaceC56016RuM);
        InterfaceC56158Rwx interfaceC56158Rwx = this.A02;
        if (interfaceC56158Rwx != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            AbstractC44810L6p.A1M("output_index", mapA0w, i);
            mapA0w.put("output_class", AnonymousClass001.A0X(interfaceC56016RuM));
            interfaceC56158Rwx.Bg6(AbstractC165597oP.A00(597), "MediaGraphIOImpl", mapA0w, AbstractC165607oQ.A06(this));
        }
    }

    @Override // p000X.InterfaceC55993Rtu
    public int AqG() {
        R6A r6a = (R6A) this.A07.A00.get(0);
        if (r6a != null) {
            return r6a.A04.A00.size();
        }
        return 0;
    }

    @Override // p000X.InterfaceC55993Rtu
    public List AqH() {
        R6A r6a = (R6A) this.A07.A00.get(0);
        if (r6a != null) {
            return r6a.A04.A00;
        }
        throw AbstractC50864Ofz.A11("GlOutput not set ", 0);
    }

    @Override // p000X.InterfaceC55993Rtu
    public /* bridge */ /* synthetic */ C54448R6h Arz() {
        C54448R6h c54448R6h = this.A05;
        if (c54448R6h != null) {
            return c54448R6h;
        }
        QYK qyk = this.A01;
        QjH qjH = this.A03;
        QMX qmx = new QMX();
        C53537QNc c53537QNc = this.A07;
        C54448R6h c54448R6h2 = new C54448R6h();
        c54448R6h2.A01 = qyk;
        c54448R6h2.A03 = qjH;
        c54448R6h2.A00 = qjH.A00;
        c54448R6h2.A06 = qmx;
        c54448R6h2.A07 = c53537QNc;
        c54448R6h2.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c54448R6h2;
        return c54448R6h2;
    }

    @Override // p000X.InterfaceC55993Rtu
    public InterfaceC55999Ru2 AtE(int i) {
        return this.A06.A00(AbstractC10760Rg.A0V("input_", i)).A00(null);
    }

    @Override // p000X.InterfaceC55993Rtu
    public void Com(int i, Object obj) {
        R6A r6a = (R6A) this.A07.A00.get(i);
        if (r6a != null) {
            r6a.A03(obj);
        }
        InterfaceC56158Rwx interfaceC56158Rwx = this.A02;
        if (interfaceC56158Rwx != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            AbstractC44810L6p.A1M("output_index", mapA0w, i);
            interfaceC56158Rwx.Bg6(AbstractC165597oP.A00(599), "MediaGraphIOImpl", mapA0w, AbstractC165607oQ.A06(this));
        }
    }

    @Override // p000X.InterfaceC55993Rtu
    public void CvN(InterfaceC55999Ru2 interfaceC55999Ru2) {
        this.A07.A01(interfaceC55999Ru2, null);
    }

    @Override // p000X.InterfaceC55993Rtu
    public void D04(R6B r6b, int i) {
        D05(r6b, AbstractC10760Rg.A0V("input_", i));
    }

    @Override // p000X.InterfaceC55993Rtu
    public void D05(R6B r6b, String str) {
        QMX qmx = this.A06;
        QjH qjH = this.A03;
        Handler handler = this.A00;
        if (qmx.A00.get(str) != r6b) {
            if (handler.getLooper() == Looper.myLooper()) {
                ConcurrentHashMap concurrentHashMap = qmx.A00;
                Object obj = concurrentHashMap.get(str);
                if (obj instanceof InterfaceC55910RsC) {
                    qjH.A04((InterfaceC55910RsC) obj);
                }
                if (r6b instanceof InterfaceC55910RsC) {
                    qjH.A03(r6b);
                }
                if (r6b == null) {
                    concurrentHashMap.remove(str);
                } else {
                    concurrentHashMap.put(str, r6b);
                }
            } else {
                handler.post(new RunnableC54956RUj(qjH, qmx, r6b, str));
            }
        }
        InterfaceC56158Rwx interfaceC56158Rwx = this.A02;
        if (interfaceC56158Rwx != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("input_index", str);
            interfaceC56158Rwx.Bg6(AbstractC165597oP.A00(596), "MediaGraphIOImpl", mapA0w, AbstractC165607oQ.A06(this));
        }
    }

    @Override // p000X.InterfaceC55993Rtu
    public void release() {
        QMX qmx = this.A06;
        QjH qjH = this.A03;
        ConcurrentHashMap concurrentHashMap = qmx.A00;
        Iterator itA11 = AnonymousClass001.A11(concurrentHashMap);
        while (itA11.hasNext()) {
            Object next = itA11.next();
            if (next instanceof InterfaceC55910RsC) {
                qjH.A04((InterfaceC55910RsC) next);
            }
        }
        concurrentHashMap.clear();
        C53537QNc c53537QNc = this.A07;
        int i = 0;
        while (true) {
            SparseArray sparseArray = c53537QNc.A00;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            }
            R6A r6a = (R6A) sparseArray.valueAt(i);
            if (r6a != null) {
                if (qjH.A0A.A00.contains(r6a)) {
                    qjH.A04(r6a);
                }
                for (Object obj : r6a.A04.A00) {
                    if (obj instanceof InterfaceC55910RsC) {
                        qjH.A04((InterfaceC55910RsC) obj);
                    }
                }
            }
            i++;
        }
    }
}
