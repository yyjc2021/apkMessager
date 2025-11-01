package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8ZU */
/* loaded from: classes5.dex */
public final class C8ZU extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C8ZT A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C178048Yr A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A04;

    public C8ZU() {
        super("AdminMessageWithLinkComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            C8ZT c8zt = ((C8ZU) c4aq).A02;
            C18P.A1I(c8zt, view);
            View.OnClickListener onClickListener = c8zt.A01;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C8ZT c8zt = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(interfaceC187048r6, 2);
        C24750yX.A0G(c8zt, 3);
        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C272118f.A01(66287);
        Context context = c41681s6.A0C;
        Resources resources = context.getResources();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        C24750yX.A0F(resources);
        C0DK c0dk = new C0DK(resources, spannableStringBuilder);
        String str = c8zt.A03;
        if (str != null) {
            c0dk.A03(str);
        }
        Drawable drawable = c8zt.A00;
        if (drawable != null) {
            int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, AbstractC93754aD.A0E().getDisplayMetrics());
            drawable.setBounds(0, 0, iApplyDimension, iApplyDimension);
            c0dk.A05(new C58572jt(drawable, 8, 8, 1), 33);
            c0dk.A03("\u00a0");
            c0dk.A01();
        }
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(interfaceC187048r6.BOV());
        C179648cS c179648cS = new AbstractC36574HZh() { // from class: X.8cS
            public C179648cS() {
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                C24750yX.A0G(view, 0);
                View.OnClickListener onClickListener = c8zt.A01;
                if (onClickListener == null) {
                    throw AnonymousClass001.A0O();
                }
                onClickListener.onClick(view);
            }
        };
        StyleSpan styleSpan = new StyleSpan(1);
        String strA0k = c8zt.A02;
        if (strA0k == null) {
            strA0k = AbstractC93744aC.A0k(resources, 2132027075);
        }
        if (!c8zt.A04 && c8zt.A01 != null) {
            c0dk.A03("\u00a0");
            c0dk.A05(foregroundColorSpan, 18);
            c0dk.A05(c179648cS, 18);
            c0dk.A05(styleSpan, 18);
            c0dk.A03(strA0k);
            c0dk.A01();
            c0dk.A01();
            c0dk.A01();
        }
        SpannableString spannableStringA00 = c0dk.A00();
        interfaceC77103i2.A7c(spannableStringA00, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190030));
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2t(false);
        c2heA05.A2p(interfaceC187048r6.B0P());
        c2heA05.A2q(spannableStringA00);
        int iBOW = interfaceC187048r6.BOW();
        c2heA05.A2n(new C2O6(iBOW, iBOW));
        c2heA05.A1t(AnonymousClass277.HORIZONTAL, 16.0f);
        c2heA05.A2o(C29T.A04);
        c2heA05.A2O(Layout.Alignment.ALIGN_CENTER);
        c2heA05.A2A("admin_message");
        c2heA05.A2s(true);
        C26u c26uA01 = C26D.A01(c41681s6, null, C01942._name_removed__res_0x7f1f0011);
        c26uA01.A2R(C28u.CENTER);
        c26uA01.A2O(c2heA05);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A00, this.A03, this.A01, this.A02};
    }
}
