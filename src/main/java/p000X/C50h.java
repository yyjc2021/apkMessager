package p000X;

/* renamed from: X.50h, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C50h {
    public static final U8X A00;
    public static final U8X A01;
    public static final U8X A02;
    public static final U8X A03;

    static {
        U8X u8x = new U8X() { // from class: X.50i
            @Override // p000X.U8X
            public /* bridge */ /* synthetic */ Object get(Object obj) {
                TLR tlr = ((C58412TDu) obj).A02;
                if (tlr == null) {
                    return null;
                }
                return tlr;
            }
        };
        A00 = u8x;
        A02 = AbstractC1069150k.A00(u8x, new C56247Ryw(0));
        A01 = AbstractC1069150k.A00(u8x, new C56247Ryw(1));
        A03 = AbstractC1069150k.A00(u8x, new C56247Ryw(2));
    }
}
