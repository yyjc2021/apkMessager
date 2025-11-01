package p000X;

import android.content.Context;
import android.os.Parcelable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.communitymessaging.model.CommunityNewBadgeStatus;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.navigation.home.drawer.model.C0160x78af752d;
import com.facebook.messaging.navigation.home.drawer.model.DrawerSnippetInfo;
import com.facebook.messaging.navigation.home.drawer.model.PlaceholderDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.TakenDownCommunityDrawerFolderKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Ar1 */
/* loaded from: classes6.dex */
public final class C22750Ar1 {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public Map A06;
    public Map A07;
    public Map A08;
    public AtomicBoolean A09;

    public final BRK A00(FbUserSession fbUserSession, CommunityMessagingCommunityType communityMessagingCommunityType, CKX ckx) {
        ArrayList arrayListA0t;
        String string;
        String string2;
        BRJ brj;
        Context context = this.A00;
        CommunityMessagingCommunityType communityMessagingCommunityType2 = CommunityMessagingCommunityType.A03;
        String strA0t = C18N.A0t(context, communityMessagingCommunityType == communityMessagingCommunityType2 ? 2132020320 : 2132022586);
        List<Community> list = (List) this.A08.get(communityMessagingCommunityType);
        ViewOnClickListenerC27922DEv viewOnClickListenerC27922DEv = null;
        if (list != null) {
            arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                int i = ((Community) obj).A05;
                if (i != EnumC182918jA.A03.value && i != EnumC182918jA.A05.value) {
                    arrayListA0t.add(obj);
                }
            }
        } else {
            arrayListA0t = null;
        }
        Integer num = communityMessagingCommunityType == communityMessagingCommunityType2 ? C0RG.A0C : C0RG.A0N;
        if (arrayListA0t == null || arrayListA0t.isEmpty()) {
            string = null;
            string2 = null;
        } else {
            string = context.getString(2132020319);
            string2 = context.getString(2132020318);
            viewOnClickListenerC27922DEv = new ViewOnClickListenerC27922DEv(1, communityMessagingCommunityType, fbUserSession, this, num);
        }
        Integer numA0t = AbstractC22354AkF.A0t(this.A09.get() ? 1 : 0);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        if (list != null && !list.isEmpty()) {
            for (Community community : list) {
                C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 98634);
                if (!community.A0a) {
                    EnumC50842Md enumC50842Md = community.A0M;
                    if (enumC50842Md == EnumC50842Md.A05 || enumC50842Md == EnumC50842Md.A03) {
                        Context context2 = this.A00;
                        CKX ckx2 = CKX.A0I;
                        C24750yX.A0G(context2, 1);
                        TakenDownCommunityDrawerFolderKey takenDownCommunityDrawerFolderKey = new TakenDownCommunityDrawerFolderKey(AbstractC22357AkI.A0B(community));
                        C52 c52 = new C52(EnumC34131dQ.A29, EnumC25945CKr.A02.iconColor);
                        String strA0t2 = C18N.A0t(context2, enumC50842Md.ordinal() != 0 ? 2132020392 : 2132020524);
                        String string3 = context2.getString(2132020523);
                        List listA07 = string3 != null ? C24750yX.A07(new DrawerSnippetInfo(C0RG.A00, string3, true)) : null;
                        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                        brj = new BRJ(null, ckx2, c52, takenDownCommunityDrawerFolderKey, C35811gf.A02(), null, strA0t2, listA07);
                    } else {
                        C124535tg c124535tg = (C124535tg) c29931LmA0L.get();
                        String str = community.A0U;
                        C24750yX.A0C(str);
                        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                        CommunityNewBadgeStatus communityNewBadgeStatusA02 = community.A02();
                        C24750yX.A0C(communityNewBadgeStatusA02);
                        boolean zA00 = C124535tg.A00(c124535tg, communityNewBadgeStatusA02, str, str2);
                        C27393CuG c27393CuG = AbstractC26637Ch2.A00;
                        Context context3 = this.A00;
                        if (zA00) {
                            context3.getString(2132029066);
                        }
                        brj = c27393CuG.A00(context3, fbUserSession, community, ckx);
                    }
                    arrayListA0t2.add(brj);
                }
            }
            if (!list.isEmpty() && arrayListA0t2.isEmpty()) {
                String strA0t3 = C18N.A0t(this.A00, communityMessagingCommunityType == communityMessagingCommunityType2 ? 2132033377 : 2132022587);
                PlaceholderDrawerFolderKey placeholderDrawerFolderKey = new PlaceholderDrawerFolderKey("communities");
                Parcelable.Creator creator2 = HeterogeneousMap.CREATOR;
                arrayListA0t2.add(new BRJ(null, ckx, null, placeholderDrawerFolderKey, C35811gf.A02(), null, strA0t3, null));
            }
        }
        if (C18N.A1X(C22937Au9.A00(this.A02.A00), 36320283565113512L) && communityMessagingCommunityType == communityMessagingCommunityType2) {
            String strA0t4 = C18N.A0t(this.A00, 2132021127);
            C0160x78af752d c0160x78af752d = new C0160x78af752d("communities");
            C52 c522 = new C52(EnumC34131dQ.A5n, C29V.A09);
            CKX ckx3 = CKX.A0I;
            Parcelable.Creator creator3 = HeterogeneousMap.CREATOR;
            arrayListA0t2.add(new BRJ(null, ckx3, c522, c0160x78af752d, C35811gf.A02(), null, strA0t4, null));
        }
        return new BRK(viewOnClickListenerC27922DEv, num, numA0t, strA0t, string, string2, arrayListA0t2, false);
    }

    public final void A01(FbUserSession fbUserSession, CommunityMessagingCommunityType communityMessagingCommunityType, C22598AoH c22598AoH) {
        Map map = this.A06;
        map.put(communityMessagingCommunityType, new DGK(1, this, communityMessagingCommunityType, c22598AoH));
        LiveData liveData = (LiveData) this.A07.get(communityMessagingCommunityType);
        if (liveData != null) {
            Object obj = map.get(communityMessagingCommunityType);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            liveData.observeForever((Observer) obj);
        }
        C52742Wq c52742Wq = (C52742Wq) C1C7.A05(fbUserSession, 65699);
        List listA0u = AbstractC22360AkL.A0u(C18O.A06(C273418w.A0B(this.A03), C1DM.A0w));
        c52742Wq.A0J(DTS.A00, AbstractC22357AkI.A0f(this.A05).A00("612618412962237"), listA0u);
    }

    public final void A02(CommunityMessagingCommunityType communityMessagingCommunityType) {
        ThreadKey.A09(-14L);
        this.A07.put(communityMessagingCommunityType, ((C27563Cxd) C273418w.A0D(this.A01)).A00(communityMessagingCommunityType));
    }

    public final void A03(CommunityMessagingCommunityType communityMessagingCommunityType) {
        LiveData liveData;
        Map map = this.A06;
        Observer observer = (Observer) map.get(communityMessagingCommunityType);
        if (observer != null && (liveData = (LiveData) this.A07.get(communityMessagingCommunityType)) != null) {
            liveData.removeObserver(observer);
        }
        map.remove(communityMessagingCommunityType);
    }
}
