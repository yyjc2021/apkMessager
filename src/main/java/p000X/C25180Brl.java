package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItem;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItemIcon;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItemUriIcon;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Brl */
/* loaded from: classes6.dex */
public final class C25180Brl extends C1H4 {
    public FbUserSession A00;
    public C41681s6 A01;
    public C57162hE A02;
    public C26796Cjh A03;
    public MigColorScheme A04;
    public InterfaceC36401HRb A05;
    public C22947AuK A06;
    public List A07;

    public static final C1086258j A05(MigColorScheme migColorScheme, String str) {
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
        C24750yX.A0D(interfaceC90634Ku);
        long jHashCode = str.hashCode();
        if (migColorScheme != null) {
            return new C1086258j(null, null, interfaceC90634Ku, null, migColorScheme, str, null, null, null, 4, jHashCode, true);
        }
        throw AnonymousClass001.A0O();
    }

    private final ImmutableList A06(InterfaceC881248q interfaceC881248q, CommunityMessagingCommunityType communityMessagingCommunityType) {
        E7D e7dA01;
        List<CommunityItem> list = this.A07;
        ImmutableList.Builder builder = ImmutableList.builder();
        for (CommunityItem communityItem : list) {
            if (communityItem.A03 == communityMessagingCommunityType) {
                int i = communityItem.A00 ? 2132017803 : 2132017802;
                String str = communityItem.A04;
                String strA09 = AbstractC480029j.A09(interfaceC881248q, str, i);
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                c1083656wA0c.A05(this.A04);
                c1083656wA0c.A00 = communityItem.A02.hashCode();
                C109585Cb c109585CbA00 = AbstractC26531CfF.A00(this.A04, !communityItem.A00);
                CommunityItemIcon communityItemIcon = communityItem.A01;
                if (communityItemIcon instanceof CommunityItemUriIcon) {
                    e7dA01 = AbstractC157497a8.A01(C0C4.A04(((CommunityItemUriIcon) communityItemIcon).A00), AbstractC53282Ze.A06, EnumC53302Zg.ROUND_RECT, this.A04, "", 0);
                    C24750yX.A0F(e7dA01);
                } else {
                    int iA02 = AbstractC93754aD.A0O().A02(EnumC34141dR.A1n);
                    MigColorScheme migColorScheme = this.A04;
                    e7dA01 = AbstractC27714D0z.A01("", iA02, migColorScheme.BCJ(), migColorScheme.CsG(C29V.A09));
                }
                MigColorScheme migColorScheme2 = this.A04;
                ImmutableList immutableListA00 = AbstractC07670Bu.A00(AbstractC16250gj.A1H(c109585CbA00, e7dA01));
                int iA01 = AbstractC22353AkE.A01();
                C24750yX.A0G(migColorScheme2, 0);
                C109645Ch c109645Ch = new C109645Ch();
                c109645Ch.A01 = migColorScheme2;
                c109645Ch.A02 = immutableListA00;
                c109645Ch.A00 = iA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1083656wA0c.A03 = c109645Ch;
                c1083656wA0c.A08(str);
                c1083656wA0c.A01();
                DRR.A00(c1083656wA0c, communityItem, this, 8);
                c1083656wA0c.A0A = strA09;
                InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
                if (interfaceC163557keA00 != null) {
                    builder.add((Object) interfaceC163557keA00);
                }
            }
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(this.A04.BHB()), 2), C29804Dyl.A00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(this.A01, zA1b);
        c93934aXA0X.A2T(this.A04);
        c93934aXA0X.A2S(2132020416);
        DBA dbaA00 = DBA.A00();
        dbaA00.A04 = "save_button";
        DBA.A06(dbaA00, c2h4A0V, 2132020417);
        dbaA00.A0B(this.A04);
        dbaA00.A05 = true;
        c93934aXA0X.A2Y(C24750yX.A07(DBA.A03(dbaA00, this, 42)));
        c93934aXA0X.A2V(this.A05);
        c93934aXA0X.A2a(zA1b);
        c93934aXA0X.A1m(this.A02);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        ImmutableList immutableListA06 = A06(c2h4A0V, CommunityMessagingCommunityType.A03);
        ImmutableList immutableListA062 = A06(c2h4A0V, CommunityMessagingCommunityType.A02);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132020418);
        MigColorScheme migColorScheme = this.A04;
        ArrayList arrayListA1E = AbstractC16250gj.A1E(A05(migColorScheme, strA08));
        if (!immutableListA06.isEmpty()) {
            arrayListA1E.add(A05(migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132033386)));
            arrayListA1E.addAll(immutableListA06);
        }
        if (!immutableListA062.isEmpty()) {
            arrayListA1E.add(A05(migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132022459)));
            arrayListA1E.addAll(immutableListA062);
        }
        C22957AuU c22957AuUA05 = C22945AuI.A05(this.A01);
        c22957AuUA05.A0J();
        c22957AuUA05.A0T();
        c22957AuUA05.A2O(AbstractC07670Bu.A00(arrayListA1E));
        C2SW c2sw = new C2SW();
        c2sw.A01 = 1;
        c2sw.A07 = new C2SX().A00();
        C51982Sb c51982SbACS = c2sw.ACS();
        C22945AuI c22945AuI = c22957AuUA05.A01;
        c22945AuI.A02 = c51982SbACS;
        c22945AuI.A00 = this.A06;
        return AbstractC165607oQ.A0Y(C22957AuU.A06(c22957AuUA05), c41681s6, c2h4A0V, c29xA0W);
    }
}
