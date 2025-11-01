package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import java.util.List;

/* renamed from: X.CzJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27648CzJ {
    public final /* synthetic */ ImmersiveProfileBottomSheetFragment A00;
    public final /* synthetic */ C34678GdW A01;
    public final /* synthetic */ ThreadKey A02;

    public C27648CzJ(ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment, C34678GdW c34678GdW, ThreadKey threadKey) {
        this.A00 = immersiveProfileBottomSheetFragment;
        this.A02 = threadKey;
        this.A01 = c34678GdW;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        boolean z;
        String str;
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C22583Ao2 c22583Ao2 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment.A05);
        EnumC131656Hr enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
        if (enumC131656Hr != null) {
            C2KO c2ko = C2KO.A0K;
            EnumC81693qi enumC81693qi = EnumC81693qi.A0H;
            User user = immersiveProfileBottomSheetFragment.A03;
            if (user != null) {
                long jA0B = AbstractC22358AkJ.A0B(user);
                ThreadKey threadKey = immersiveProfileBottomSheetFragment.A01;
                if (threadKey == null) {
                    str = "threadKey";
                } else {
                    c22583Ao2.A02(enumC81693qi, enumC131656Hr, c2ko, threadKey.A0z(), jA0B);
                    User user2 = immersiveProfileBottomSheetFragment.A03;
                    if (user2 != null) {
                        ThreadKey threadKeyA0N = ThreadKey.A0N(AbstractC22358AkJ.A0B(user2), AbstractC76803hP.A01(immersiveProfileBottomSheetFragment.fbUserSession));
                        long j = threadKeyA0N.A02;
                        if (j > 0) {
                            A20 a20 = (A20) AbstractC272018e.A05(100203);
                            if (!AbstractC31971Xk.A00(immersiveProfileBottomSheetFragment.requireContext())) {
                                z = AbstractC40721qH.A00(immersiveProfileBottomSheetFragment.requireContext());
                            }
                            String strA01 = a20.A01(immersiveProfileBottomSheetFragment.fbUserSession, threadKeyA0N, z, false);
                            ((AnonymousClass463) AbstractC22353AkE.A0r(immersiveProfileBottomSheetFragment, 66124)).A0F(immersiveProfileBottomSheetFragment.requireContext(), immersiveProfileBottomSheetFragment.fbUserSession, new C9UY(threadKeyA0N, null, C18O.A0e(), strA01, null, "profile_in_messenger", null, j, false, true, false, false));
                            return;
                        }
                        return;
                    }
                }
            }
            C24750yX.A0O("user");
            throw C0RU.createAndThrow();
        }
        str = "entryPoint";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A01() {
        String str;
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C22583Ao2 c22583Ao2 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment.A05);
        EnumC131656Hr enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
        if (enumC131656Hr != null) {
            C2KO c2ko = C2KO.A0H;
            EnumC81693qi enumC81693qi = EnumC81693qi.A1Q;
            User user = immersiveProfileBottomSheetFragment.A03;
            if (user != null) {
                long jA0B = AbstractC22358AkJ.A0B(user);
                ThreadKey threadKey = immersiveProfileBottomSheetFragment.A01;
                if (threadKey == null) {
                    str = "threadKey";
                } else {
                    c22583Ao2.A02(enumC81693qi, enumC131656Hr, c2ko, threadKey.A0z(), jA0B);
                    C8VI c8vi = (C8VI) AbstractC165617oR.A0l(immersiveProfileBottomSheetFragment, 65790);
                    FbUserSession fbUserSession = immersiveProfileBottomSheetFragment.fbUserSession;
                    Context context = immersiveProfileBottomSheetFragment.getContext();
                    User user2 = immersiveProfileBottomSheetFragment.A03;
                    if (user2 != null) {
                        c8vi.A03(context, immersiveProfileBottomSheetFragment.getParentFragmentManager(), fbUserSession, this.A02, user2, new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "", "button", true));
                        return;
                    }
                }
            }
            C24750yX.A0O("user");
            throw C0RU.createAndThrow();
        }
        str = "entryPoint";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A02() {
        String str;
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C22583Ao2 c22583Ao2 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment.A05);
        EnumC131656Hr enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
        if (enumC131656Hr != null) {
            C2KO c2ko = C2KO.A0K;
            EnumC81693qi enumC81693qi = EnumC81693qi.A1D;
            User user = immersiveProfileBottomSheetFragment.A03;
            if (user != null) {
                long jA0B = AbstractC22358AkJ.A0B(user);
                ThreadKey threadKey = immersiveProfileBottomSheetFragment.A01;
                if (threadKey == null) {
                    str = "threadKey";
                } else {
                    c22583Ao2.A02(enumC81693qi, enumC131656Hr, c2ko, threadKey.A0z(), jA0B);
                    User user2 = immersiveProfileBottomSheetFragment.A03;
                    if (user2 != null) {
                        if (!user2.A08() && !user2.A09()) {
                            ((C1289265n) AbstractC22356AkH.A0l(immersiveProfileBottomSheetFragment, 68269)).A06(this.A02, "immersive profile");
                            return;
                        }
                        C27809D5j c27809D5jA00 = D0X.A00(AbstractC22354AkF.A02(immersiveProfileBottomSheetFragment, 82508), immersiveProfileBottomSheetFragment.getParentFragmentManager(), (C21D) AbstractC22353AkE.A0r(immersiveProfileBottomSheetFragment, 82500));
                        User user3 = immersiveProfileBottomSheetFragment.A03;
                        if (user3 != null) {
                            String str2 = user3.A17;
                            C24750yX.A0C(str2);
                            c27809D5jA00.A05(immersiveProfileBottomSheetFragment.fbUserSession, str2);
                            return;
                        }
                    }
                }
            }
            C24750yX.A0O("user");
            throw C0RU.createAndThrow();
        }
        str = "entryPoint";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03() {
        boolean z;
        String str;
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C22583Ao2 c22583Ao2 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment.A05);
        EnumC131656Hr enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
        if (enumC131656Hr != null) {
            C2KO c2ko = C2KO.A0K;
            EnumC81693qi enumC81693qi = EnumC81693qi.A20;
            User user = immersiveProfileBottomSheetFragment.A03;
            if (user != null) {
                long jA0B = AbstractC22358AkJ.A0B(user);
                ThreadKey threadKey = immersiveProfileBottomSheetFragment.A01;
                if (threadKey == null) {
                    str = "threadKey";
                } else {
                    c22583Ao2.A02(enumC81693qi, enumC131656Hr, c2ko, threadKey.A0z(), jA0B);
                    User user2 = immersiveProfileBottomSheetFragment.A03;
                    if (user2 != null) {
                        ThreadKey threadKeyA0N = ThreadKey.A0N(AbstractC22358AkJ.A0B(user2), AbstractC76803hP.A01(immersiveProfileBottomSheetFragment.fbUserSession));
                        long j = threadKeyA0N.A02;
                        if (j > 0) {
                            A20 a20 = (A20) AbstractC272018e.A05(100203);
                            if (!AbstractC31971Xk.A00(immersiveProfileBottomSheetFragment.requireContext())) {
                                z = AbstractC40721qH.A00(immersiveProfileBottomSheetFragment.requireContext());
                            }
                            String strA01 = a20.A01(immersiveProfileBottomSheetFragment.fbUserSession, threadKeyA0N, z, false);
                            ((AnonymousClass463) AbstractC22353AkE.A0r(immersiveProfileBottomSheetFragment, 66124)).A0F(immersiveProfileBottomSheetFragment.requireContext(), immersiveProfileBottomSheetFragment.fbUserSession, new C9UY(threadKeyA0N, null, C18O.A0e(), strA01, null, "profile_in_messenger", null, j, true, true, false, false));
                            return;
                        }
                        return;
                    }
                }
            }
            C24750yX.A0O("user");
            throw C0RU.createAndThrow();
        }
        str = "entryPoint";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(C2JG c2jg, C2JG c2jg2) {
        int i;
        DAU dau = (DAU) AbstractC272018e.A05(82533);
        C28178DPc c28178DPc = new C28178DPc(c2jg, c2jg2);
        int iOrdinal = ((C1CQ) c2jg.A00()).ordinal();
        if (iOrdinal == 5) {
            ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
            CHG chg = MigBottomSheetDialogFragment.A00;
            C22583Ao2 c22583Ao2 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment.A05);
            EnumC131656Hr enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
            if (enumC131656Hr != null) {
                C2KO c2ko = C2KO.A0K;
                EnumC81693qi enumC81693qi = EnumC81693qi.A05;
                User user = immersiveProfileBottomSheetFragment.A03;
                if (user != null) {
                    long jA0B = AbstractC22358AkJ.A0B(user);
                    ThreadKey threadKey = immersiveProfileBottomSheetFragment.A01;
                    if (threadKey != null) {
                        c22583Ao2.A02(enumC81693qi, enumC131656Hr, c2ko, threadKey.A0z(), jA0B);
                        FbUserSession fbUserSession = immersiveProfileBottomSheetFragment.fbUserSession;
                        Context contextRequireContext = immersiveProfileBottomSheetFragment.requireContext();
                        User user2 = immersiveProfileBottomSheetFragment.A03;
                        if (user2 != null) {
                            C35253Gom c35253Gom = new C35253Gom(immersiveProfileBottomSheetFragment, 0);
                            i = 58;
                            dau.A05(contextRequireContext, C2KN.A0B, C2KO.A0i, fbUserSession, null, c28178DPc, c35253Gom, user2, "MESSENGER_IMMERSIVE_PROFILE", false);
                            if (AbstractC165627oS.A1Y(c2jg2)) {
                            }
                        }
                    }
                    C24750yX.A0O("threadKey");
                }
                C24750yX.A0O("user");
            }
            C24750yX.A0O("entryPoint");
        } else if (iOrdinal == 3) {
            ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment2 = this.A00;
            CHG chg2 = MigBottomSheetDialogFragment.A00;
            C22583Ao2 c22583Ao22 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment2.A05);
            EnumC131656Hr enumC131656Hr2 = immersiveProfileBottomSheetFragment2.A00;
            if (enumC131656Hr2 != null) {
                C2KO c2ko2 = C2KO.A0K;
                EnumC81693qi enumC81693qi2 = EnumC81693qi.A0V;
                User user3 = immersiveProfileBottomSheetFragment2.A03;
                if (user3 != null) {
                    long jA0B2 = AbstractC22358AkJ.A0B(user3);
                    ThreadKey threadKey2 = immersiveProfileBottomSheetFragment2.A01;
                    if (threadKey2 != null) {
                        c22583Ao22.A02(enumC81693qi2, enumC131656Hr2, c2ko2, threadKey2.A0z(), jA0B2);
                        C35253Gom c35253Gom2 = new C35253Gom(immersiveProfileBottomSheetFragment2, 2);
                        C273418w.A0G(immersiveProfileBottomSheetFragment2.A04);
                        if (C27746D2h.A00(immersiveProfileBottomSheetFragment2.fbUserSession)) {
                            FbUserSession fbUserSession2 = immersiveProfileBottomSheetFragment2.fbUserSession;
                            C0X0 parentFragmentManager = immersiveProfileBottomSheetFragment2.getParentFragmentManager();
                            User user4 = immersiveProfileBottomSheetFragment2.A03;
                            if (user4 != null) {
                                i = 58;
                                dau.A08(parentFragmentManager, Pj5.A01, C2KN.A0B, C2KO.A0i, fbUserSession2, c28178DPc, c35253Gom2, user4, null, false);
                                if (AbstractC165627oS.A1Y(c2jg2)) {
                                }
                            }
                        } else {
                            FbUserSession fbUserSession3 = immersiveProfileBottomSheetFragment2.fbUserSession;
                            Context contextRequireContext2 = immersiveProfileBottomSheetFragment2.requireContext();
                            User user5 = immersiveProfileBottomSheetFragment2.A03;
                            if (user5 != null) {
                                Pj5 pj5 = Pj5.A01;
                                C2KN c2kn = C2KN.A0B;
                                C2KO c2ko3 = C2KO.A0i;
                                i = 58;
                                C24750yX.A0G(fbUserSession3, 0);
                                C477828k c477828k = (C477828k) C1C7.A02(null, fbUserSession3, 82499);
                                String str = user5.A17;
                                DAU.A03(enumC81693qi2, c2kn, c2ko3, dau, AbstractC93734aB.A09(str), false);
                                C22583Ao2 c22583Ao23 = dau.A01;
                                long j = Long.parseLong(str);
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c22583Ao23.A00), "friend_request_respond_click");
                                if (c62112rgA0A.isSampled()) {
                                    AbstractC22363AkO.A16(pj5, c62112rgA0A, j);
                                }
                                c28178DPc.CcV(true);
                                C22368AkU c22368AkU = new C22368AkU(47, contextRequireContext2, c28178DPc, user5, fbUserSession3);
                                EZI ezi = new EZI(19);
                                ezi.A0A("friend_requester_id", str);
                                ezi.A0A("friending_channel", "MESSENGER_IMMERSIVE_PROFILE");
                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U.A01(ezi, "input");
                                C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0U, new C84803wu(BCE.class, "MSGRFriendsRequestAcceptQuery", null, "input", "fbandroid", 132411272, 384, 1033624592L, 1033624592L, false, true));
                                QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
                                int iA03 = AbstractC08010Dg.A01.A03();
                                quickPerformanceLoggerA0m.markerStart(89336187, iA03, "surface", "MESSENGER_IMMERSIVE_PROFILE");
                                C1E6.A0E(new C28519Dc9(quickPerformanceLoggerA0m, "MESSENGER_IMMERSIVE_PROFILE", c22368AkU, iA03), AbstractC93744aC.A0T(c477828k.A05, c99824lLA00), c477828k.A0A);
                                if (AbstractC165627oS.A1Y(c2jg2)) {
                                }
                            }
                        }
                    }
                    C24750yX.A0O("threadKey");
                }
                C24750yX.A0O("user");
            }
            C24750yX.A0O("entryPoint");
        } else if (iOrdinal != 4) {
            if (iOrdinal != 2) {
                i = 58;
            } else {
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment3 = this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C22583Ao2 c22583Ao24 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment3.A05);
                EnumC131656Hr enumC131656Hr3 = immersiveProfileBottomSheetFragment3.A00;
                if (enumC131656Hr3 != null) {
                    C2KO c2ko4 = C2KO.A0K;
                    EnumC81693qi enumC81693qi3 = EnumC81693qi.A1w;
                    User user6 = immersiveProfileBottomSheetFragment3.A03;
                    if (user6 != null) {
                        long jA0B3 = AbstractC22358AkJ.A0B(user6);
                        ThreadKey threadKey3 = immersiveProfileBottomSheetFragment3.A01;
                        if (threadKey3 != null) {
                            c22583Ao24.A02(enumC81693qi3, enumC131656Hr3, c2ko4, threadKey3.A0z(), jA0B3);
                            FbUserSession fbUserSession4 = immersiveProfileBottomSheetFragment3.fbUserSession;
                            C0X0 parentFragmentManager2 = immersiveProfileBottomSheetFragment3.getParentFragmentManager();
                            User user7 = immersiveProfileBottomSheetFragment3.A03;
                            if (user7 != null) {
                                i = 58;
                                dau.A09(parentFragmentManager2, C2KN.A0B, C2KO.A0i, fbUserSession4, c28178DPc, AbstractC22358AkJ.A0B(user7), false);
                            }
                        }
                        C24750yX.A0O("threadKey");
                    }
                    C24750yX.A0O("user");
                }
                C24750yX.A0O("entryPoint");
            }
            if (AbstractC165627oS.A1Y(c2jg2)) {
                return;
            }
            ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment4 = this.A00;
            CHG chg4 = MigBottomSheetDialogFragment.A00;
            EnumC131656Hr enumC131656Hr4 = immersiveProfileBottomSheetFragment4.A00;
            if (enumC131656Hr4 != null) {
                int iOrdinal2 = enumC131656Hr4.ordinal();
                if (iOrdinal2 == 62 || iOrdinal2 == i || iOrdinal2 == 61 || iOrdinal2 == 57) {
                    C1CQ c1cq = (C1CQ) c2jg.A00();
                    C21D c21d = (C21D) AbstractC22353AkE.A0r(immersiveProfileBottomSheetFragment4, 82500);
                    User user8 = immersiveProfileBottomSheetFragment4.A03;
                    if (user8 != null) {
                        String str2 = user8.A17;
                        C24750yX.A0C(str2);
                        C22614AoY c22614AoYA00 = c21d.A00(str2);
                        if (c22614AoYA00 != null) {
                            int iOrdinal3 = c1cq.ordinal();
                            if (iOrdinal3 == 5) {
                                c1cq = C1CQ.OUTGOING_REQUEST;
                            } else if (iOrdinal3 == 3) {
                                c1cq = C1CQ.ARE_FRIENDS;
                            } else if (iOrdinal3 == 4 || iOrdinal3 == 2) {
                                c1cq = C1CQ.CAN_REQUEST;
                            }
                            c21d.A06(c22614AoYA00, C22614AoY.A00(c22614AoYA00, c1cq, null, 959));
                            return;
                        }
                        return;
                    }
                } else {
                    if (iOrdinal2 != 11) {
                        return;
                    }
                    C477828k c477828k2 = (C477828k) AbstractC22353AkE.A0r(immersiveProfileBottomSheetFragment4, 82499);
                    User user9 = immersiveProfileBottomSheetFragment4.A03;
                    if (user9 != null) {
                        C122265pH c122265pH = (C122265pH) AbstractC12100Xa.A0a(c477828k2.A03(user9.A17), 0);
                        if (c122265pH != null) {
                            Integer num = C0RG.A01;
                            String str3 = c122265pH.A06;
                            String str4 = c122265pH.A03;
                            String str5 = c122265pH.A04;
                            boolean z = c122265pH.A09;
                            int i2 = c122265pH.A00;
                            String str6 = c122265pH.A05;
                            List list = c122265pH.A07;
                            List list2 = c122265pH.A08;
                            long j2 = c122265pH.A01;
                            C24750yX.A0G(str3, 0);
                            C24750yX.A0G(str4, 1);
                            AbstractC22361AkM.A0z(5, num, list, list2);
                            c477828k2.A07(c122265pH, new C122265pH(num, str3, str4, str5, str6, list, list2, i2, j2, z));
                            return;
                        }
                        return;
                    }
                }
                C24750yX.A0O("user");
            }
            C24750yX.A0O("entryPoint");
        } else {
            ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment5 = this.A00;
            CHG chg5 = MigBottomSheetDialogFragment.A00;
            C22583Ao2 c22583Ao25 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment5.A05);
            EnumC131656Hr enumC131656Hr5 = immersiveProfileBottomSheetFragment5.A00;
            if (enumC131656Hr5 != null) {
                C2KO c2ko5 = C2KO.A0K;
                EnumC81693qi enumC81693qi4 = EnumC81693qi.A0O;
                User user10 = immersiveProfileBottomSheetFragment5.A03;
                if (user10 != null) {
                    long jA0B4 = AbstractC22358AkJ.A0B(user10);
                    ThreadKey threadKey4 = immersiveProfileBottomSheetFragment5.A01;
                    if (threadKey4 != null) {
                        c22583Ao25.A02(enumC81693qi4, enumC131656Hr5, c2ko5, threadKey4.A0z(), jA0B4);
                        FbUserSession fbUserSession5 = immersiveProfileBottomSheetFragment5.fbUserSession;
                        Context contextRequireContext3 = immersiveProfileBottomSheetFragment5.requireContext();
                        User user11 = immersiveProfileBottomSheetFragment5.A03;
                        if (user11 != null) {
                            C35253Gom c35253Gom3 = new C35253Gom(immersiveProfileBottomSheetFragment5, 1);
                            i = 58;
                            dau.A04(contextRequireContext3, C2KN.A0B, C2KO.A0i, fbUserSession5, null, c28178DPc, c35253Gom3, user11, "MESSENGER_IMMERSIVE_PROFILE", false);
                            if (AbstractC165627oS.A1Y(c2jg2)) {
                            }
                        }
                    }
                    C24750yX.A0O("threadKey");
                }
                C24750yX.A0O("user");
            }
            C24750yX.A0O("entryPoint");
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(String str) {
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment;
        C22583Ao2 c22583Ao2;
        EnumC131656Hr enumC131656Hr;
        C2KO c2ko;
        EnumC81693qi enumC81693qi;
        User user;
        if (str.equals("SEE_MORE_MUTUAL_FRIENDS_PAGE")) {
            immersiveProfileBottomSheetFragment = this.A00;
            CHG chg = MigBottomSheetDialogFragment.A00;
            c22583Ao2 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment.A05);
            enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
            if (enumC131656Hr != null) {
                c2ko = C2KO.A0L;
                enumC81693qi = EnumC81693qi.A1J;
                user = immersiveProfileBottomSheetFragment.A03;
                if (user != null) {
                    long jA0B = AbstractC22358AkJ.A0B(user);
                    ThreadKey threadKey = immersiveProfileBottomSheetFragment.A01;
                    if (threadKey == null) {
                        C24750yX.A0O("threadKey");
                    } else {
                        c22583Ao2.A02(enumC81693qi, enumC131656Hr, c2ko, threadKey.A0z(), jA0B);
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putString("entry_point", str);
                        User user2 = immersiveProfileBottomSheetFragment.A03;
                        if (user2 != null) {
                            bundleA0G.putString("userId", user2.A17);
                            B47 b47 = new B47();
                            b47.setArguments(bundleA0G);
                            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(immersiveProfileBottomSheetFragment);
                            View view = immersiveProfileBottomSheetFragment.mView;
                            if (view != null) {
                                c0a7A0L.A0S(b47, B47.__redex_internal_original_name, view.getId());
                                c0a7A0L.A0X(B47.__redex_internal_original_name);
                                c0a7A0L.A06();
                                return;
                            }
                            return;
                        }
                        C24750yX.A0O("user");
                    }
                } else {
                    C24750yX.A0O("user");
                }
            }
            C24750yX.A0O("entryPoint");
        } else {
            boolean zEquals = str.equals("SEE_MORE_MUTUAL_GROUP_CHATS_PAGE");
            immersiveProfileBottomSheetFragment = this.A00;
            CHG chg2 = MigBottomSheetDialogFragment.A00;
            c22583Ao2 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment.A05);
            enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
            if (zEquals) {
                if (enumC131656Hr != null) {
                    c2ko = C2KO.A0J;
                    enumC81693qi = EnumC81693qi.A0x;
                    user = immersiveProfileBottomSheetFragment.A03;
                    if (user != null) {
                    }
                }
                C24750yX.A0O("entryPoint");
            } else {
                if (enumC131656Hr != null) {
                    c2ko = C2KO.A0J;
                    enumC81693qi = EnumC81693qi.A0S;
                    user = immersiveProfileBottomSheetFragment.A03;
                    if (user != null) {
                    }
                }
                C24750yX.A0O("entryPoint");
            }
        }
        throw C0RU.createAndThrow();
    }
}
