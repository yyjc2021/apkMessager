package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9LT */
/* loaded from: classes5.dex */
public final class C9LT extends C1H4 {
    public int A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public C9YV A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C79083lw c79083lwA05 = C79073lv.A05(c479229a.A06);
        c79083lwA05.A2T(this.A03);
        C9YV c9yv = this.A04;
        EnumC34141dR enumC34141dR = c9yv.iconName;
        EnumC34141dR enumC34141dR2 = EnumC34141dR.A3A;
        Drawable drawableA07 = c45761zkA0O.A07(enumC34141dR, enumC34141dR == enumC34141dR2 ? C2JK.SIZE_32 : C2JK.SIZE_24);
        C24750yX.A0F(drawableA07);
        c79083lwA05.A2S(drawableA07);
        AbstractC165617oR.A1O(c79083lwA05, C0RG.A0Y);
        EnumC34141dR enumC34141dR3 = c9yv.iconName;
        int i = this.A00;
        U9Q c2o6 = enumC34141dR3 == enumC34141dR2 ? new C2O6(i, i) : EnumC44601xd.A04;
        C79073lv c79073lv = c79083lwA05.A01;
        c79073lv.A05 = c2o6;
        c79073lv.A04 = enumC34141dR3 == enumC34141dR2 ? EnumC44601xd.A04 : new C2O6(i, i);
        AbstractC165617oR.A1L(c79083lwA05, new C22477AmH(45, this, c479229a));
        c79083lwA05.A2U(AbstractC480029j.A08(c479229a, c9yv == C9YV.A05 ? 2132024605 : 2132030128));
        return c79083lwA05.A2O();
    }
}
