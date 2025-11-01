package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.banuser.banuserconfirmation.BanUserConfirmationFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyD */
/* loaded from: classes7.dex */
public final class C32053EyD extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Bundle A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public LifecycleOwner A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC875145m A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28011By A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ParcelableSecondaryData A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C32053EyD() {
        super("ThreadActionsMenuListComponent");
    }

    public static AnonymousClass271 A05(EnumC34131dQ enumC34131dQ, C41681s6 c41681s6, C89744Gn c89744Gn, MigColorScheme migColorScheme, String str) {
        DAl dAl = new DAl();
        dAl.A07 = migColorScheme;
        dAl.A08(str);
        dAl.A08 = str;
        dAl.A04 = Gv5.A03(c89744Gn, 89);
        dAl.A03 = C158027b5.A00(AbstractC22356AkH.A09(enumC34131dQ, (C45761zk) AbstractC22354AkF.A0u(), migColorScheme), "", migColorScheme.B7P(), 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C58H c58hA05 = C58G.A05(c41681s6);
        c58hA05.A2P(dAl.A05());
        anonymousClass273A01.A2P(c58hA05.A2N());
        anonymousClass273A01.A1a(c89744Gn);
        anonymousClass273A01.A0I();
        return anonymousClass273A01.A00;
    }

    public static C31840EuF A06(C41681s6 c41681s6) {
        C32053EyD c32053EyD = new C32053EyD();
        C31840EuF c31840EuF = new C31840EuF(c32053EyD, c41681s6, 0, 0);
        c31840EuF.A03 = new String[]{"colorScheme", "contextualProfileActionsListener", "extraData", "fbUserSession", "folderName", "fragmentManager", "lifecycleOwner", "profileBundle", "threadCapabilities", "threadSummary", "user"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(11);
        c31840EuF.A02 = bitSetA1D;
        c31840EuF.A01 = c32053EyD;
        c31840EuF.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31840EuF;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException, NumberFormatException {
        EVt eVt;
        User userA02;
        EVt eVt2;
        User userA022;
        ThreadKey threadKey;
        switch (c89744Gn.A01) {
            case -1123446137:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                ((C32098Eyw) AbstractC165617oR.A0K(c41681s6)).A00.A01(c41681s6.A0C, ((C32053EyD) c4aq).A03, (String) c89744Gn.A03[0]);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -955965739:
                C35254Gon c35254Gon = (C35254Gon) ((C32053EyD) c89744Gn.A00.A01).A07;
                if (2 - c35254Gon.f1900$t != 0 || (userA02 = EVt.A02((eVt = (EVt) c35254Gon.A00))) == null || eVt.A06 == null) {
                    return null;
                }
                C0M4 c0m4 = eVt.A0M;
                long jGenerateNewFlowId = ECF.A0y(c0m4).generateNewFlowId(57147394);
                C18O.A1I(ECF.A0y(c0m4), "profile", jGenerateNewFlowId, false);
                C134876Uj c134876Uj = eVt.A0A;
                Preconditions.checkNotNull(c134876Uj);
                c134876Uj.A00 = new C35534Gtx(c35254Gon, userA02);
                C134876Uj c134876Uj2 = eVt.A0A;
                Preconditions.checkNotNull(c134876Uj2);
                FbUserSession fbUserSession = eVt.A04;
                Preconditions.checkNotNull(fbUserSession);
                c134876Uj2.A01(eVt.A01, fbUserSession, eVt.A06, userA02, jGenerateNewFlowId);
                EVt.A04(eVt, userA02, C0RG.A00);
                return null;
            case -816972052:
                C35254Gon c35254Gon2 = (C35254Gon) ((C32053EyD) c89744Gn.A00.A01).A07;
                if (2 - c35254Gon2.f1900$t == 0) {
                    EVt eVt3 = (EVt) c35254Gon2.A00;
                    if (eVt3.A06 != null && eVt3.A01 != null && eVt3.mFragmentManager != null) {
                        C34225GDi c34225GDiA01 = GPY.A01(eVt3);
                        c34225GDiA01.A02 = "leave_conversation";
                        C34225GDi.A00(eVt3, c34225GDiA01);
                        C34678GdW c34678GdW = eVt3.A05;
                        Preconditions.checkNotNull(c34678GdW);
                        FbUserSession fbUserSession2 = eVt3.A04;
                        Preconditions.checkNotNull(fbUserSession2);
                        c34678GdW.A03(eVt3.mFragmentManager, fbUserSession2, new C35144GlJ(c35254Gon2, 3), eVt3.A06, null, true);
                        return null;
                    }
                }
                return null;
            case -664439284:
                C32053EyD c32053EyD = (C32053EyD) c89744Gn.A00.A01;
                FbUserSession fbUserSession3 = c32053EyD.A03;
                User user = c32053EyD.A09;
                C0X0 c0x0 = c32053EyD.A01;
                ThreadSummary threadSummary = c32053EyD.A06;
                EBN ebn = c32053EyD.A07;
                if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                    ebn.C13("ban_user_dialog_open");
                    long j = threadKey.A04;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    BanUserConfirmationFragment banUserConfirmationFragmentA00 = AbstractC33246FmM.A00(user, j);
                    C24750yX.A0G(c0x0, 0);
                    banUserConfirmationFragmentA00.A0x(c0x0, "BanUserConfirmationFragment");
                    if (C2TH.A08(threadSummary)) {
                        C272118f.A01(100340);
                        Long lA0j = AbstractC165617oR.A0j(threadKey);
                        long j2 = Long.parseLong(user.A17);
                        C24750yX.A0G(fbUserSession3, 0);
                        C30185ECc.A0A(fbUserSession3, lA0j, null, AbstractC22360AkL.A0u(j2), null, 71, 2, 35, 9, 1);
                        return null;
                    }
                }
                return null;
            case -600400114:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                Object[] objArr = c89744Gn.A03;
                Boolean bool = (Boolean) objArr[0];
                ThreadSummary threadSummary2 = (ThreadSummary) objArr[1];
                C32053EyD c32053EyD2 = (C32053EyD) c4aq2;
                FbUserSession fbUserSession4 = c32053EyD2.A03;
                User user2 = c32053EyD2.A09;
                EBN ebn2 = c32053EyD2.A07;
                C34225GDi c34225GDi = (C34225GDi) C28231Dh.A01(c41681s62.A0C, 100129);
                ebn2.Bs0(new H5O(fbUserSession4, C271818c.A00(100340), C271918d.A00(100163), threadSummary2, (C48332Ba) C1C7.A04(fbUserSession4, 65744), user2, c34225GDi, bool));
                return null;
            case -111676229:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                C32053EyD c32053EyD3 = (C32053EyD) c4aq3;
                FbUserSession fbUserSession5 = c32053EyD3.A03;
                User user3 = c32053EyD3.A09;
                EBN ebn3 = c32053EyD3.A07;
                C35146GlL c35146GlL = new C35146GlL(1, c41681s63, C28231Dh.A01(c41681s63.A0C, 100129), fbUserSession5, user3);
                C35254Gon c35254Gon3 = (C35254Gon) ebn3;
                if (2 - c35254Gon3.f1900$t != 0) {
                    return null;
                }
                EVt eVt4 = (EVt) c35254Gon3.A00;
                User userA023 = EVt.A02(eVt4);
                Preconditions.checkNotNull(userA023);
                C34225GDi c34225GDiA012 = GPY.A01(eVt4);
                c34225GDiA012.A02 = "remove_admin_dialog_open";
                C34225GDi.A00(eVt4, c34225GDiA012);
                C34678GdW c34678GdW2 = eVt4.A05;
                Preconditions.checkNotNull(c34678GdW2);
                UserKey userKey = userA023.A0n;
                String str = userA023.A0a.displayName;
                ThreadSummary threadSummary3 = eVt4.A06;
                Preconditions.checkNotNull(threadSummary3);
                c34678GdW2.A05(eVt4.mFragmentManager, new C35145GlK(c35254Gon3, c35146GlL, 3), threadSummary3, userKey, str);
                return null;
            case 937251856:
                C35254Gon c35254Gon4 = (C35254Gon) ((C32053EyD) c89744Gn.A00.A01).A07;
                if (2 - c35254Gon4.f1900$t != 0 || (userA022 = EVt.A02((eVt2 = (EVt) c35254Gon4.A00))) == null || eVt2.A06 == null) {
                    return null;
                }
                GSY gsy = (GSY) eVt2.A0G.get();
                Preconditions.checkNotNull(eVt2.A04);
                gsy.A07(eVt2.A06.A0i, "thread_members_settings");
                AbstractC33062FjJ.A00(eVt2.A06, userA022, null).A0x(eVt2.getChildFragmentManager(), "set_nickname");
                return null;
            case 1957836517:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s64 = c1gf4.A00;
                C32053EyD c32053EyD4 = (C32053EyD) c4aq4;
                FbUserSession fbUserSession6 = c32053EyD4.A03;
                User user4 = c32053EyD4.A09;
                EBN ebn4 = c32053EyD4.A07;
                C35146GlL c35146GlL2 = new C35146GlL(0, c41681s64, C28231Dh.A01(c41681s64.A0C, 100129), fbUserSession6, user4);
                C35254Gon c35254Gon5 = (C35254Gon) ebn4;
                if (2 - c35254Gon5.f1900$t != 0) {
                    return null;
                }
                EVt eVt5 = (EVt) c35254Gon5.A00;
                User userA024 = EVt.A02(eVt5);
                Preconditions.checkNotNull(userA024);
                C34225GDi c34225GDiA013 = GPY.A01(eVt5);
                c34225GDiA013.A02 = "make_admin_dialog_open";
                C34225GDi.A00(eVt5, c34225GDiA013);
                C34678GdW c34678GdW3 = eVt5.A05;
                Preconditions.checkNotNull(c34678GdW3);
                FbUserSession fbUserSession7 = eVt5.A04;
                Preconditions.checkNotNull(fbUserSession7);
                UserKey userKey2 = userA024.A0n;
                String str2 = userA024.A0a.displayName;
                ThreadSummary threadSummary4 = eVt5.A06;
                Preconditions.checkNotNull(threadSummary4);
                c34678GdW3.A04(eVt5.mFragmentManager, fbUserSession7, new C35145GlK(c35254Gon5, c35146GlL2, 2), threadSummary4, userKey2, str2);
                return null;
            case 1972666997:
                C1GF c1gf5 = c89744Gn.A00;
                C4AQ c4aq5 = c1gf5.A01;
                C41681s6 c41681s65 = c1gf5.A00;
                ((C32098Eyw) AbstractC165617oR.A0K(c41681s65)).A00.A02(c41681s65.A0C, ((C32053EyD) c4aq5).A03, (String) c89744Gn.A03[0]);
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0347 A[LOOP:1: B:272:0x0341->B:274:0x0347, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03c8  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        ThreadKey threadKey;
        EnumC52332Tp enumC52332Tp;
        EnumC52332Tp enumC52332Tp2;
        GB4 gb4;
        boolean z;
        C4GG it;
        boolean zA04;
        MarketplaceThreadData marketplaceThreadData;
        String str;
        String str2;
        C32098Eyw c32098Eyw = (C32098Eyw) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A03;
        ThreadSummary threadSummary = this.A06;
        Capabilities capabilities = this.A0A;
        User user = this.A09;
        MigColorScheme migColorScheme = this.A08;
        EnumC28011By enumC28011By = this.A05;
        ParcelableSecondaryData parcelableSecondaryData = this.A0B;
        EBN ebn = this.A07;
        C0X0 c0x0 = this.A01;
        InterfaceC875145m interfaceC875145m = this.A04;
        boolean z2 = this.A0C;
        LifecycleOwner lifecycleOwner = this.A02;
        C2MG c2mg = c32098Eyw.A01;
        C26113CSh c26113CSh = c32098Eyw.A02;
        Context context = c41681s6.A0C;
        Fh6 fh6 = (Fh6) AbstractC272018e.A07(context, 100127);
        String str3 = ((FbUserSessionImpl) fbUserSession).A00;
        Fh9 fh9 = (Fh9) C28231Dh.A01(context, 100125);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0T();
        c26uA01.A0s(8.0f);
        if (enumC28011By == null || !(enumC28011By == EnumC28011By.A0E || enumC28011By == EnumC28011By.A0F)) {
            if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
                return new C479929i();
            }
            boolean zA1X = AbstractC93744aC.A1X(user.A02(), C2MA.NOT_BLOCKED);
            String str4 = user.A17;
            boolean zEquals = str4.equals(str3);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            if (capabilities == null ? threadKey.A1L() : capabilities.A00(9)) {
                builderA0x.add((Object) A05(EnumC34131dQ.A7S, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", 937251856), migColorScheme, context.getString(2132020919)));
            }
            if (fh9.A02(c2mg, threadSummary, user, zEquals)) {
                builderA0x.add((Object) A05(EnumC34131dQ.A3o, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", 1957836517), migColorScheme, context.getString(2132020921)));
            }
            if (fh9.A01(fbUserSession, c2mg, threadSummary, zEquals)) {
                builderA0x.add((Object) A05(EnumC34131dQ.A2K, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", -111676229), migColorScheme, context.getString(2132020922)));
            }
            if (!zEquals && (marketplaceThreadData = threadSummary.A0l) != null) {
                MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A01;
                if (marketplaceThreadUserData != null && (str2 = marketplaceThreadUserData.A08) != null && str4.equals(str2)) {
                    builderA0x.add((Object) A05(EnumC34131dQ.A1h, c41681s6, c41681s6.A0G(C32053EyD.class, "ThreadActionsMenuListComponent", new Object[]{str4}, 1972666997), migColorScheme, context.getString(2132020926)));
                }
                MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData.A00;
                if (marketplaceThreadUserData2 != null && (str = marketplaceThreadUserData2.A08) != null && str4.equals(str)) {
                    builderA0x.add((Object) A05(EnumC34131dQ.A1h, c41681s6, c41681s6.A0G(C32053EyD.class, "ThreadActionsMenuListComponent", new Object[]{str4}, -1123446137), migColorScheme, context.getString(2132020925)));
                }
            }
            boolean zA1L = threadKey.A1L();
            if ((zA1L || threadKey.A1P() || threadKey.A11() || ThreadKey.A0a(threadKey) || threadKey.A18()) && fh6.A01(fbUserSession, user)) {
                builderA0x.add((Object) A05(EnumC34131dQ.A58, c41681s6, c41681s6.A0G(C32053EyD.class, "ThreadActionsMenuListComponent", new Object[]{Boolean.valueOf(zA1X), threadSummary}, -600400114), migColorScheme, context.getString(zA1X ? 2132020928 : 2132020918)));
                C24750yX.A0G(c2mg, 4);
                if (!threadKey.A1F() && !zEquals && !fh9.A06.A03(C5T5.A02(threadSummary)) && (zA1L || threadKey.A1P() || threadKey.A18() || threadKey.A11() || C2NJ.A02(str4, C2P5.A04(threadSummary)) == null)) {
                    zA04 = ((C113355Tl) C273418w.A0D(fh9.A01)).A04(threadSummary);
                    boolean zA1a = ECI.A1a(fh9.A01, threadSummary);
                    if (zA04 || (zA1a && c2mg != C2MG.A02)) {
                        builderA0x.add((Object) A05(EnumC34131dQ.A2K, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", -955965739), migColorScheme, context.getString(C2TH.A04(threadSummary) ? 2132020923 : 2132020924)));
                    }
                }
                enumC52332Tp = threadSummary.A0U;
                enumC52332Tp2 = EnumC52332Tp.A08;
                if ((enumC52332Tp != enumC52332Tp2 || enumC52332Tp == EnumC52332Tp.A09) && fh6.A01(fbUserSession, user) && ECI.A1a(fh6.A03, threadSummary)) {
                    builderA0x.add((Object) A05(EnumC34131dQ.A58, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", -664439284), migColorScheme, context.getString(C2TH.A04(threadSummary) ? 2132020917 : 2132020916)));
                    gb4 = (GB4) C273418w.A0D(fh9.A04);
                    boolean zA08 = C2TH.A08(threadSummary);
                    boolean zA07 = C2TH.A07(threadSummary);
                    if (!ECI.A1a(gb4.A03, threadSummary)) {
                        if (zA1L || threadKey.A1P() || threadKey.A11()) {
                            z = threadSummary.A29;
                            if (z && zEquals) {
                                builderA0x.add((Object) A05(EnumC34131dQ.A4e, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", -816972052), migColorScheme, context.getString(2132020920)));
                            }
                        }
                        it = builderA0x.build().iterator();
                        while (it.hasNext()) {
                            c26uA01.A2P((C1GB) it.next());
                        }
                    } else if (zA08) {
                        C273418w.A0G(gb4.A01);
                        z = !C18P.A1O();
                        if (z) {
                            builderA0x.add((Object) A05(EnumC34131dQ.A4e, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", -816972052), migColorScheme, context.getString(2132020920)));
                        }
                        it = builderA0x.build().iterator();
                        while (it.hasNext()) {
                        }
                    } else {
                        if (!zA07) {
                        }
                        it = builderA0x.build().iterator();
                        while (it.hasNext()) {
                        }
                    }
                } else {
                    boolean zA1P = ECJ.A1P(fh6.A00, 98344);
                    if (C273418w.A0D(fh6.A06) == C02P.A0Q && !C24750yX.areEqual(ECH.A0y(ECH.A0i(fh6.A04)), str4) && zA1P && ECI.A1a(fh6.A03, threadSummary) && ((enumC52332Tp == enumC52332Tp2 || enumC52332Tp == EnumC52332Tp.A09) && !user.A2H)) {
                        C273418w.A0G(fh6.A02);
                        builderA0x.add((Object) A05(EnumC34131dQ.A58, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", -664439284), migColorScheme, context.getString(C2TH.A04(threadSummary) ? 2132020917 : 2132020916)));
                    }
                    gb4 = (GB4) C273418w.A0D(fh9.A04);
                    boolean zA082 = C2TH.A08(threadSummary);
                    boolean zA072 = C2TH.A07(threadSummary);
                    if (!ECI.A1a(gb4.A03, threadSummary)) {
                    }
                }
            } else {
                C24750yX.A0G(fbUserSession, 0);
                if ((C2TH.A04(threadSummary) && fh6.A01(fbUserSession, user)) || fh6.A02(threadSummary, user)) {
                }
                C24750yX.A0G(c2mg, 4);
                if (!threadKey.A1F()) {
                    zA04 = ((C113355Tl) C273418w.A0D(fh9.A01)).A04(threadSummary);
                    boolean zA1a2 = ECI.A1a(fh9.A01, threadSummary);
                    if (zA04) {
                        builderA0x.add((Object) A05(EnumC34131dQ.A2K, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", -955965739), migColorScheme, context.getString(C2TH.A04(threadSummary) ? 2132020923 : 2132020924)));
                    }
                }
                enumC52332Tp = threadSummary.A0U;
                enumC52332Tp2 = EnumC52332Tp.A08;
                if (enumC52332Tp != enumC52332Tp2) {
                    builderA0x.add((Object) A05(EnumC34131dQ.A58, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", -664439284), migColorScheme, context.getString(C2TH.A04(threadSummary) ? 2132020917 : 2132020916)));
                    gb4 = (GB4) C273418w.A0D(fh9.A04);
                    boolean zA0822 = C2TH.A08(threadSummary);
                    boolean zA0722 = C2TH.A07(threadSummary);
                    if (!ECI.A1a(gb4.A03, threadSummary)) {
                    }
                } else {
                    builderA0x.add((Object) A05(EnumC34131dQ.A58, c41681s6, c41681s6.A0E(C32053EyD.class, "ThreadActionsMenuListComponent", -664439284), migColorScheme, context.getString(C2TH.A04(threadSummary) ? 2132020917 : 2132020916)));
                    gb4 = (GB4) C273418w.A0D(fh9.A04);
                    boolean zA08222 = C2TH.A08(threadSummary);
                    boolean zA07222 = C2TH.A07(threadSummary);
                    if (!ECI.A1a(gb4.A03, threadSummary)) {
                    }
                }
            }
        } else if (c26113CSh == null || c26113CSh.A00 != 0) {
            C273418w.A0C(((Cxj) AbstractC272018e.A05(83049)).A00).markerEnd(231291490, (short) 2);
            MemberActionsState memberActionsState = c26113CSh != null ? c26113CSh.A01 : null;
            String strA00 = AbstractC22351AkC.A00(286);
            C26140CTq c26140CTq = new C26140CTq();
            c26140CTq.A02 = threadSummary;
            c26140CTq.A01 = enumC28011By;
            c26140CTq.A03 = parcelableSecondaryData;
            c26140CTq.A00 = memberActionsState;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C26715CiO c26715CiO = (C26715CiO) C1Y5.A00(C18M.A00(374), strA00, new Object[]{context, c26140CTq, migColorScheme, c41681s6, ebn, user, c0x0, lifecycleOwner, interfaceC875145m, fbUserSession});
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (z2) {
                InterfaceC36327HOc interfaceC36327HOc = c26715CiO.A00;
                C25374Bva c25374Bva = null;
                if (!interfaceC36327HOc.AfF().isEmpty()) {
                    String strBjo = interfaceC36327HOc.Bjo();
                    if (strBjo == null) {
                        strBjo = c41681s6.A0P(2132020891);
                    }
                    C24011BXk c24011BXkA05 = C25374Bva.A05(c41681s6);
                    C25374Bva c25374Bva2 = c24011BXkA05.A01;
                    c25374Bva2.A01 = strBjo;
                    BitSet bitSet = c24011BXkA05.A02;
                    bitSet.set(1);
                    c25374Bva2.A00 = migColorScheme;
                    bitSet.set(0);
                    AbstractC88894Cm.A05(bitSet, c24011BXkA05.A03, 2);
                    c24011BXkA05.A0D();
                    c25374Bva = c24011BXkA05.A01;
                }
                c26uA01.A2P(c25374Bva);
            }
            Iterator it2 = c26715CiO.A00.AfF().iterator();
            while (it2.hasNext()) {
                c26uA01.A2P((C1GB) it2.next());
            }
        } else {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A0K();
            AbstractC22353AkE.A1G(c26uA012, migColorScheme);
            AbstractC22355AkG.A1C(c26uA012, c26uA01, ECJ.A0R(fbUserSession, c41681s6, migColorScheme));
        }
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32098Eyw();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        MemberActionsState memberActionsState;
        C32098Eyw c32098Eyw = (C32098Eyw) abstractC64162vT;
        C26113CSh c26113CSh = null;
        FbUserSession fbUserSession = this.A03;
        User user = this.A09;
        ThreadSummary threadSummary = this.A06;
        EnumC28011By enumC28011By = this.A05;
        ParcelableSecondaryData parcelableSecondaryData = this.A0B;
        Bundle bundle = this.A00;
        Object objA05 = AbstractC272018e.A05(67946);
        C2MG c2mgA02 = (threadSummary == null || AbstractC33245FmL.A00(threadSummary.A0i)) ? C2MG.A04 : ((C113355Tl) C273418w.A0D(((Fh9) C28231Dh.A01(c41681s6.A0C, 100125)).A01)).A02(threadSummary, C18N.A0a(user.A17));
        if (enumC28011By != null && (enumC28011By == EnumC28011By.A0E || enumC28011By == EnumC28011By.A0F)) {
            if (bundle == null || (memberActionsState = (MemberActionsState) bundle.getParcelable(AbstractC22351AkC.A00(598))) == null) {
                c26113CSh = new C26113CSh();
                c26113CSh.A00 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass001.A09().post(new RunnableC28904Dif(bundle, fbUserSession, c41681s6, enumC28011By, threadSummary, user, parcelableSecondaryData));
            } else {
                c26113CSh = new C26113CSh();
                c26113CSh.A00 = 1;
                c26113CSh.A01 = memberActionsState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        c32098Eyw.A01 = c2mgA02;
        if (c26113CSh != null) {
            c32098Eyw.A02 = c26113CSh;
        }
        if (objA05 != null) {
            c32098Eyw.A00 = (C134916Un) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A04, this.A07, this.A0B, this.A03, this.A05, this.A01, Boolean.valueOf(this.A0C), this.A02, this.A00, this.A0A, this.A06, this.A09};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
