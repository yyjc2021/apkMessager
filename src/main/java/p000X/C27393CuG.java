package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerSnippetInfo;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.CuG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27393CuG {
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final BRJ A00(Context context, FbUserSession fbUserSession, Community community, CKX ckx) {
        boolean z;
        boolean z2;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        String str = community.A0U;
        long jA09 = AbstractC93734aB.A09(str);
        String str2 = community.A0T;
        C24750yX.A0C(str2);
        CommunityDrawerFolderKey communityDrawerFolderKey = new CommunityDrawerFolderKey(community.A0J, str2, jA09);
        int i = community.A0C;
        String str3 = community.A0X;
        C24750yX.A0C(str3);
        C51 c51 = new C51();
        c51.A00 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str4 = community.A0W;
        C24750yX.A0C(str4);
        C478428q c478428q = new C478428q();
        c478428q.A01(Community.class, community);
        HeterogeneousMap heterogeneousMapA00 = AbstractC26466Ce0.A00(context, fbUserSession, c478428q.A00(), i);
        Integer numValueOf = Integer.valueOf(community.A01);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
        C272118f.A01(99147);
        C271818c c271818cA00 = C271818c.A00(65608);
        int i2 = community.A08;
        String str5 = community.A0Z;
        Integer numValueOf2 = Integer.valueOf(community.A05);
        DrawerSnippetInfo drawerSnippetInfo = new DrawerSnippetInfo(C0RG.A01, str5, C18O.A1W(AbstractC181028fT.A00(numValueOf2), EnumC182918jA.A03));
        DrawerSnippetInfo drawerSnippetInfo2 = new DrawerSnippetInfo(C0RG.A0C, str5, C18O.A1W(AbstractC181028fT.A00(numValueOf2), EnumC182918jA.A05));
        if (AbstractC181028fT.A00(numValueOf2) == EnumC182918jA.A04) {
            z = community.A0B > 0;
        }
        DrawerSnippetInfo drawerSnippetInfo3 = new DrawerSnippetInfo(C0RG.A0Y, str5, z);
        DrawerSnippetInfo drawerSnippetInfo4 = new DrawerSnippetInfo(C0RG.A0N, str5, C18O.A1W(AbstractC181028fT.A00(numValueOf2), EnumC182918jA.A02));
        if (str5 == null || str5.length() <= 0 || !((C52712Wn) c29931LmA0L.get()).A00(63, Long.parseLong(str))) {
            z2 = false;
        } else {
            z2 = true;
            if (!((C52712Wn) c29931LmA0L.get()).A00(10, Long.parseLong(str))) {
            }
        }
        return new BRJ(null, ckx, c51, communityDrawerFolderKey, heterogeneousMapA00, numValueOf, str4, AbstractC16250gj.A1H(drawerSnippetInfo, drawerSnippetInfo2, drawerSnippetInfo3, drawerSnippetInfo4, new DrawerSnippetInfo(C0RG.A00, str5, z2), new DrawerSnippetInfo(C0RG.A0j, AbstractC93744aC.A0l(context.getResources(), C0RB.A00(C18N.A0F(context), Integer.valueOf(i2), null, zA0Q, zA0Q, false), 2132030943), C18N.A1X(C1CO.A08(), 36317710879830853L) && AbstractC22360AkL.A1W(c271818cA00) && i2 > 0)));
    }
}
