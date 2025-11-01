package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.T9z, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58325T9z {
    public final C57208Siq A00;

    public C58325T9z(Context context, C0X0 c0x0, C41681s6 c41681s6, D0A d0a, InterfaceC88804Cb interfaceC88804Cb, MigColorScheme migColorScheme, String str, List list, Function0 function0) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C57208Siq c57208Siq = new C57208Siq();
        c57208Siq.A02 = C1Y9.A02;
        c57208Siq.A06 = C1YE.A01;
        c57208Siq.A03 = c41681s6;
        c57208Siq.A07 = migColorScheme;
        c57208Siq.A08 = list;
        c57208Siq.A01 = c0x0;
        c57208Siq.A04 = d0a;
        c57208Siq.A05 = interfaceC88804Cb;
        c57208Siq.A00 = context;
        c57208Siq.A09 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c57208Siq;
    }
}
