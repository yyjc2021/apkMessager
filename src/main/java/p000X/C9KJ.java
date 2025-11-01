package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9KJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KJ extends C1H4 {
    public MigColorScheme A00;
    public C209489xe A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C29959E3a(this, 43));
        C209489xe c209489xe = this.A01;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C22398Aky(6, c479229a, this), AnonymousClass001.A1Z(c209489xe.A03));
        C79083lw c79083lwA05 = C79073lv.A05(c479229a.A06);
        c79083lwA05.A2S(drawable);
        Integer num = C0RG.A01;
        AbstractC165617oR.A1O(c79083lwA05, num);
        c79083lwA05.A2T(this.A00);
        c79083lwA05.A2U(AbstractC480029j.A08(c479229a, c209489xe.A04));
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c79083lwA05, AbstractC165637oT.A0T(C61692qy.A01(C61682qx.A00(null, C0RG.A0B, 0, AbstractC165627oS.A0B()), num, "android.widget.Button", 0), C0RG.A1G, function1A01));
        return c79083lwA05.A2O();
    }
}
