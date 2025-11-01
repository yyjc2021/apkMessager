package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Hch */
/* loaded from: classes8.dex */
public final /* synthetic */ class C36751Hch extends C0L1 implements Function2 {
    public static final C36751Hch A00 = new C36751Hch();

    public C36751Hch() {
        super(2, HZS.class, "getLightVibrantColor", "getLightVibrantColor(I)I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        HZS hzs = (HZS) obj;
        return Integer.valueOf(AbstractC36438HSt.A0K(hzs, HZT.A06, AbstractC22360AkL.A06(obj2, hzs)));
    }
}
