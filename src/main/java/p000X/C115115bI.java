package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5bI */
/* loaded from: classes4.dex */
public final class C115115bI {
    public final int A00;
    public final int A01;
    public final int A02;
    public final C273418w A03;
    public final boolean A04;

    public C115115bI() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A03 = c273418wA00;
        this.A04 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(2342153805202785738L);
        String strBGD = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A03.A00.get())).BGD(36873745942577348L);
        C24750yX.A0C(strBGD);
        try {
            Enum.valueOf(EnumC57652i8.class, strBGD);
        } catch (IllegalArgumentException unused) {
        }
        this.A02 = C1Vd.A00(AbstractC115125bJ.A00, (InterfaceC88924Cq) this.A03.A00.get(), 500);
        this.A00 = (int) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A03.A00.get())).AxI(36592270963573450L);
        this.A01 = (int) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A03.A00.get())).AxI(36592270974583501L);
    }
}
