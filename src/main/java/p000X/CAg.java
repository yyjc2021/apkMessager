package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class CAg extends AbstractC93944aY {
    public View.OnClickListener A00;
    public EnumC34131dQ A01;
    public EnumC45771zl A02;
    public C273418w A03;
    public MigColorScheme A04;
    public CharSequence A05;

    @Override // p000X.AbstractC93944aY
    public C1GB A03(C41681s6 c41681s6, int i, int i2) {
        C24750yX.A0G(c41681s6, 0);
        C94034ah c94034ahA05 = C94024ag.A05(c41681s6);
        c94034ahA05.A2T(this.A04);
        c94034ahA05.A2P(i2);
        c94034ahA05.A2Q(AbstractC165617oR.A0D(this.A03).A05(this.A01, this.A02));
        c94034ahA05.A2R(i);
        DSI.A02(c94034ahA05, this, 97);
        c94034ahA05.A2L(this.A05);
        return c94034ahA05.A2N();
    }

    @Override // p000X.AbstractC93944aY
    public String A04() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadSettingTitleBarIconButton: contentDescription: ");
        return AnonymousClass001.A0b(this.A05, sbA0k);
    }
}
