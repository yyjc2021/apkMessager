package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Lsd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46168Lsd extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public EnumC46569MFw A01;

    @Comparable(type = 13)
    public MSD A02;

    @Comparable(type = 13)
    public MQW A03;

    @Comparable(type = 13)
    public C48307Mz0 A04;

    @Comparable(type = 13)
    public Throwable A05;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            EnumC46569MFw enumC46569MFw = (EnumC46569MFw) objArr[0];
            Throwable th = (Throwable) objArr[1];
            this.A01 = enumC46569MFw;
            this.A05 = th;
        }
    }
}
