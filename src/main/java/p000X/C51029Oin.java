package p000X;

import android.net.Uri;
import java.io.InputStream;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* renamed from: X.Oin, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51029Oin implements InterfaceC55932Rsi {
    public final C51030Oio A00 = new C51030Oio();
    public final /* synthetic */ InterfaceC55861RrF A01;
    public final /* synthetic */ P07 A02;
    public final /* synthetic */ C66L A03;
    public final /* synthetic */ C2L1 A04;
    public final /* synthetic */ C1291766s A05;

    public C51029Oin(InterfaceC55861RrF interfaceC55861RrF, P07 p07, C66L c66l, C2L1 c2l1, C1291766s c1291766s) {
        this.A03 = c66l;
        this.A02 = p07;
        this.A04 = c2l1;
        this.A01 = interfaceC55861RrF;
        this.A05 = c1291766s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        r1 = p000X.C66P.A0V;
     */
    @Override // p000X.InterfaceC55932Rsi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C4p(BT8 bt8, Throwable th, int i) {
        Object next;
        C4Hb c4Hb = this.A02.A03;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Iterator<E> it = C66P.A00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                if (((C66P) next).value == iIntValue) {
                    if (next == null) {
                        break;
                    }
                }
            }
            c4Hb.Ck4("mp_resolution_code", next);
        }
        this.A01.onFailure(th);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CQ6(InputStream inputStream, int i, boolean z) {
        C4Hb c4Hb = this.A02.A03;
        int iIntValue = this.A04.A05.intValue();
        c4Hb.Ck4("mp_resolution_code", iIntValue != 1 ? iIntValue != 2 ? z ? C66P.A0T : C66P.A0S : C66P.A0Q : z ? C66P.A0L : C66P.A0K);
        this.A01.CQ5(inputStream, i);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXJ(String str, byte[] bArr, long j, long j2, long j3, boolean z) {
        int i;
        boolean z2 = z || j2 == j3 || ((i = this.A05.A02) > 0 && ((int) j2) == i);
        C51030Oio c51030Oio = this.A00;
        synchronized (c51030Oio) {
            c51030Oio.A02.add(bArr);
            c51030Oio.A00 += bArr.length;
            c51030Oio.notifyAll();
        }
        P07 p07 = this.A02;
        C4Hb c4Hb = p07.A03;
        C3La c3La = ((C46J) c4Hb).A07.A06;
        if (c3La != null && c3La.A00 == ((int) j)) {
            Object value = this.A03.A03.getValue();
            C24750yX.A0C(value);
            ((Executor) value).execute(new RTP(this.A01, this, j3));
        }
        if (z2) {
            C2L1 c2l1 = this.A04;
            p07.A01 = c2l1.A06;
            int iIntValue = c2l1.A05.intValue();
            c4Hb.Ck4("mp_resolution_code", iIntValue != 1 ? iIntValue != 2 ? C66P.A0S : C66P.A0Q : C66P.A0K);
            synchronized (c51030Oio) {
                c51030Oio.A03 = true;
                c51030Oio.notifyAll();
            }
        }
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXK(String str, Uri uri) {
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXL(String str, String str2) {
    }
}
