package p000X;

import android.media.MediaFormat;

/* renamed from: X.6Ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132606Ln implements InterfaceC161827hk, InterfaceC55597RlK, InterfaceC55521Rjm {
    public InterfaceC161827hk A00;
    public InterfaceC55521Rjm A01;

    @Override // p000X.InterfaceC55597RlK
    public void BQT(int i, Object obj) {
        if (i == 7) {
            this.A00 = (InterfaceC161827hk) obj;
        } else if (i == 8) {
            this.A01 = (InterfaceC55521Rjm) obj;
        }
    }

    @Override // p000X.InterfaceC161827hk
    public void Cda(MediaFormat mediaFormat, C132756Mc c132756Mc, long j, long j2) {
        InterfaceC161827hk interfaceC161827hk = this.A00;
        if (interfaceC161827hk != null) {
            interfaceC161827hk.Cda(mediaFormat, c132756Mc, j, j2);
        }
    }
}
