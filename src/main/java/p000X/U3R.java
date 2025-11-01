package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U3R extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3471$t;
    public final String A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3R(String str, boolean z, int i) {
        super(2);
        this.f3471$t = i;
        this.A00 = str;
        this.A01 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0038  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.f3471$t;
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
        int iA02 = AbstractC22355AkG.A02(obj2);
        if (i != 0) {
            if (iA02 == 2 && interfaceC10960Sg.BEM()) {
                interfaceC10960Sg.DB8();
            } else {
                TMU.A02.A01(interfaceC10960Sg, null, this.A00, 3072, 2, this.A01);
            }
        } else if (iA02 != 2 || !interfaceC10960Sg.BEM()) {
            TMU.A02.A00(interfaceC10960Sg, null, this.A00, 3072, 2, this.A01);
        }
        return C0Es.A00;
    }
}
