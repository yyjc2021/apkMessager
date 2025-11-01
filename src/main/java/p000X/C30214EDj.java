package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.montagemetadata.MontageActorInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.EDj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30214EDj implements EAE {
    public final /* synthetic */ FriendsTabFragment A00;

    public C30214EDj(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    @Override // p000X.EAE
    public void Bwp(Integer num) {
        C22710AqA c22710AqA;
        FriendsTabFragment friendsTabFragment = this.A00;
        Context context = friendsTabFragment.getContext();
        if (context != null) {
            if (num == C0RG.A00 && (c22710AqA = friendsTabFragment.A0Q) != null) {
                FbUserSession fbUserSession = friendsTabFragment.A03;
                synchronized (c22710AqA) {
                    C24750yX.A0G(fbUserSession, 0);
                    C22710AqA.A07(c22710AqA, new C22370AkW(c22710AqA, 39), 0);
                }
            }
            ((AbstractC186918qp) friendsTabFragment.A0u.get()).A03(true, true);
            friendsTabFragment.A0y.get();
            C6HV c6hv = C6HV.A08;
            C6HZ c6hzA00 = C34301GHf.A00(c6hv);
            if (friendsTabFragment.A0L == FriendsSubTabTag.A04) {
                c6hv = C6HV.A0D;
            } else {
                Context contextRequireContext = friendsTabFragment.requireContext();
                C24750yX.A0G(c6hzA00, 0);
                if (c6hzA00 == C6HZ.A04 && !AbstractC147896v0.A0A(contextRequireContext)) {
                    c6hv = C6HV.A0F;
                }
            }
            ((C27499CwC) AbstractC272018e.A09(friendsTabFragment.A0F, 81958)).A00(context, friendsTabFragment.A03, AbstractC147896v0.A02(friendsTabFragment.requireContext(), (C81463qK) friendsTabFragment.A0v.get(), c6hzA00, c6hv), NavigationTrigger.A03("messenger_montage_contacts_tab_composer"));
        }
    }

    @Override // p000X.EAE
    public void CFj(EJ2 ej2, Integer num, HashMap map, long j) throws NumberFormatException {
        FriendsTabFragment friendsTabFragment;
        C22710AqA c22710AqA;
        if (num == C0RG.A00 && (c22710AqA = (friendsTabFragment = this.A00).A0Q) != null) {
            FbUserSession fbUserSession = friendsTabFragment.A03;
            synchronized (c22710AqA) {
                C18O.A1K(fbUserSession, 0, ej2);
                C22710AqA.A07(c22710AqA, new C22549AnT(15, ej2, map, c22710AqA), 0);
            }
        }
        C34941Ghu c34941Ghu = new C34941Ghu(this, ej2, j);
        FriendsTabFragment friendsTabFragment2 = this.A00;
        C0M4 c0m4 = friendsTabFragment2.A0i;
        boolean zA05 = ((C40691qE) c0m4.get()).A05(C18M.A00(49));
        String strA00 = C18M.A00(46);
        if (zA05) {
            if (((C40691qE) c0m4.get()).A06(strA00)) {
                ((C41719JmP) friendsTabFragment2.A1B.get()).A00(friendsTabFragment2.requireContext(), c34941Ghu, null, strA00);
                return;
            } else {
                c34941Ghu.BxF(null);
                return;
            }
        }
        C0M4 c0m42 = friendsTabFragment2.A1A;
        C79Y c79y = (C79Y) c0m42.get();
        Context context = friendsTabFragment2.getContext();
        Preconditions.checkNotNull(context);
        c79y.A07(c34941Ghu, strA00, context.getString(2132022864), friendsTabFragment2.getContext().getString(2132022863));
        ((C79Y) c0m42.get()).A0A(friendsTabFragment2.mFragmentManager, null, strA00);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.EAE
    public void CIn(UserKey userKey, long j) throws Resources.NotFoundException {
        String strA01;
        MontageActorInfo montageActorInfo;
        String strA0l;
        String strA0l2;
        String strA0l3;
        String strA0l4;
        FriendsTabFragment friendsTabFragment = this.A00;
        if (friendsTabFragment.A0Y != C0RG.A0N) {
            userKey.A04();
            C4MP c4mp = (C4MP) friendsTabFragment.A0t.get();
            Context context = friendsTabFragment.getContext();
            Preconditions.checkNotNull(context);
            Resources resources = context.getResources();
            AbstractC272018e.A0F(c4mp);
            try {
                C32680FVw c32680FVw = new C32680FVw();
                c32680FVw.A01 = C271818c.A00(16776);
                Preconditions.checkNotNull(resources);
                c32680FVw.A00 = resources;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                FbUserSession fbUserSession = friendsTabFragment.A03;
                C33743Fus c33743Fus = new C33743Fus(this);
                C0X0 c0x0 = friendsTabFragment.mFragmentManager;
                friendsTabFragment.getContext();
                Preconditions.checkArgument(C18O.A1T((j > 0L ? 1 : (j == 0L ? 0 : -1))));
                User userA00 = ECH.A0f(fbUserSession).A00(userKey);
                if (userA00 == null || (strA01 = ((C2NL) c32680FVw.A01.get()).A01(userA00)) == null) {
                    C64N c64n = (C64N) C1C7.A04(fbUserSession, 98407);
                    H98 h98A00 = C64N.A02(c64n).A00();
                    try {
                        MontageBucketPreview montageBucketPreviewA00 = C64N.A00(c64n, userKey);
                        if (montageBucketPreviewA00 != null) {
                            MontageCard montageCard = montageBucketPreviewA00.A04;
                            MontageMetadata montageMetadata = montageCard.A0A;
                            if (montageMetadata == null || (montageActorInfo = montageMetadata.A04) == null || (strA01 = montageActorInfo.A03) == null || strA01.length() == 0) {
                                MontageUser montageUser = montageCard.A08;
                                strA01 = montageUser != null ? montageUser.A02 : null;
                            }
                            if (h98A00 != null) {
                                h98A00.close();
                            }
                        } else {
                            if (h98A00 != null) {
                                h98A00.close();
                            }
                            strA01 = null;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(h98A00, th);
                            throw th2;
                        }
                    }
                }
                boolean zA0A = AbstractC29281Ij.A0A(strA01);
                Resources resources2 = c32680FVw.A00;
                if (zA0A) {
                    strA0l = resources2.getString(2132027278);
                    strA0l2 = resources2.getString(2132027280);
                    strA0l3 = resources2.getString(2132027276);
                    strA0l4 = resources2.getString(2132027274);
                } else {
                    strA0l = AbstractC93744aC.A0l(resources2, strA01, 2132027279);
                    strA0l2 = AbstractC93744aC.A0l(resources2, strA01, 2132027281);
                    strA0l3 = AbstractC93744aC.A0l(resources2, strA01, 2132027277);
                    strA0l4 = AbstractC93744aC.A0l(resources2, strA01, 2132027275);
                }
                if (c0x0 != null) {
                    C1518378o c1518378o = new C1518378o();
                    c1518378o.A02 = "";
                    GSX gsxA02 = GSX.A02(0);
                    gsxA02.A05 = strA0l;
                    ECI.A1P(gsxA02, c1518378o);
                    GSX gsxA022 = GSX.A02(1);
                    gsxA022.A05 = strA0l2;
                    ECI.A1P(gsxA022, c1518378o);
                    GSX gsxA01 = GSX.A01();
                    gsxA01.A02 = 2;
                    gsxA01.A05 = strA0l3;
                    ECI.A1P(gsxA01, c1518378o);
                    GSX gsxA012 = GSX.A01();
                    gsxA012.A02 = 3;
                    gsxA012.A05 = strA0l4;
                    ECI.A1P(gsxA012, c1518378o);
                    c1518378o.A04 = true;
                    MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
                    menuDialogFragmentA06.A02 = new C35101Gkb(c33743Fus, c32680FVw, userKey, j);
                    menuDialogFragmentA06.A0x(c0x0, "other_user_montage_context_menu");
                }
            } catch (Throwable th3) {
                AbstractC272018e.A0D();
                throw th3;
            }
        }
    }
}
