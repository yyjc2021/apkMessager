package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsReactionContent;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bcb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24240Bcb extends C1H4 {
    public FbUserSession A00;
    public C22485AmP A01;
    public HighlightsFeedContent A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C24750yX.A0G(c479229a, 0);
        HighlightsFeedContent highlightsFeedContent = this.A02;
        List list = highlightsFeedContent.A0m;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((HighlightsReactionContent) obj).A01 > 0) {
                arrayListA0t.add(obj);
            }
        }
        List<HighlightsReactionContent> listA0s = AbstractC12100Xa.A0s(arrayListA0t, new RX9((Function2) E4V.A00, 1));
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0s);
        for (HighlightsReactionContent highlightsReactionContent : listA0s) {
            long j = highlightsReactionContent.A01;
            int i = (int) j;
            String str2 = highlightsReactionContent.A03;
            if (str2 == null) {
                C2N6.A07(str2, "reaction");
                throw C0RU.createAndThrow();
            }
            boolean z = highlightsReactionContent.A04;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(j);
            sbA0k.append(' ');
            arrayListA1R.add(new MessageReactionCount(str2, AnonymousClass001.A0e(str2, sbA0k), null, i, 0L, z));
        }
        if (arrayListA1R.isEmpty() || (str = highlightsFeedContent.A0V) == null || str.length() == 0) {
            return null;
        }
        C866641o c866641o = (C866641o) AbstractC272018e.A05(32913);
        c866641o.CxP((ThreadViewColorScheme) AbstractC22355AkG.A0q(c479229a, 66153));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AbstractC22363AkO.A1J(c2h4A0V, C01882._name_removed__res_0x7f190027);
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Long l = highlightsFeedContent.A0L;
        Long l2 = highlightsFeedContent.A0J;
        C22485AmP c22485AmP = this.A01;
        FbUserSession fbUserSession = this.A00;
        AbstractC22360AkL.A1Q(c22485AmP, fbUserSession);
        C24762Bl1 c24762Bl1 = new C24762Bl1();
        c24762Bl1.A03 = highlightsFeedContent;
        c24762Bl1.A07 = arrayListA1R;
        c24762Bl1.A06 = str;
        c24762Bl1.A02 = c866641o;
        c24762Bl1.A05 = l;
        c24762Bl1.A04 = l2;
        c24762Bl1.A01 = c22485AmP;
        c24762Bl1.A00 = fbUserSession;
        c24762Bl1.A08 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24762Bl1, c41681s62, c2h4A0V2, c2h4A0V, c29xA0I);
        return C2H5.A0T(c41681s6, c2h4A0V);
    }
}
