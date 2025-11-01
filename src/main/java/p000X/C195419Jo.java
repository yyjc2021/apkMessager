package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9Jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195419Jo extends C1H4 {
    public MigColorScheme A00;
    public Function1 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        AbstractC165607oQ.A1O(c41681s6A0I);
        EnumC78663l7 enumC78663l7 = EnumC78663l7.A0N;
        Integer num = C0RG.A00;
        Drawable drawableA00 = C86N.A00(enumC78663l7, num, num);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        C79083lw c79083lwA05 = C79073lv.A05(c2h4A0V.A00);
        c79083lwA05.A2T(this.A00);
        AbstractC165617oR.A1O(c79083lwA05, C0RG.A0N);
        c79083lwA05.A2S(drawableA00);
        c79083lwA05.A2Q(2132021056);
        AbstractC165617oR.A1L(c79083lwA05, new C22403Al3(43, this, c2h4A0V));
        c79083lwA05.A29("copy_response_button");
        c79083lwA05.A2A("copy_response_button");
        c2h4A0V.A00(c79083lwA05.A2O());
        return C2H5.A0T(c41681s6A0I, c2h4A0V);
    }
}
