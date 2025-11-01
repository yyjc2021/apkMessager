package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.ISj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38617ISj extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C38617ISj() {
        super("FDSNTButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            Object[] objArr = c89744Gn.A03;
            AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) AbstractC36435HSq.A1I(objArr);
            boolean zA1b = AbstractC165617oR.A1b(objArr, 1);
            if (abstractC41993JtO != null && !zA1b) {
                abstractC41993JtO.A06();
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0057  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        int length;
        FbUserSession fbUserSession = this.A00;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, l02, c118825ig);
        boolean z = l02.getBoolean(50, false);
        String string = l02.getString(53);
        String string2 = l02.getString(57);
        String string3 = l02.getString(49);
        String string4 = l02.getString(59);
        String strA03 = L02.A03(l02);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 41);
        int iA0H = AbstractC36435HSq.A0H(c41681s6.A0C);
        try {
            length = string3.length();
        } catch (Exception unused) {
        }
        if (length == 7) {
            i = 65536;
        } else if (length == 9) {
            iA0H = c41681s6.A0E.A08(R.attr._name_removed__res_0x7f040ce7, C01872._name_removed__res_0x7f1801ce);
            i = 2097152;
        } else if (length != 13) {
            i = 4194304;
            if (length != 15) {
            }
        } else {
            iA0H = c41681s6.A0E.A08(R.attr._name_removed__res_0x7f040ce7, C01872._name_removed__res_0x7f1801ce);
            i = 131072;
        }
        int i2 = string2.length() != 5 ? 2 : 4;
        int i3 = i2 | i;
        IJV ijvA05 = IVE.A05(c41681s6);
        ijvA05.A00.A02 = fbUserSession;
        ijvA05.A02.set(0);
        ijvA05.A2M(!z);
        ijvA05.A00.A04 = string4;
        if (abstractC41993JtOA05 == null) {
            strA03 = null;
        }
        ijvA05.A27(strA03);
        ijvA05.A00.A00 = i3;
        ijvA05.A02.set(1);
        ijvA05.A00.A03 = c41681s6.A0F(C38617ISj.class, "FDSNTButtonComponent", AbstractC36436HSr.A1b(abstractC41993JtOA05, z));
        if (string != null) {
            String strReplace = string.replace('-', '_');
            C24750yX.A0C(strReplace);
            K4Z k4z = (K4Z) C272118f.A01(115091);
            Context context = c118825ig.A00;
            C24750yX.A0C(context);
            Drawable drawableA06 = k4z.A06(context, EnumC40079Izt.SIZE_16, EnumC40081Izv.FILLED, strReplace);
            C45811zp c45811zp = C45801zo.A03;
            drawableA06.setColorFilter(C45811zp.A00(iA0H));
            ijvA05.A00.A01 = drawableA06;
        }
        AbstractC88894Cm.A05(ijvA05.A02, ijvA05.A03, 2);
        ijvA05.A0D();
        IVE ive = ijvA05.A00;
        C24750yX.A0C(ive);
        return ive;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
