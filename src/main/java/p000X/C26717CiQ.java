package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26717CiQ {
    public final CW7 A00;

    public C26717CiQ(Context context, C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC88804Cb interfaceC88804Cb, EnumC35341fo enumC35341fo, MigColorScheme migColorScheme, String str, List list, Function0 function0) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        CW7 cw7 = new CW7();
        cw7.A03 = C1Y9.A02;
        cw7.A07 = C1YE.A01;
        cw7.A04 = c41681s6;
        cw7.A09 = migColorScheme;
        cw7.A0B = list;
        cw7.A00 = context;
        cw7.A01 = c0x0;
        cw7.A02 = fbUserSession;
        cw7.A06 = interfaceC88804Cb;
        cw7.A08 = enumC35341fo;
        cw7.A0C = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cw7;
    }
}
