package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Byv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25581Byv extends AbstractC64162vT {

    @Comparable(type = 13)
    public EnumC36982HgW A00;

    @Comparable(type = 13)
    public EnumC46569MFw A01;

    @Comparable(type = 13)
    public Object A02;

    @Comparable(type = 13)
    public Throwable A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        EnumC46569MFw enumC46569MFw;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i != 0) {
            if (i == 1) {
                Throwable th = (Throwable) objArr[0];
                enumC46569MFw = EnumC46569MFw.DOWNLOAD_ERROR;
                this.A03 = th;
            } else if (i != 2) {
                return;
            } else {
                enumC46569MFw = (EnumC46569MFw) objArr[0];
            }
            this.A01 = enumC46569MFw;
            return;
        }
        EnumC46569MFw enumC46569MFw2 = (EnumC46569MFw) objArr[0];
        Throwable th2 = (Throwable) objArr[1];
        EnumC36982HgW enumC36982HgW = (EnumC36982HgW) objArr[2];
        Object obj = objArr[3];
        this.A01 = enumC46569MFw2;
        this.A03 = th2;
        this.A00 = enumC36982HgW;
        this.A02 = obj;
    }
}
