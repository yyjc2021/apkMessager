package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Hci */
/* loaded from: classes8.dex */
public final /* synthetic */ class C36752Hci extends C0L1 implements Function2 {
    public static final C36752Hci A00 = new C36752Hci();

    public C36752Hci() {
        super(2, HZS.class, "getVibrantColor", "getVibrantColor(I)I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        HZS hzs = (HZS) obj;
        return Integer.valueOf(AbstractC36438HSt.A0K(hzs, HZT.A08, AbstractC22360AkL.A06(obj2, hzs)));
    }
}
