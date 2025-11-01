package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Deprecated;

@Deprecated(message = "Please use ImageSource and ImageOptions instead")
/* renamed from: X.53Y */
/* loaded from: classes4.dex */
public abstract class C53Y {
    @Deprecated(message = "Please use ImageSource and ImageOptions instead")
    public static final AnonymousClass541 A00(C2CD[] c2cdArr) {
        C24750yX.A0G(c2cdArr, 0);
        int length = c2cdArr.length;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            C2CD c2cd = c2cdArr[i];
            arrayList.add(c2cd != null ? new C53Z(EnumC49242Fa.FULL_FETCH, c2cd, null) : C5LL.A02);
        }
        InterfaceC162197iL[] interfaceC162197iLArr = (InterfaceC162197iL[]) arrayList.toArray(new InterfaceC162197iL[0]);
        InterfaceC162197iL[] interfaceC162197iLArr2 = (InterfaceC162197iL[]) Arrays.copyOf(interfaceC162197iLArr, interfaceC162197iLArr.length);
        C24750yX.A0G(interfaceC162197iLArr2, 0);
        return new AnonymousClass541(interfaceC162197iLArr2);
    }

    @NeverInline
    @Deprecated(message = "Please use ImageSource and ImageOptions instead")
    public static final InterfaceC162197iL A01(C2CD c2cd) {
        return c2cd != null ? new C53Z(EnumC49242Fa.FULL_FETCH, c2cd, null) : C5LL.A02;
    }
}
