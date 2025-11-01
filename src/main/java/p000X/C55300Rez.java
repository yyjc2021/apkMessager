package p000X;

import com.facebook.wearable.companion.connectivity.interfaces.data.CustomDeviceInfo;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Rez */
/* loaded from: classes10.dex */
public final class C55300Rez extends C0RQ implements Function0 {
    public static final C55300Rez A00 = new C55300Rez();

    public C55300Rez() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C08O c08oA1G = AbstractC93734aB.A1G(CustomDeviceInfo.class);
        InterfaceC09800Mt[] interfaceC09800MtArr = {AbstractC93734aB.A1G(CustomDeviceInfo.MockDevice.class), AbstractC93734aB.A1G(CustomDeviceInfo.WiredDevice.class)};
        CustomDeviceInfo.MockDevice mockDevice = CustomDeviceInfo.MockDevice.A00;
        C24750yX.A0G(mockDevice, 2);
        C55070RZj c55070RZj = new C55070RZj("com.facebook.wearable.companion.connectivity.interfaces.data.CustomDeviceInfo.MockDevice", mockDevice);
        List listAsList = Arrays.asList(new Annotation[0]);
        C24750yX.A0C(listAsList);
        c55070RZj.A00 = listAsList;
        C36259HLk c36259HLk = new C36259HLk("com.facebook.wearable.companion.connectivity.interfaces.data.CustomDeviceInfo", c08oA1G, interfaceC09800MtArr, new C47R[]{c55070RZj, C50244OIf.A00});
        List listAsList2 = Arrays.asList(new Annotation[0]);
        C24750yX.A0C(listAsList2);
        c36259HLk.A00 = listAsList2;
        return c36259HLk;
    }
}
