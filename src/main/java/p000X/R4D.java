package p000X;

import android.os.SystemClock;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class R4D implements InterfaceC165187nV {
    public long A00;
    public long A01;
    public long A02;
    public String A03;
    public boolean A04;
    public final /* synthetic */ C54037Qmk A05;

    public R4D(C54037Qmk c54037Qmk) {
        this.A05 = c54037Qmk;
        this.A03 = "";
    }

    @Override // p000X.InterfaceC55897Rrz
    public void BsL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, int i, boolean z) {
        C24750yX.A0I(interfaceC56106Rw6, c6ob);
        if (z && (interfaceC56106Rw6 instanceof C139606gA)) {
            C139606gA c139606gA = (C139606gA) interfaceC56106Rw6;
            this.A03 = c139606gA.A0N.A08;
            this.A04 = c139606gA.A0Q;
            this.A02 = c139606gA.A02;
            long j = this.A00 + i;
            this.A00 = j;
            long j2 = this.A01;
            if (j2 <= 0 || j < 131072) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = jElapsedRealtime - j2;
            this.A01 = jElapsedRealtime;
            Iterator it = this.A05.A0A.iterator();
            while (it.hasNext()) {
                ((InterfaceC55977Rtd) it.next()).CdX(this.A03, "", j3, this.A00, this.A02, this.A04);
            }
            this.A00 = 0L;
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void C64(EnumC139586g8 enumC139586g8, long j, long j2, long j3) {
    }

    @Override // p000X.InterfaceC165187nV
    public void C65(long j, long j2) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CPp() {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbC() {
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbD(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        C24750yX.A0I(interfaceC56106Rw6, c6ob);
        if (z && (interfaceC56106Rw6 instanceof C139606gA)) {
            C139606gA c139606gA = (C139606gA) interfaceC56106Rw6;
            this.A03 = c139606gA.A0N.A08;
            this.A04 = c139606gA.A0Q;
            this.A02 = c139606gA.A02;
            long j = this.A01;
            if (j <= 0 || this.A00 <= 0) {
                return;
            }
            long jA0I = AbstractC50863Ofy.A0I(j);
            Iterator it = this.A05.A0A.iterator();
            while (it.hasNext()) {
                ((InterfaceC55977Rtd) it.next()).CdX(this.A03, "", jA0I, this.A00, this.A02, this.A04);
            }
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void CbE(IOException iOException) {
        C24750yX.A0G(iOException, 0);
        Iterator it = this.A05.A0A.iterator();
        while (it.hasNext()) {
            ((InterfaceC55977Rtd) it.next()).CdX(this.A03, iOException.toString(), 0L, 0L, this.A02, this.A04);
        }
    }

    @Override // p000X.InterfaceC162857jV
    public void CbH(String str, Object obj) {
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbI(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbJ(C6OB c6ob, EnumC139586g8 enumC139586g8) {
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        C24750yX.A0G(interfaceC56106Rw6, 0);
        if (z && (interfaceC56106Rw6 instanceof C139606gA)) {
            C139606gA c139606gA = (C139606gA) interfaceC56106Rw6;
            this.A03 = c139606gA.A0N.A08;
            this.A04 = c139606gA.A0Q;
            this.A02 = c139606gA.A02;
            this.A01 = SystemClock.elapsedRealtime();
            this.A00 = 0L;
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void Cxk(long j) {
    }

    @Override // p000X.InterfaceC165187nV
    public void Cyb(String str) {
    }

    @Override // p000X.InterfaceC165187nV
    public void D5W(int i) {
    }

    public R4D() {
    }
}
