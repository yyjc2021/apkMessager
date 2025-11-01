package p000X;

import android.graphics.Matrix;
import android.os.Handler;
import android.view.View;
import java.io.File;
import java.io.FileDescriptor;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class R8F implements InterfaceC56033Ruf {
    public Handler A00;
    public C53995QlD A01;
    public InterfaceC55691Rms A02;
    public C53689QWx A03;
    public InterfaceC56033Ruf A04;
    public C53768Qag A05;
    public UUID A06;
    public UUID A07;
    public boolean A08;

    private boolean A00() {
        if (this.A07 == null) {
            return false;
        }
        C53768Qag c53768Qag = this.A05;
        return c53768Qag.A05 && this.A07.equals(c53768Qag.A04);
    }

    private boolean A01(QQJ qqj, String str) {
        if (A00()) {
            return false;
        }
        if (qqj == null) {
            return true;
        }
        qqj.A03(new C55179Rbs(str));
        return true;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A5r(InterfaceC55690Rmr interfaceC55690Rmr) {
        this.A04.A5r(interfaceC55690Rmr);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A6D(InterfaceC55806Rq0 interfaceC55806Rq0) {
        this.A04.A6D(interfaceC55806Rq0);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A74(InterfaceC55692Rmt interfaceC55692Rmt) {
        if (!A00()) {
            throw new C55179Rbs("Cannot add OnPreviewFrameListener listener.");
        }
        this.A04.A74(interfaceC55692Rmt);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A75(InterfaceC55693Rmu interfaceC55693Rmu) {
        this.A04.A75(interfaceC55693Rmu);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A76(QMc qMc) {
        this.A04.A76(qMc);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A7z(InterfaceC55694Rmv interfaceC55694Rmv) {
        this.A04.A7z(interfaceC55694Rmv);
    }

    @Override // p000X.InterfaceC56033Ruf
    public int ADD(int i, int i2) {
        return this.A04.ADD(i, i2);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void AHl(C53995QlD c53995QlD, QQJ qqj, InterfaceC56101Rvr interfaceC56101Rvr, QPx qPx, String str, int i, int i2) {
        if (!this.A08) {
            C53768Qag c53768Qag = this.A05;
            this.A07 = c53768Qag.A02(this.A00, str, false);
            InterfaceC55691Rms interfaceC55691Rms = this.A02;
            if (interfaceC55691Rms != null) {
                synchronized (c53768Qag.A02) {
                    c53768Qag.A01.A01(interfaceC55691Rms);
                }
            }
        }
        this.A08 = false;
        this.A01 = c53995QlD;
        int i3 = AbstractC54007Qlg.A00;
        if (c53995QlD != null) {
            AbstractC54007Qlg.A01.A01(c53995QlD);
        }
        this.A04.AHl(c53995QlD, new P3T(qqj, this, 10), interfaceC56101Rvr, qPx, str, i, i2);
        UUID uuid = this.A07;
        C53768Qag c53768Qag2 = this.A05;
        if (uuid != c53768Qag2.A04) {
            this.A07 = c53768Qag2.A02(this.A00, str, false);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean AOd(QQJ qqj) {
        this.A08 = false;
        C53768Qag c53768Qag = this.A05;
        if (c53768Qag.A05(this.A07)) {
            InterfaceC55691Rms interfaceC55691Rms = this.A02;
            if (interfaceC55691Rms != null) {
                synchronized (c53768Qag.A02) {
                    c53768Qag.A01.A01(interfaceC55691Rms);
                }
            }
            this.A06 = this.A07;
            return this.A04.AOd(new P3T(qqj, this, 11));
        }
        if (this.A06 == null) {
            C53995QlD c53995QlD = this.A01;
            int i = AbstractC54007Qlg.A00;
            if (c53995QlD != null) {
                AbstractC54007Qlg.A01.A02(c53995QlD);
            }
            this.A01 = null;
            this.A06 = null;
        }
        return false;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void AV9(int i, int i2) {
        if (A00()) {
            this.A04.AV9(i, i2);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public int Ada() {
        C53689QWx c53689QWx = this.A03;
        if (c53689QWx != null) {
            return c53689QWx.A01;
        }
        throw new C55179Rbs("Cannot get current camera facing value.");
    }

    @Override // p000X.InterfaceC56033Ruf
    public QYE Ae1() {
        C53689QWx c53689QWx = this.A03;
        if (c53689QWx != null) {
            return c53689QWx.A02;
        }
        throw new C55179Rbs("Cannot get camera capabilities.");
    }

    @Override // p000X.InterfaceC56033Ruf
    public int BD3() {
        return this.A04.BD3();
    }

    @Override // p000X.InterfaceC56033Ruf
    public AbstractC53883Qhv BDS() {
        C53689QWx c53689QWx = this.A03;
        if (c53689QWx != null) {
            return c53689QWx.A03;
        }
        throw new C55179Rbs("Cannot get current camera settings.");
    }

    @Override // p000X.InterfaceC56033Ruf
    public int BPa() {
        return this.A04.BPa();
    }

    @Override // p000X.InterfaceC56033Ruf
    public void BTq(Matrix matrix, int i, int i2, int i3) {
        this.A04.BTq(matrix, i, i2, i3);
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean BXi() {
        return this.A04.BXi();
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean BaH() {
        return !isConnected() || this.A04.BaH();
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean BaU() {
        return isConnected() && this.A04.BaU();
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean Bbh() {
        return this.A04.Bbh();
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Bek(QQJ qqj, boolean z, boolean z2) {
        this.A04.Bek(qqj, z, z2);
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean Bi6(float[] fArr) {
        return this.A04.Bi6(fArr);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void BkU(QQJ qqj, C52802Ptd c52802Ptd) {
        if (A01(qqj, "Cannot modify settings.")) {
            return;
        }
        this.A04.BkU(qqj, c52802Ptd);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Blw() {
        this.A04.Blw();
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CIj(int i) {
        this.A04.CIj(i);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CfI(QQJ qqj, String str, int i) {
        if (!this.A08) {
            this.A07 = this.A05.A02(this.A00, str, false);
            this.A08 = true;
        }
        this.A04.CfI(new P3T(qqj, this, 8), str, i);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Cfg(QQJ qqj, String str, int i) {
        if (!this.A08) {
            this.A07 = this.A05.A02(this.A00, str, false);
            this.A08 = true;
        }
        this.A04.Cfg(new P3T(qqj, this, 9), str, i);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Cgm(QQJ qqj) {
        if (A01(qqj, "Cannot pause preview.")) {
            return;
        }
        this.A04.Cgm(qqj);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void ClZ(View view, String str) {
        this.A04.ClZ(view, str);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Coe(InterfaceC55690Rmr interfaceC55690Rmr) {
        this.A04.Coe(interfaceC55690Rmr);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Coo(InterfaceC55806Rq0 interfaceC55806Rq0) {
        this.A04.Coo(interfaceC55806Rq0);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CpF(InterfaceC55692Rmt interfaceC55692Rmt) {
        if (isConnected()) {
            this.A04.CpF(interfaceC55692Rmt);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CpG(InterfaceC55693Rmu interfaceC55693Rmu) {
        this.A04.CpG(interfaceC55693Rmu);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Cx1() {
        this.A04.Cx1();
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CzB(InterfaceC22015AeD interfaceC22015AeD) {
        this.A04.CzB(interfaceC22015AeD);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Czc() {
        this.A04.Czc();
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Czf(boolean z) {
        C53689QWx c53689QWx = this.A03;
        if (c53689QWx != null) {
            if (AbstractC50864Ofz.A1a(QYE.A0P, c53689QWx.A02)) {
                this.A04.Czf(z);
            }
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D1F(boolean z) {
        this.A04.D1F(z);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D25(InterfaceC55691Rms interfaceC55691Rms) {
        this.A04.D25(interfaceC55691Rms);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D3O(QQJ qqj, int i) {
        if (A01(qqj, "Cannot set display rotation.")) {
            return;
        }
        this.A04.D3O(qqj, i);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D70(QQJ qqj, int i) {
        if (A01(qqj, "Cannot set zoom level.")) {
            return;
        }
        this.A04.D70(qqj, i);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D71(float f) {
        if (A00()) {
            this.A04.D71(f);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean D7A(Matrix matrix, int i, int i2, int i3, int i4, boolean z) {
        return this.A04.D7A(matrix, i, i2, i3, i4, z);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DBC(float f) {
        if (A00()) {
            this.A04.DBC(f);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DBa(QQJ qqj, int i, int i2) {
        if (A00()) {
            this.A04.DBa(qqj, i, i2);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DCx(QQJ qqj, QN5 qn5) {
        if (A01(qqj, "Cannot start video recording.")) {
            return;
        }
        this.A04.DCx(qqj, qn5);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DCy(QQJ qqj, File file) {
        if (A01(qqj, "Cannot start video recording.")) {
            return;
        }
        this.A04.DCy(qqj, file);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DCz(QQJ qqj, FileDescriptor fileDescriptor) {
        if (A01(qqj, "Cannot start video recording.")) {
            return;
        }
        this.A04.DCz(qqj, fileDescriptor);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DD0(QQJ qqj, String str) {
        if (A01(qqj, "Cannot start video recording.")) {
            return;
        }
        this.A04.DD0(qqj, str);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DDS(QQJ qqj, boolean z) {
        if (A01(qqj, "Cannot stop video recording")) {
            return;
        }
        this.A04.DDS(qqj, z);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DEQ(QQJ qqj) {
        if (A01(qqj, "Cannot switch camera.")) {
            return;
        }
        C53689QWx c53689QWx = this.A03;
        this.A03 = null;
        this.A04.DEQ(new P3V(2, qqj, c53689QWx, this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DEf(InterfaceC55914RsG interfaceC55914RsG, C53719QZa c53719QZa) {
        if (A00()) {
            this.A04.DEf(interfaceC55914RsG, c53719QZa);
        } else {
            interfaceC55914RsG.C3K(new C55179Rbs("Cannot take a photo."));
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DGc(QQJ qqj, boolean z, boolean z2) {
        this.A04.DGc(qqj, z, z2);
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean DLP(C53995QlD c53995QlD, String str, int i) {
        C53768Qag c53768Qag = this.A05;
        if (!c53768Qag.A05) {
            c53768Qag.A02(this.A00, str, true);
        }
        return this.A04.DLP(c53995QlD, str, i);
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean isConnected() {
        return A00() && this.A03 != null && this.A04.isConnected();
    }
}
