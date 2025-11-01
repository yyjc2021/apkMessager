package p000X;

import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ogm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50906Ogm implements InterfaceC55931Rsh {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public InterfaceC55951Rt7 A04;
    public QHP A05;
    public C50924Oh6 A06;
    public C53546QNl A07;
    public C152267Aj A08;
    public String A09;
    public boolean A0A;

    public static final C50924Oh6 A00(C50906Ogm c50906Ogm) {
        C50924Oh6 c50924Oh6 = c50906Ogm.A06;
        if (c50924Oh6 != null) {
            return c50924Oh6;
        }
        C53546QNl c53546QNl = c50906Ogm.A07;
        String str = c50906Ogm.A09;
        C50924Oh6 c50924Oh6A00 = c53546QNl.A00(c50906Ogm.A04, c50906Ogm.A08, str);
        c50906Ogm.A06 = c50924Oh6A00;
        return c50924Oh6A00;
    }

    @Override // p000X.InterfaceC55931Rsh
    public void AFX() {
        C50924Oh6 c50924Oh6A00 = A00(this);
        if (c50924Oh6A00 != null) {
            String str = this.A09;
            C24750yX.A0G(str, 0);
            ConcurrentHashMap concurrentHashMap = C53546QNl.A03;
            Date date = new Date();
            PnN pnN = new PnN();
            pnN.A00 = c50924Oh6A00;
            pnN.A01 = date;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            concurrentHashMap.put(str, pnN);
        }
        this.A06 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0102 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55931Rsh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2D2 AbX(int i, int i2, int i3) {
        Iterator it;
        C2D2 c2d2A07;
        Integer num;
        boolean z = this.A0A;
        int i4 = this.A01;
        int i5 = this.A00;
        if (z && (i2 < i4 || i3 < i5)) {
            double d = i4 / i5;
            if (i3 > i2) {
                if (i3 > i5) {
                    i3 = i5;
                }
                i5 = i3;
                i4 = (int) (i3 * d);
            } else {
                if (i2 > i4) {
                    i2 = i4;
                }
                i4 = i2;
                i5 = (int) (i2 / d);
            }
        }
        C50924Oh6 c50924Oh6A00 = this.A06;
        if (c50924Oh6A00 == null && (c50924Oh6A00 = A00(this)) == null) {
            return null;
        }
        Number number = (Number) c50924Oh6A00.A07.get(Integer.valueOf(i));
        if (number != null) {
            i = number.intValue();
            c50924Oh6A00.A01 = i;
            QHQ qhq = (QHQ) c50924Oh6A00.A09.get(number);
            if (qhq != null && !qhq.A00) {
                C2D2 c2d2 = qhq.A01;
                if (c2d2.A0A()) {
                    C52369Pm7 c52369Pm7 = c50924Oh6A00.A04;
                    int i6 = c50924Oh6A00.A0A;
                    int i7 = c50924Oh6A00.A00 + i6;
                    int i8 = c52369Pm7.A00;
                    int i9 = i7 % i8;
                    Integer numValueOf = Integer.valueOf(i9);
                    if (i9 < 0 || numValueOf == null) {
                        i9 += i8;
                    }
                    if (i6 < i9) {
                        if (i6 <= i) {
                            if (i <= i9) {
                                C50924Oh6.A01(c50924Oh6A00, i4, i5);
                            }
                        }
                        c2d2A07 = c2d2.A07();
                        num = C0RG.A00;
                    } else {
                        if (i6 > i || i > i8) {
                            if (i >= 0) {
                            }
                        }
                        c2d2A07 = c2d2.A07();
                        num = C0RG.A00;
                    }
                }
            }
            C50924Oh6.A01(c50924Oh6A00, i4, i5);
            C52369Pm7 c52369Pm72 = c50924Oh6A00.A04;
            it = new C066307b(0, c52369Pm72.A00).iterator();
            while (true) {
                if (it.hasNext()) {
                    c2d2A07 = null;
                    num = C0RG.A0C;
                    break;
                }
                int iA00 = i - ((AbstractC09700Me) it).A00();
                int i10 = c52369Pm72.A00;
                int i11 = iA00 % i10;
                Integer numValueOf2 = Integer.valueOf(i11);
                if (i11 < 0 || numValueOf2 == null) {
                    i11 += i10;
                }
                QHQ qhq2 = (QHQ) AbstractC50863Ofy.A0o(c50924Oh6A00.A09, i11);
                if (qhq2 != null && !qhq2.A00) {
                    C2D2 c2d22 = qhq2.A01;
                    if (c2d22.A0A()) {
                        c2d2A07 = c2d22.A07();
                        c50924Oh6A00.A01 = i11;
                        num = C0RG.A01;
                        break;
                    }
                }
            }
        } else {
            C52369Pm7 c52369Pm722 = c50924Oh6A00.A04;
            it = new C066307b(0, c52369Pm722.A00).iterator();
            while (true) {
                if (it.hasNext()) {
                }
            }
        }
        C50912Ogs c50912Ogs = new C50912Ogs(c2d2A07, num);
        QHP qhp = this.A05;
        AtomicInteger atomicInteger = QVW.A05;
        C24750yX.A0G(qhp, 0);
        ConcurrentHashMap concurrentHashMap = QVW.A02;
        if (!concurrentHashMap.contains(qhp)) {
            concurrentHashMap.put(qhp, Integer.valueOf((int) (qhp.A00 * 0.2f)));
        }
        int iIntValue = c50912Ogs.A01.intValue();
        (iIntValue != 0 ? iIntValue != 1 ? QVW.A03 : QVW.A04 : QVW.A05).incrementAndGet();
        return c50912Ogs.A00;
    }

    @Override // p000X.InterfaceC55931Rsh
    public void Cin(Function0 function0, int i, int i2) {
        int i3;
        int i4;
        if (i <= 0 || i2 <= 0 || (i3 = this.A01) <= 0 || (i4 = this.A00) <= 0) {
            return;
        }
        if (this.A0A && (i < i3 || i2 < i4)) {
            double d = i3 / i4;
            if (i2 > i) {
                if (i2 > i4) {
                    i2 = i4;
                }
                i4 = i2;
                i3 = (int) (i2 * d);
            } else {
                if (i > i3) {
                    i = i3;
                }
                i3 = i;
                i4 = (int) (i / d);
            }
        }
        C50924Oh6 c50924Oh6A00 = A00(this);
        if (c50924Oh6A00 != null) {
            if (function0 == null) {
                function0 = C55272ReX.A00;
            }
            C50924Oh6.A01(c50924Oh6A00, i3, i4);
            function0.invoke();
        }
    }

    @Override // p000X.InterfaceC55931Rsh
    public void Cio(InterfaceC56121RwM interfaceC56121RwM, InterfaceC55966RtO interfaceC55966RtO, C52640Pqm c52640Pqm, Function0 function0, int i) {
    }

    @Override // p000X.InterfaceC55931Rsh
    public void onStop() {
        A00(this);
        AFX();
    }
}
