package p000X;

import android.content.Context;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* renamed from: X.Jcv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract /* synthetic */ class AbstractC41146Jcv {
    public static JTZ A00(InterfaceC44804L6j interfaceC44804L6j) {
        String strB0K = interfaceC44804L6j.B0K();
        String strB0L = interfaceC44804L6j.B0L();
        Integer numAoZ = interfaceC44804L6j.AoZ();
        return new JTZ(interfaceC44804L6j.Aob(), new MetaAILoggingParams(EnumC40066Izg.MISC, null, C18P.A0i(), null, null, null, null, null, null, null, null), numAoZ, strB0K, strB0L);
    }

    public static C41775JnL A01(Context context, InterfaceC44804L6j interfaceC44804L6j, boolean z) {
        Integer num = C0RG.A00;
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A27;
        String strA0t = C18N.A0t(context, 2132026456);
        C36628Had c36628HadA00 = C36628Had.A00(interfaceC44804L6j, 46);
        return new C41775JnL(enumC40032Iyw, z ? EnumC40033Iyx.A2O : EnumC40033Iyx.A1G, z ? EnumC40033Iyx.A2G : EnumC40033Iyx.A1G, EnumC40028Iys.A0P, null, num, strA0t, c36628HadA00, z);
    }
}
