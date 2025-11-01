package p000X;

import android.graphics.Bitmap;

/* renamed from: X.7Aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C152267Aj {
    public InterfaceC55966RtO A00;
    public AnonymousClass667 A01;
    public InterfaceC162217iN A02;
    public C66B A03;
    public boolean A04;

    public boolean A00(Bitmap bitmap, int i) {
        C24750yX.A0G(bitmap, 1);
        try {
            this.A03.A03(i, bitmap);
            return true;
        } catch (IllegalStateException e) {
            Object[] objArr = {Integer.valueOf(i)};
            InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
            if (interfaceC17310kC.BYv(6)) {
                interfaceC17310kC.mo2e(C152267Aj.class.getSimpleName(), String.format(null, "Rendering of frame unsuccessful. Frame number: %d", objArr), e);
            }
            return false;
        }
    }
}
