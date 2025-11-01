package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qgk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53821Qgk {
    public static final /* synthetic */ C53821Qgk A00 = new C53821Qgk();

    public static final C51839P5s A00(InterfaceC56177RxH... interfaceC56177RxHArr) {
        InterfaceC55870RrP[] interfaceC55870RrPArr = (InterfaceC55870RrP[]) Arrays.copyOf(interfaceC56177RxHArr, 2);
        C24750yX.A0G(interfaceC55870RrPArr, 1);
        InterfaceC55870RrP[] interfaceC55870RrPArr2 = (InterfaceC55870RrP[]) Arrays.copyOf(interfaceC55870RrPArr, interfaceC55870RrPArr.length);
        C24750yX.A0G(interfaceC55870RrPArr2, 1);
        C51839P5s c51839P5s = new C51839P5s();
        ((C54525R9m) c51839P5s).A00 = interfaceC55870RrPArr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51839P5s.A00 = interfaceC55870RrPArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51839P5s;
    }
}
