package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;

/* renamed from: X.CbF */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC26306CbF {
    public static C1GB A00(FbUserSession fbUserSession, C41681s6 c41681s6, E6N e6n, MigColorScheme migColorScheme, ImmutableList immutableList, String str) {
        ImmutableList immutableList2 = immutableList;
        String str2 = str;
        C18P.A1I(fbUserSession, c41681s6);
        AbstractC93754aD.A1M(immutableList, e6n);
        if (str == null || !C27816D5r.A01(immutableList)) {
            if (!((C22937Au9) C272118f.A01(82551)).A02() || !(e6n instanceof EmojiGradientModel)) {
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2R(C01892.groups_communitymessaginggroupthreadimage_circle);
                c49312FhA05.A0G();
                c49312FhA05.A0p(90.0f);
                c49312FhA05.A0a(90.0f);
                AbstractC93744aC.A1E(c49312FhA05, EnumC45451zD.A06);
                C49302Fg c49302FgA2N = c49312FhA05.A2N();
                C24750yX.A0F(c49302FgA2N);
                return c49302FgA2N;
            }
            EmojiGradientModel emojiGradientModel = (EmojiGradientModel) e6n;
            str2 = emojiGradientModel.emoji;
            immutableList2 = emojiGradientModel.integerGradientColors;
        }
        C24750yX.A0J(str2, immutableList2);
        C29Y c29y = C29X.A02;
        return new C25043BpY(fbUserSession, C61692qy.A01(AbstractC165637oT.A0V(C0RG.A00, C28u.CENTER, 1), C0RG.A01, "android.widget.ImageView", 0), migColorScheme, immutableList2, str2, 90.0f, 0);
    }
}
