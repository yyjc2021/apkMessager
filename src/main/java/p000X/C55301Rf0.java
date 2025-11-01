package p000X;

import com.facebook.wearable.companion.connectivity.interfaces.data.CustomDeviceInfo;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Rf0 */
/* loaded from: classes10.dex */
public final class C55301Rf0 extends C0RQ implements Function0 {
    public static final C55301Rf0 A00 = new C55301Rf0();

    public C55301Rf0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        CustomDeviceInfo.MockDevice mockDevice = CustomDeviceInfo.MockDevice.A00;
        C24750yX.A0G(mockDevice, 2);
        C55070RZj c55070RZj = new C55070RZj("com.facebook.wearable.companion.connectivity.interfaces.data.CustomDeviceInfo.MockDevice", mockDevice);
        List listAsList = Arrays.asList(new Annotation[0]);
        C24750yX.A0C(listAsList);
        c55070RZj.A00 = listAsList;
        return c55070RZj;
    }
}
