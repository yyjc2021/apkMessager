package p000X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.richresponse.section.C0374xfa461fb0;
import java.util.List;

/* renamed from: X.9OO */
/* loaded from: classes5.dex */
public final class C9OO extends C1H4 {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final Capabilities A02;
    public final InterfaceC22051Aen A03;
    public final InterfaceC164647mX A04;
    public final InterfaceC22290AjA A05;
    public final AbstractC187958sr A06;
    public final Integer A07;
    public final String A08;
    public final List A09;
    public final boolean A0A;

    public /* synthetic */ C9OO(FbUserSession fbUserSession, MigColorScheme migColorScheme, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX, InterfaceC22290AjA interfaceC22290AjA, AbstractC187958sr abstractC187958sr, Integer num, String str, List list, int i, boolean z) {
        z = (i & 256) != 0 ? true : z;
        C169277vg c169277vg = new C169277vg();
        num = (i & 1024) != 0 ? null : num;
        C18Q.A0J(1, fbUserSession, migColorScheme, interfaceC22290AjA, abstractC187958sr);
        AbstractC165617oR.A1U(interfaceC164647mX, 5, capabilities);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        this.A05 = interfaceC22290AjA;
        this.A06 = abstractC187958sr;
        this.A04 = interfaceC164647mX;
        this.A08 = str;
        this.A09 = list;
        this.A02 = capabilities;
        this.A0A = z;
        this.A03 = c169277vg;
        this.A07 = num;
    }

    public static final C2H1 A05(InterfaceC881248q interfaceC881248q, C9OO c9oo, CharSequence charSequence) {
        C29T c29t = C29T.A09;
        int iBIY = c9oo.A05.BIY(C41681s6.A00(interfaceC881248q.AgU()), c9oo.A04);
        C2O6 c2o6 = new C2O6(iBIY, iBIY);
        C21290AFv c21290AFv = C21290AFv.A00;
        MigColorScheme migColorScheme = c9oo.A01;
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c2o6, null, c29t, migColorScheme, c21290AFv, charSequence, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0015  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        CharSequence charSequence;
        Object spannableString;
        Object spannableString2;
        AbstractC40254J6r abstractC40254J6r;
        String strA00;
        AbstractC40254J6r abstractC40254J6r2;
        String strA002;
        C24750yX.A0G(c479229a, 0);
        if (this.A0A) {
            z = C6EI.A0G(this.A04);
        }
        InterfaceC164647mX interfaceC164647mX = this.A04;
        if (!(interfaceC164647mX instanceof C113955Wf)) {
            return null;
        }
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        AbstractC187958sr abstractC187958sr = this.A06;
        String str = this.A08;
        C130956Dz c130956DzA04 = AbstractC187088rA.A04(abstractC187958sr.A02(this.A02, abstractC187088rA, str));
        if (c130956DzA04 == null || (charSequence = c130956DzA04.A00) == null) {
            charSequence = str;
        }
        CharSequence charSequence2 = charSequence;
        List list = this.A09;
        List list2 = list;
        if (list == null) {
            list = C17700kr.A00;
        }
        if (list.isEmpty() || (abstractC40254J6r2 = (AbstractC40254J6r) AbstractC12100Xa.A0V(list)) == null || (strA002 = abstractC40254J6r2.A00()) == null || strA002.length() <= 0) {
            spannableString = new SpannableString(charSequence2);
        } else {
            Object objA01 = C188018sx.A01(c479229a, this, new Object[0], 39);
            Object objA00 = C2J4.A00(c479229a, new C22687Apn(31, charSequence2, c479229a, objA01, list), new Object[]{str, list});
            C2JG c2jgA00 = C2JB.A00(c479229a, new C187658sI(objA00, 0));
            AbstractC51102Nw.A00(c479229a, new C22684Apk(c2jgA00, c479229a, objA00, list, objA01, (InterfaceC09350Kg) null, 40), new Object[]{list, str});
            spannableString = c2jgA00.A00();
        }
        CharSequence charSequence3 = (CharSequence) spannableString;
        if (list2 == null) {
            list2 = C17700kr.A00;
        }
        if (list2.isEmpty() || !((abstractC40254J6r = (AbstractC40254J6r) AbstractC12100Xa.A0V(list2)) == null || (strA00 = abstractC40254J6r.A00()) == null || strA00.length() <= 0)) {
            spannableString2 = new SpannableString(charSequence3);
        } else {
            C2JG c2jgA002 = C2JB.A00(c479229a, new C188018sx(38, charSequence3, list2));
            AbstractC51102Nw.A00(c479229a, new C0374xfa461fb0(c479229a, c2jgA002, this, charSequence3, list2, null), new Object[]{list2, str});
            spannableString2 = c2jgA002.A00();
        }
        CharSequence charSequence4 = (CharSequence) spannableString2;
        Integer num = this.A07;
        if (num != null) {
            int length = charSequence4.length();
            int iIntValue = num.intValue();
            if (length > iIntValue) {
                charSequence4 = AbstractC40485JGe.A00(charSequence4, iIntValue, true).A00;
            }
        }
        SpannedString spannedString = new SpannedString(charSequence4);
        if (!z) {
            return A05(c479229a, this, spannedString);
        }
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        return new C38547IPo(spannedString, fbUserSession, C187128rE.A00(this, c479229a, 38), this.A05.BIY(C41681s6.A00(c479229a.A06), abstractC187088rA), 16, 1000L);
    }
}
