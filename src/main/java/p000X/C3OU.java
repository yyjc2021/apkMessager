package p000X;

import java.io.File;
import java.util.List;

/* renamed from: X.3OU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3OU implements InterfaceC17060jZ {
    public long A00;
    public long A01;
    public C3IK A02;
    public List A03;
    public int A04;
    public int A05;

    @Override // p000X.InterfaceC17060jZ
    public void Ci0(File file) {
        int i = this.A04;
        if (i == 0 || i != this.A05) {
            return;
        }
        this.A03.add(file);
    }

    @Override // p000X.InterfaceC17060jZ
    public void Ci9(File file) {
        this.A04 = 0;
        this.A05 = 0;
    }

    @Override // p000X.InterfaceC17060jZ
    public void DLB(File file) {
        this.A04++;
        this.A01 += file.length();
        C3IK c3ik = this.A02;
        if (c3ik == null || file.lastModified() <= c3ik.A01) {
            return;
        }
        this.A05++;
        this.A00 += file.length();
        this.A03.add(file);
    }
}
