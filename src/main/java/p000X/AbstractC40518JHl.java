package p000X;

import android.text.style.ForegroundColorSpan;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JHl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40518JHl {
    public static final void A00(C37158Hjc c37158Hjc, EnumC40033Iyx enumC40033Iyx, Function1 function1) {
        InterfaceC44222Kt4 interfaceC44222Kt4A03 = AbstractC41986JtH.A03(c37158Hjc.A00);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(InterfaceC44637Kzw.A00(interfaceC44222Kt4A03, C41837JqI.A00(interfaceC44222Kt4A03), enumC40033Iyx));
        int length = c37158Hjc.length();
        function1.invoke(c37158Hjc);
        c37158Hjc.setSpan(foregroundColorSpan, length, c37158Hjc.length(), 17);
    }
}
