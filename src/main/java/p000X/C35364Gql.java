package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.Gql */
/* loaded from: classes7.dex */
public final class C35364Gql implements HSX {
    public final /* synthetic */ C1070951h A00;
    public final /* synthetic */ C30415EMd A01;
    public final /* synthetic */ Set A02;

    public C35364Gql(C1070951h c1070951h, C30415EMd c30415EMd, Set set) {
        this.A01 = c30415EMd;
        this.A02 = set;
        this.A00 = c1070951h;
    }

    @Override // p000X.HSX
    public boolean AuY() {
        boolean z;
        C30415EMd c30415EMd = this.A01;
        synchronized (c30415EMd) {
            z = c30415EMd.A0R;
        }
        return z;
    }

    @Override // p000X.HSX
    public void Br0() {
    }

    @Override // p000X.HSX
    public void CBN(String str, int i) {
    }

    @Override // p000X.HSX
    public void Ckc() {
        this.A01.A0D();
    }

    @Override // p000X.InterfaceC36274HMa
    public void CzR(Long l) {
        this.A00.CzR(l);
    }

    @Override // p000X.HSX
    public void D03(String str, String str2, List list, int i, boolean z) {
        C30415EMd c30415EMd = this.A01;
        c30415EMd.A00 = i;
        c30415EMd.A0N = str2;
        synchronized (c30415EMd) {
            c30415EMd.A0P = list;
        }
        c30415EMd.A0F(str, z);
    }

    @Override // p000X.InterfaceC36275HMb
    public void D4X(String str) {
        Set set = this.A02;
        C24750yX.A0G(set, 1);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            AbstractC34260GFe.A00((InterfaceC36393HQs) it.next(), str);
        }
    }

    @Override // p000X.HSX
    public void D4g(boolean z, String str) {
        C30415EMd c30415EMd = this.A01;
        c30415EMd.A0V = z;
        c30415EMd.A0M = str;
    }

    @Override // p000X.HSX
    public void D5w() {
        this.A01.A0W = true;
    }
}
