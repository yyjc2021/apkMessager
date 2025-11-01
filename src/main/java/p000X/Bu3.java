package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* loaded from: classes6.dex */
public final class Bu3 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public Bu3() {
        super("ThreadCustomizationPickerColorIconComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        FbUserSession fbUserSession = this.A00;
        ThreadThemeInfo threadThemeInfo = this.A02;
        MigColorScheme migColorScheme = this.A01;
        boolean z = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, threadThemeInfo, migColorScheme);
        A4p a4p = (A4p) AbstractC272018e.A05(69528);
        Context contextA00 = C41681s6.A00(c41681s6);
        Drawable drawableA00 = D8A.A00(a4p.A02(migColorScheme, threadThemeInfo), C0CS.A00(contextA00, 25.0f));
        Uri uri = threadThemeInfo.A0X;
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A01, "android.widget.Button", 0);
        String str = threadThemeInfo.A0f;
        C24750yX.A0C(str);
        if (z) {
            if (uri != null) {
                i = 2132021274;
            } else {
                int size = threadThemeInfo.A0b.size();
                i = 2132021272;
                if (size > 1) {
                    i = 2132021273;
                }
            }
        } else if (uri != null) {
            i = 2132021275;
        } else {
            int size2 = threadThemeInfo.A0b.size();
            i = 2132021270;
            if (size2 > 1) {
                i = 2132021271;
            }
        }
        return new C25182Brn(drawableA00, uri, AbstractC165637oT.A0U(c29xA0V, AbstractC165627oS.A14(contextA00, str, i), 0), migColorScheme, 50, 66, 20, z);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, Boolean.valueOf(this.A03), this.A02};
    }
}
