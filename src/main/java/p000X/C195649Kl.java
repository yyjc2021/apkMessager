package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.9Kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195649Kl extends C1H4 {
    public MenuDialogItem A00;
    public InterfaceC22216Aht A01;
    public MigColorScheme A02;
    public Function2 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C29960E3b(this, 8));
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C29676DwV(42, this, c479229a), new Object[]{this.A01});
        C79083lw c79083lwA05 = C79073lv.A05(c479229a.A06);
        c79083lwA05.A2S(drawable);
        Integer num = C0RG.A01;
        AbstractC165617oR.A1O(c79083lwA05, num);
        c79083lwA05.A2T(this.A02);
        c79083lwA05.A2U(AbstractC480029j.A08(c479229a, this.A00.A03));
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c79083lwA05, AbstractC165637oT.A0T(C61692qy.A01(C61682qx.A00(null, C0RG.A0B, 0, AbstractC165627oS.A0B()), num, "android.widget.Button", 0), C0RG.A1G, function1A01));
        return c79083lwA05.A2O();
    }
}
