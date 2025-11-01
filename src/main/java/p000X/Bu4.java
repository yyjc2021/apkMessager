package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;

/* loaded from: classes6.dex */
public final class Bu4 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Emoji A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public Bu4() {
        super("ThreadCustomizationPickerEmojiIconComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Emoji emoji = this.A02;
        boolean z = this.A03;
        MigColorScheme migColorScheme = this.A01;
        C18O.A1M(emoji, 2, migColorScheme);
        Drawable drawableAlb = ((C2IP) AbstractC165627oS.A0x()).Alb(emoji, AbstractC143086mX.A00);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A06, Boolean.valueOf(z), 2));
        String strA00 = emoji.A00();
        if (strA00 != null) {
            c29xA0d = C61692qy.A01(c29xA0d, C0RG.A0N, strA00, 0);
        }
        return new C25182Brn(drawableAlb, null, c29xA0d, migColorScheme, 40, 66, 20, z);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A00, Boolean.valueOf(this.A03)};
    }
}
