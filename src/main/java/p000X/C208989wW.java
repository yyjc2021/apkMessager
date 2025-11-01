package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9wW */
/* loaded from: classes5.dex */
public final class C208989wW {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public static SpannableString A00(C0X0 c0x0, FbUserSession fbUserSession, C208989wW c208989wW, String str, String str2) throws Resources.NotFoundException {
        String strA0k;
        Object[] objArr;
        if (str2 == null && (C18N.A1X(C1CO.A08(), 36322624322620598L) || C18N.A1X(C1CO.A08(), 36322624322227376L))) {
            return null;
        }
        Context context = c208989wW.A00;
        C24750yX.A0G(context, 0);
        Resources resources = context.getResources();
        if (str2 == null) {
            if (str == null) {
                strA0k = AbstractC93744aC.A0k(resources, 2132029371);
                objArr = new Object[0];
            } else {
                strA0k = AbstractC93744aC.A0k(resources, 2132029369);
                objArr = new Object[]{str};
            }
        } else if (str == null) {
            strA0k = AbstractC93744aC.A0k(resources, 2132029377);
            objArr = new Object[]{str2};
        } else {
            strA0k = AbstractC93744aC.A0k(resources, 2132029376);
            objArr = new Object[]{str2, str};
        }
        String strA00 = StringLocaleUtil.A00(strA0k, objArr);
        String strA002 = StringLocaleUtil.A00(AbstractC93744aC.A0k(context.getResources(), C18N.A1X(C1CO.A08(), 36317702289896214L) ? 2132019541 : 2132029370), new Object[0]);
        A8A a8a = new A8A(4, AbstractC272018e.A09(c208989wW.A02, 67857), context, fbUserSession, c0x0);
        EFW efw = (EFW) AbstractC272018e.A09(c208989wW.A02, 101105);
        Context context2 = c208989wW.A00;
        AbstractC30254EFd abstractC30254EFdA01 = efw.A01(context2, a8a, (MigColorScheme) c208989wW.A01.get(), C0RG.A00);
        C0DK c0dk = new C0DK(context2.getResources());
        c0dk.A03(strA00);
        c0dk.A03(" ");
        AbstractC165617oR.A15(c0dk, strA002, abstractC30254EFdA01, 33);
        return c0dk.A00();
    }

    public SpannableString A01(FbUserSession fbUserSession, String str) {
        EFW efw = (EFW) AbstractC272018e.A09(this.A02, 101105);
        Object objA01 = C272118f.A01(100027);
        Context context = this.A00;
        AbstractC30254EFd abstractC30254EFdA01 = efw.A01(context, new A7t(3, fbUserSession, this, objA01), (MigColorScheme) this.A01.get(), C0RG.A00);
        C0DK c0dk = new C0DK(context.getResources());
        c0dk.A03(str);
        c0dk.A03(" ");
        c0dk.A06(abstractC30254EFdA01, "[[public-info]]", context.getString(2132029367), 33);
        return c0dk.A00();
    }
}
