package p000X;

import android.net.Uri;
import androidx.media3.common.util.Util;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHP implements InterfaceC56198Rxz, InterfaceC55924RsX {
    public long A00;
    public C132756Mc A01;
    public InterfaceC55766Rp1 A02;
    public C53717QYy A03;
    public C53858QhV A04;
    public C53748QaF A05;
    public Rl1 A06;
    public QZW A07;
    public ArrayList A08;
    public boolean A09;
    public boolean A0A;
    public byte[] A0B;

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public boolean AID(C52822Pu1 c52822Pu1) {
        if (this.A09) {
            return false;
        }
        QZW qzw = this.A07;
        if (qzw.A00 != null || qzw.A02 != null) {
            return false;
        }
        InterfaceC56105Rw5 interfaceC56105Rw5AJy = this.A02.AJy();
        C53717QYy c53717QYy = this.A03;
        RHZ rhz = new RHZ();
        QJN.A03.getAndIncrement();
        rhz.A00 = c53717QYy;
        rhz.A01 = new RHB(interfaceC56105Rw5AJy);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qzw.A01(this, rhz);
        return true;
    }

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public long B20() {
        return (this.A09 || this.A07.A00 != null) ? Long.MIN_VALUE : 0L;
    }

    @Override // p000X.InterfaceC56198Rxz
    public C53748QaF BKg() {
        return this.A05;
    }

    @Override // p000X.InterfaceC56198Rxz
    public void Bjj() {
    }

    @Override // p000X.InterfaceC55924RsX
    public /* bridge */ /* synthetic */ void CC3(InterfaceC55840Rqn interfaceC55840Rqn, boolean z) {
        RHZ rhz = (RHZ) interfaceC55840Rqn;
        QJN qjnA00 = RHB.A00(rhz.A00, rhz.A01);
        C53858QhV c53858QhV = this.A04;
        C53858QhV.A01(new C54220QyY(1, c53858QhV, qjnA00, new C53494QKb(null, null, 1, -1, 0, 0L, Util.A0C(this.A00))), c53858QhV);
    }

    @Override // p000X.InterfaceC55924RsX
    public /* bridge */ /* synthetic */ void CC9(InterfaceC55840Rqn interfaceC55840Rqn) {
        RHZ rhz = (RHZ) interfaceC55840Rqn;
        RHB rhb = rhz.A01;
        byte[] bArr = rhz.A02;
        AbstractC116205dI.A01(bArr);
        this.A0B = bArr;
        this.A09 = true;
        QJN qjnA00 = RHB.A00(rhz.A00, rhb);
        C53858QhV c53858QhV = this.A04;
        C53858QhV.A01(new C54220QyY(2, c53858QhV, qjnA00, new C53494QKb(this.A01, null, 1, -1, 0, 0L, Util.A0C(this.A00))), c53858QhV);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    @Override // p000X.InterfaceC55924RsX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C52501PoT CCG(InterfaceC55840Rqn interfaceC55840Rqn, IOException iOException, int i) {
        boolean z;
        C52501PoT c52501PoT;
        RHZ rhz = (RHZ) interfaceC55840Rqn;
        QJN qjnA00 = RHB.A00(rhz.A00, rhz.A01);
        C132756Mc c132756Mc = this.A01;
        long j = this.A00;
        long jA0F = ((iOException instanceof C152217Ae) || (iOException instanceof FileNotFoundException) || (iOException instanceof Pbs) || (iOException instanceof C52143Pcr) || Pd1.A01(iOException)) ? -9223372036854775807L : AbstractC50866Og1.A0F(i);
        if (jA0F != -9223372036854775807L) {
            z = i >= 3;
        }
        if (this.A0A && z) {
            AbstractC116545dq.A06("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.A09 = true;
            c52501PoT = QZW.A03;
        } else if (jA0F != -9223372036854775807L) {
            c52501PoT = new C52501PoT();
            c52501PoT.A00 = 0;
            c52501PoT.A01 = jA0F;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c52501PoT = QZW.A04;
        }
        int i2 = c52501PoT.A00;
        boolean z2 = true;
        if (i2 != 0 && i2 != 1) {
            z2 = false;
        }
        boolean z3 = !z2;
        C53858QhV c53858QhV = this.A04;
        C53858QhV.A01(new C54223Qyb(qjnA00, new C53494QKb(c132756Mc, null, 1, -1, 0, 0L, Util.A0C(j)), c53858QhV, iOException, z3), c53858QhV);
        return c52501PoT;
    }

    @Override // p000X.InterfaceC55924RsX
    public /* bridge */ /* synthetic */ void CCh(InterfaceC55840Rqn interfaceC55840Rqn, int i) {
        Uri uri;
        Map mapEmptyMap;
        RHZ rhz = (RHZ) interfaceC55840Rqn;
        RHB rhb = rhz.A01;
        C53717QYy c53717QYy = rhz.A00;
        if (i == 0) {
            AtomicLong atomicLong = QJN.A03;
            uri = c53717QYy.A05;
            mapEmptyMap = Collections.emptyMap();
        } else {
            uri = rhb.A01;
            mapEmptyMap = rhb.A02;
        }
        QJN qjn = new QJN();
        qjn.A01 = c53717QYy;
        qjn.A00 = uri;
        qjn.A02 = mapEmptyMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53858QhV c53858QhV = this.A04;
        C53858QhV.A01(new C54221QyZ(qjn, new C53494QKb(this.A01, null, 1, -1, 0, 0L, Util.A0C(this.A00)), c53858QhV, i), c53858QhV);
    }

    @Override // p000X.InterfaceC56198Rxz
    public void CiU(InterfaceC56197Rxy interfaceC56197Rxy, long j) {
        interfaceC56197Rxy.CM3(this);
    }
}
