package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.blocking.params.BlockUnblockParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.BlockUserBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.data.BlockBottomSheetFragmentParams;
import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.view.EducationalBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.GQq */
/* loaded from: classes7.dex */
public final class C34424GQq {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, FNA fna, EnumC32502FMu enumC32502FMu, C34424GQq c34424GQq, InterfaceC36385HQk interfaceC36385HQk, User user) throws NumberFormatException {
        Long lA01;
        C32914Feh c32914Feh = (C32914Feh) AbstractC93744aC.A0f(c34424GQq.A01, 100200);
        Context context = c34424GQq.A00;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c34424GQq.A04);
        String strA0y = AbstractC22358AkJ.A0y(user);
        String strA1H = ECF.A1H(user);
        if (c32914Feh.A00(context, threadSummary, fna, migColorSchemeA0o, strA0y, strA1H)) {
            return;
        }
        if (user.A02() != C2MA.NOT_BLOCKED || AbstractC34394GLv.A01(user) || AbstractC34394GLv.A00(user) || !((C34137G8o) AbstractC93744aC.A0f(c34424GQq.A01, 99152)).A00(user)) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            if (C0A8.A01(c0x0)) {
                BlockBottomSheetFragmentParams blockBottomSheetFragmentParams = new BlockBottomSheetFragmentParams();
                blockBottomSheetFragmentParams.A04 = user;
                blockBottomSheetFragmentParams.A02 = fna;
                blockBottomSheetFragmentParams.A01 = threadSummary;
                blockBottomSheetFragmentParams.A03 = enumC32502FMu;
                blockBottomSheetFragmentParams.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                BlockUserBottomSheetFragment blockUserBottomSheetFragment = new BlockUserBottomSheetFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("BLOCK_USER_PARAMS", blockBottomSheetFragmentParams);
                blockUserBottomSheetFragment.setArguments(bundleA0G);
                blockUserBottomSheetFragment.A00 = interfaceC36385HQk;
                blockUserBottomSheetFragment.A0x(c0x0, "BlockUserFragment");
                return;
            }
            return;
        }
        InterfaceC76673fl interfaceC76673fl = c34424GQq.A01.A00.A00;
        GSU gsu = (GSU) AbstractC272018e.A09(interfaceC76673fl, 100606);
        ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
        long j = Long.parseLong(strA1H);
        FOX foxA01 = fna.A01();
        FOI foiA00 = enumC32502FMu != null ? enumC32502FMu.A00() : null;
        EnumC681438q enumC681438qA01 = C2TH.A01(threadSummary);
        C18O.A1P(foxA01, 4, enumC681438qA01);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "529121621636450");
        long j2 = foxA01.mValue;
        if (foiA00 == null || (lA01 = Long.valueOf(foiA00.mValue)) == null) {
            lA01 = GSU.A01(fbUserSession, threadKey, gsu);
        }
        C24750yX.A0F(lA01);
        long jLongValue = lA01.longValue();
        Long lA02 = GR6.A02(threadKey, gsu);
        String strA03 = GSU.A03(threadKey);
        Long lValueOf = Long.valueOf(enumC681438qA01.value);
        Object[] objArr = new Object[32];
        Long lValueOf2 = Long.valueOf(j2);
        Integer numA11 = AbstractC165607oQ.A11();
        Long lValueOf3 = Long.valueOf(j);
        Long lValueOf4 = Long.valueOf(jLongValue);
        Integer numA0m = ECG.A0m();
        System.arraycopy(new Object[]{0, 0L, (byte) 1, lValueOf2, 0, 0L, (byte) 1, lValueOf3, numA11, 0L, (byte) 0, "", 0, 0L, (byte) 1, lValueOf4, 0, 0L, (byte) 1, 0L, numA0m, 0L, (byte) 0, lA02, numA11, 0L, (byte) 1}, 0, objArr, 0, 27);
        ECH.A1X(new Object[]{strA03, numA0m, 0L, (byte) 0, lValueOf}, 0, objArr);
        TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextNative, 0, false, 8, objArr, AbstractC33550FrU.A00);
        C273318u.A06(interfaceC76673fl, 68401);
        Context context2 = c34424GQq.A00;
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context2, c34424GQq.A04);
        AbstractC22354AkF.A12(context2, c23061AwOA0U, 2132034814);
        AbstractC22354AkF.A11(context2, c23061AwOA0U, 2132034813);
        c23061AwOA0U.A0G(GUJ.A00, context2.getString(2132029486));
        c23061AwOA0U.A03();
    }

    private final void A01(FbUserSession fbUserSession, C0X0 c0x0) {
        C273418w.A0G(this.A03);
        C271818c c271818cA0F = AbstractC93744aC.A0F();
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c271818cA0F.get();
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        C28061Ce c28061CeA06 = c28061Ce.A06("block_educational_bottom_sheet").A06("educational_bottom_sheet_shown");
        C28081Cg c28081Cg = C28061Ce.A01;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        if (fbSharedPreferences.Ac7(c28081Cg.A03(c28061CeA06, str), false) || !C1CL.A02(fbUserSession).mIsPageContext) {
            return;
        }
        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36325209891952837L)) {
            new EducationalBottomSheetFragment().A0x(c0x0, "BlockUserFragment");
            C18N.A1I(((FbSharedPreferences) c271818cA0F.get()).edit(), AbstractC93744aC.A0N(c28081Cg, c28061Ce.A06("block_educational_bottom_sheet"), "educational_bottom_sheet_shown", str), true);
        }
    }

    public static final boolean A02(ThreadSummary threadSummary, C34424GQq c34424GQq, User user) {
        return ((C34151G9m) C273418w.A0D(c34424GQq.A02)).A00(ECI.A0O(threadSummary), user);
    }

    public final void A03(C0X0 c0x0, EnumC32520FNw enumC32520FNw, FbUserSession fbUserSession, ThreadSummary threadSummary, FNA fna, C4H4 c4h4, User user) throws NumberFormatException {
        C18O.A1M(user, 0, fbUserSession);
        if (c0x0.A0a("BlockUserFragment") == null) {
            if (A02(threadSummary, this, user)) {
                A00(c0x0, fbUserSession, threadSummary, fna, null, this, null, user);
                return;
            }
            Bundle bundleA0G = C18N.A0G();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            UserKey userKey = user.A0n;
            C2N6.A07(userKey, "userKey");
            Name name = user.A0a;
            String strA03 = name.A03();
            C2N6.A07(strA03, "userName");
            String strA00 = name.A00();
            C2N6.A07(strA00, "userDisplayOrFullName");
            bundleA0G.putParcelable("saved_presenter_state", new BlockUserPersistingState(enumC32520FNw, threadSummary, fna, null, userKey, null, strA00, strA03, AbstractC93764aE.A0e("entryPoint", hashSetA0x, hashSetA0x), true, false, false));
            bundleA0G.putParcelable("color_scheme", null);
            BlockUserFragment blockUserFragment = new BlockUserFragment();
            blockUserFragment.setArguments(bundleA0G);
            blockUserFragment.A1K(c4h4);
            blockUserFragment.A0x(c0x0, "BlockUserFragment");
        }
    }

    @NeverInline
    public final void A04(C0X0 c0x0, FbUserSession fbUserSession, BlockUnblockParams blockUnblockParams, ThreadSummary threadSummary, FNA fna) {
        C24750yX.A0G(fbUserSession, 0);
        C30299EHe c30299EHe = (C30299EHe) AbstractC93744aC.A0f(this.A01, 66697);
        UserKey userKey = blockUnblockParams.A00;
        C24750yX.A0C(userKey);
        c30299EHe.A03(new C35068Gjz(c0x0, fbUserSession, blockUnblockParams, threadSummary, fna, this), userKey);
    }

    public final void A05(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, FNA fna, EnumC32502FMu enumC32502FMu, HO9 ho9, InterfaceC36385HQk interfaceC36385HQk, MigColorScheme migColorScheme, C4H4 c4h4, User user, boolean z) throws NumberFormatException {
        C24750yX.A0I(fbUserSession, user);
        C24750yX.A0G(c0x0, 3);
        if (c0x0.A0a("BlockUserFragment") == null) {
            if (A02(threadSummary, this, user)) {
                A00(c0x0, fbUserSession, threadSummary, fna, enumC32502FMu, this, new C35602Gvd(ho9, interfaceC36385HQk, 3), user);
                return;
            }
            BlockUserFragment blockUserFragmentA00 = GGH.A00(threadSummary, fna, migColorScheme, user);
            blockUserFragmentA00.A09 = ho9;
            blockUserFragmentA00.A1K(c4h4);
            if (z) {
                blockUserFragmentA00.A0x(c0x0, "BlockUserFragment");
            } else {
                blockUserFragmentA00.A0x(c0x0, "BlockUserFragment");
                A01(fbUserSession, c0x0);
            }
        }
    }

    public final void A06(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, FNA fna, MigColorScheme migColorScheme, User user, boolean z) throws NumberFormatException {
        A05(c0x0, fbUserSession, threadSummary, fna, null, null, null, migColorScheme, null, user, z);
    }

    public final void A07(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, FNA fna, User user) throws NumberFormatException {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, user, fna, c0x0);
        if (A02(threadSummary, this, user)) {
            A00(c0x0, fbUserSession, threadSummary, fna, null, this, null, user);
        } else {
            GGH.A00(threadSummary, fna, null, user).A0x(c0x0, "BlockUserFragment");
            A01(fbUserSession, c0x0);
        }
    }

    public final void A08(C0X0 c0x0, FbUserSession fbUserSession, FNA fna, EnumC32502FMu enumC32502FMu, InterfaceC36351HPc interfaceC36351HPc, HO9 ho9, InterfaceC36385HQk interfaceC36385HQk, User user) throws NumberFormatException {
        AbstractC93764aE.A0j(0, fbUserSession, fna, enumC32502FMu);
        if (c0x0.A0a("BlockUserFragment") == null) {
            if (((C34151G9m) C273418w.A0D(this.A02)).A00(null, user)) {
                A00(c0x0, fbUserSession, null, fna, enumC32502FMu, this, interfaceC36385HQk, user);
                return;
            }
            BlockUserFragment blockUserFragmentA01 = GGH.A01(fna, enumC32502FMu, user);
            blockUserFragmentA01.A09 = ho9;
            blockUserFragmentA01.A08 = interfaceC36351HPc;
            blockUserFragmentA01.A0x(c0x0, "BlockUserFragment");
        }
    }

    public final void A09(C0X0 c0x0, FbUserSession fbUserSession, FNA fna, EnumC32502FMu enumC32502FMu, User user) throws NumberFormatException {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22363AkO.A1U(user, fna, enumC32502FMu, c0x0);
        if (((C34151G9m) C273418w.A0D(this.A02)).A00(null, user)) {
            A00(c0x0, fbUserSession, null, fna, enumC32502FMu, this, null, user);
        } else {
            GGH.A01(fna, enumC32502FMu, user).A0x(c0x0, "BlockUserFragment");
        }
    }
}
