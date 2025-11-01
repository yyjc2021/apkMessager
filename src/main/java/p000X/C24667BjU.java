package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.BjU */
/* loaded from: classes6.dex */
public final class C24667BjU extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public DQI A02;
    public MigColorScheme A03;
    public CommunityCategory A04;
    public ImmutableList A05;
    public Boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        MigColorScheme migColorScheme = this.A03;
        DQI dqi = this.A02;
        DBA dbaA00 = DBA.A00();
        dbaA00.A0B(migColorScheme);
        DBA.A06(dbaA00, c479229a, 2132020117);
        C93954aZ c93954aZA03 = DBA.A03(dbaA00, dqi, 33);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Boolean bool = this.A06;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        AbstractC22355AkG.A1H(c93934aXA05, new C22732Aqe(16, c2h4A0V, this, dqi));
        c93934aXA05.A2c(false);
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2S(2132020118);
        c93934aXA05.A2P();
        c93934aXA05.A27("titlebar_view_tag");
        if (!C18O.A1Y(bool, false)) {
            c93954aZA03 = null;
        }
        c93934aXA05.A2W(c93954aZA03);
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA05, dqi, false);
        ImmutableList immutableList = this.A05;
        Object obj = this.A04;
        C27808D5i c27808D5i = new C27808D5i();
        c27808D5i.A03(dqi);
        Object objA00 = AbstractC44809L6o.A00(72);
        if (obj == null) {
            obj = objA00;
        }
        c27808D5i.A01 = obj;
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            CommunityCategory communityCategory = (CommunityCategory) it.next();
            CharSequence charSequence = communityCategory.A01;
            C24750yX.A0C(charSequence);
            c27808D5i.A06(charSequence, communityCategory);
        }
        c27808D5i.A06(c41681s62.A0K(2132020121), objA00);
        DBB dbbA00 = c27464CvYA0T.A00(c41681s62, migColorScheme);
        DBB.A04(c27808D5i, dbbA00);
        return DBB.A00(c41681s6, c2h4A0V, c29x, dbbA00);
    }
}
