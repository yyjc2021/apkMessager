package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bo1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24948Bo1 extends C1H4 {
    public final C273418w A00;
    public final Function1 A01;
    public final FbUserSession A02;
    public final List A03;

    public C24948Bo1(FbUserSession fbUserSession, List list, Function1 function1) {
        C24750yX.A0G(function1, 3);
        this.A02 = fbUserSession;
        this.A03 = list;
        this.A01 = function1;
        this.A00 = AbstractC22354AkF.A0D();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0t(num, c28u, 1), num, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = this.A03;
        if (list.isEmpty()) {
            C18960nH.A0E("EmojiQuickRepliesComponent", "No emojis provided");
            return null;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            char[] chars = Character.toChars(Integer.parseInt(AnonymousClass001.A0h(it), 16));
            C24750yX.A0C(chars);
            arrayListA1R.add(new String(chars));
        }
        Iterator it2 = arrayListA1R.iterator();
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            C0M4 c0m4 = this.A00.A00;
            BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) ((InterfaceC77103i2) c0m4.get()), strA0h);
            if (basicEmojiA03 != null) {
                InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) c0m4.get();
                C41681s6 c41681s62 = c2h4A0V.A00;
                Drawable drawableAlb = interfaceC77103i2.Alb(basicEmojiA03, AbstractC165607oQ.A09(c41681s62).getDimensionPixelSize(C01882._name_removed__res_0x7f19001a));
                String strA00 = basicEmojiA03.A00();
                long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19001f);
                C29X c29xA0K = AbstractC22361AkM.A0K(AbstractC22362AkN.A0Z(null, AbstractC22353AkE.A0n(zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, AbstractC480029j.A02(c2h4A0V)), zA1b ? 1 : 0);
                if (strA00 != null) {
                    c29xA0K = AbstractC165637oT.A0U(c29xA0K, strA00, zA1b ? 1 : 0);
                }
                C29X c29xA0P = AbstractC22361AkM.A0P(c29xA0K, new C22481AmL(strA0h, this, 22));
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
                C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0e(AbstractC22361AkM.A0N(null, c2h4A0V2, num, 2132344848, zA1b ? 1 : 0), c2h4A0V2, 2132344848, zA1b ? 1 : 0), C0RG.A0I, zA1b ? 1 : 0, AbstractC480029j.A00(c2h4A0V2));
                C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableAlb, c2h4A0V2.A00, zA1b ? 1 : 0);
                AbstractC22357AkI.A19(scaleType, c29xA00, c49312FhA0g);
                AbstractC22358AkJ.A1C(c49312FhA0g.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0P);
            }
        }
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA0a);
    }
}
