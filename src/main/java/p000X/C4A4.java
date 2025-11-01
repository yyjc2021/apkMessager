package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.4A4 */
/* loaded from: classes3.dex */
public final class C4A4 extends C1H4 {
    public final EnumC34131dQ A00;
    public final EnumC45771zl A01;
    public final U9Q A02;
    public final MigColorScheme A03;
    public final ImageView.ScaleType A04;
    public final C29X A05;

    public C4A4(ImageView.ScaleType scaleType, EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl, C29X c29x, U9Q u9q, MigColorScheme migColorScheme, Integer num) {
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(enumC34131dQ, 2);
        C24750yX.A0G(enumC45771zl, 3);
        C24750yX.A0G(num, 5);
        this.A03 = migColorScheme;
        this.A00 = enumC34131dQ;
        this.A01 = enumC45771zl;
        this.A02 = u9q;
        this.A04 = scaleType;
        this.A05 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        EnumC34131dQ enumC34131dQ = this.A00;
        EnumC45771zl enumC45771zl = this.A01;
        int iCsG = this.A03.CsG(this.A02);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        C45791zn c45791zn = (C45791zn) c45761zk.A00.get();
        C24750yX.A0G(enumC34131dQ, 1);
        C24750yX.A0G(enumC45771zl, 2);
        Drawable drawableA01 = ((C45801zo) c45791zn.A00.get()).A01(((C45851zt) c45791zn.A02.get()).A03(enumC34131dQ, enumC45771zl), iCsG);
        if (drawableA01 == null) {
            throw AnonymousClass001.A0O();
        }
        if (AbstractC49292Ff.A00(AbstractC480329m.A00(c479229a)) && AbstractC94014af.A01(enumC34131dQ)) {
            drawableA01 = HV4.A00(drawableA01);
            C24750yX.A0F(drawableA01);
        }
        ImageView.ScaleType scaleType = this.A04;
        C29X c29x = this.A05;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2S(drawableA01);
        c49312FhA05.A2T(scaleType);
        c49312FhA05.A2P();
        AbstractC49322Fi.A00(c49312FhA05, c29x);
        return c49312FhA05.A2N();
    }
}
