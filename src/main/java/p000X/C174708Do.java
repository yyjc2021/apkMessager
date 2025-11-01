package p000X;

import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8Do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174708Do implements InterfaceC22239AiJ {
    public final C174728Dq A02 = new C174728Dq(new InterfaceC22087AfU() { // from class: X.8Dp
        @Override // p000X.InterfaceC22087AfU
        public C174378Ce AVb(int i, int i2) {
            return new C174378Ce(i / 4, i2);
        }

        @Override // p000X.InterfaceC22087AfU
        public C174378Ce AVc(int i, int i2, int i3) {
            int i4 = AbstractC174778Dv.A00(new C174378Ce(i, i2), i3, i3).A01;
            int i5 = i4 - (i4 % 4);
            return new C174378Ce(i5, (int) (r1.A00 * (i5 / i4)));
        }
    }, -1);
    public int A01 = 1;
    public int A00 = 1;

    @Override // p000X.InterfaceC22239AiJ
    public C8F7 ApW() {
        return C8F7.A02;
    }

    @Override // p000X.InterfaceC22239AiJ
    public boolean BRn() {
        C174728Dq c174728Dq = this.A02;
        C8F7 c8f7 = C8F7.A02;
        ArrayList arrayList = c174728Dq.A06.A00;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C8DH) arrayList.get(i)).BXF(c8f7)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22239AiJ
    public void BTV(InterfaceC55907Rs9 interfaceC55907Rs9) {
        release();
        D4j(this.A01, this.A00);
        C174728Dq c174728Dq = this.A02;
        C208149uP c208149uP = new C208149uP(interfaceC55907Rs9, R.raw.lum_vs, R.raw.lum_fs, true);
        if (c174728Dq.A0B != null) {
            C208149uP c208149uP2 = c174728Dq.A0B;
            QZg qZg = c208149uP2.A02;
            if (qZg != null) {
                qZg.A01();
                c208149uP2.A02 = null;
            }
            c208149uP2.A03.A02();
        }
        c174728Dq.A0B = c208149uP;
    }

    @Override // p000X.InterfaceC22239AiJ
    public boolean CjD(C8DF c8df, boolean z) {
        C174728Dq c174728Dq = this.A02;
        if (c174728Dq.A04(c8df, z)) {
            return true;
        }
        Iterator it = c174728Dq.A06.A00.iterator();
        while (it.hasNext()) {
            if (((C8DH) it.next()).AVN()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22239AiJ
    public void Cv1() {
        this.A02.A01();
    }

    @Override // p000X.InterfaceC22239AiJ
    public void Czu(boolean z) {
        this.A02.A04 = z;
    }

    @Override // p000X.InterfaceC22239AiJ
    public void D3r(List list) {
        this.A02.A03(this, list);
    }

    @Override // p000X.InterfaceC22239AiJ
    public void D4j(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02.A02(i, i2);
    }

    @Override // p000X.InterfaceC22239AiJ
    public void release() {
        this.A02.A00();
    }
}
