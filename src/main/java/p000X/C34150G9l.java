package p000X;

import android.R;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* renamed from: X.G9l */
/* loaded from: classes7.dex */
public final class C34150G9l {
    public final /* synthetic */ GTD A00;
    public final /* synthetic */ User A01;

    public C34150G9l(GTD gtd, User user) {
        this.A00 = gtd;
        this.A01 = user;
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x03f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(boolean z) {
        String str;
        int i;
        Object[] objArr;
        String string;
        int i2;
        Object[] objArr2;
        String strA0t;
        HT1 ht1;
        int i3;
        Object[] objArr3;
        GTD gtd;
        BlockUserPersistingState blockUserPersistingState;
        User userA00;
        GTD gtd2 = this.A00;
        long jGenerateNewFlowId = AbstractC93744aC.A0O(gtd2.A0L).generateNewFlowId(57147396);
        C18O.A1I(AbstractC93744aC.A0O(gtd2.A0L), "block_presenter", jGenerateNewFlowId, false);
        AbstractC93744aC.A0O(gtd2.A0L).flowAnnotate(jGenerateNewFlowId, "isBlock", z);
        User user = this.A01;
        boolean zA0D = user.A0D();
        AbstractC93744aC.A0O(gtd2.A0L).flowAnnotate(jGenerateNewFlowId, "isRetry", false);
        if (GTD.A0E(gtd2)) {
            C27760D2v c27760D2v = (C27760D2v) C273418w.A0D(gtd2.A06);
            FbUserSession fbUserSession = gtd2.A02;
            C27760D2v.A00(c27760D2v, "block_on_messenger_tapped", z ? "block" : "unblock");
            if (!AbstractC93754aD.A1Y(gtd2.A0G)) {
                boolean z2 = user.A05;
                if (z && (blockUserPersistingState = gtd2.A0N) != null && blockUserPersistingState.A01 != null && blockUserPersistingState.A00() != FNA.A0C) {
                    ThreadKey threadKeyA00 = GTD.A00(gtd2);
                    if (threadKeyA00 != null && ThreadKey.A0q(threadKeyA00) && (userA00 = ((C48332Ba) C273418w.A0D(gtd2.A0K)).A00(AbstractC93744aC.A0P(threadKeyA00.A02))) != null && !userA00.A0D() && userA00.A0F()) {
                        C273418w.A0G(gtd2.A09);
                    }
                    BlockUserPersistingState blockUserPersistingState2 = gtd2.A0N;
                    if (blockUserPersistingState2 != null) {
                        ThreadSummary threadSummary = blockUserPersistingState2.A01;
                        if (threadSummary != null && threadSummary.A08 != 0) {
                            C273418w.A0G(gtd2.A09);
                            if (C18N.A1X(C1CO.A0B(gtd2.A02, 0), 36314992164807997L) && !z2) {
                                BlockUserFragment blockUserFragmentA02 = GTD.A02(gtd2);
                                BlockUserPersistingState blockUserPersistingState3 = gtd2.A0N;
                                if (blockUserPersistingState3 != null) {
                                    String str2 = blockUserPersistingState3.A07;
                                    C24750yX.A0C(str2);
                                    GTP gtp = new GTP(blockUserFragmentA02, jGenerateNewFlowId, 2);
                                    GTP gtp2 = new GTP(blockUserFragmentA02, jGenerateNewFlowId, 1);
                                    GQZ gqz = blockUserFragmentA02.A03;
                                    if (gqz == null) {
                                        str = "blockDialogManager";
                                        C24750yX.A0O(str);
                                    } else {
                                        Context contextRequireContext = blockUserFragmentA02.requireContext();
                                        C273418w.A0G(gqz.A01);
                                        MigColorScheme migColorScheme = gqz.A04;
                                        C24750yX.A0I(contextRequireContext, migColorScheme);
                                        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                                        c23061AwO.A0P(AbstractC93744aC.A0l((HT1) C273418w.A0D(gqz.A03), str2, 2132019271));
                                        c23061AwO.A0J(AbstractC93744aC.A0l((HT1) C273418w.A0D(gqz.A03), str2, 2132019228));
                                        c23061AwO.A0K(true);
                                        c23061AwO.A0C(gtp, 2132019269);
                                        c23061AwO.A0B(gtp2, 2132019268);
                                        c23061AwO.A0D(null, R.string.cancel);
                                        gqz.A00 = c23061AwO.A03();
                                        C34447GSv c34447GSv = (C34447GSv) gtd2.A0Q.getValue();
                                        if (z) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O("state");
                } else if (zA0D) {
                    BlockUserFragment blockUserFragmentA022 = GTD.A02(gtd2);
                    BlockUserPersistingState blockUserPersistingState4 = gtd2.A0N;
                    if (blockUserPersistingState4 != null) {
                        String str3 = blockUserPersistingState4.A07;
                        C24750yX.A0C(str3);
                        BlockUserPersistingState blockUserPersistingState5 = gtd2.A0N;
                        if (blockUserPersistingState5 != null) {
                            String str4 = blockUserPersistingState5.A06;
                            C24750yX.A0C(str4);
                            boolean zA0K = C273418w.A0K(gtd2.A0C);
                            C273418w c273418wA00 = C273518x.A00(100600);
                            GTV gtv = new GTV(c273418wA00, blockUserFragmentA022, jGenerateNewFlowId, z);
                            GTY gty = new GTY(2, jGenerateNewFlowId, blockUserFragmentA022, c273418wA00);
                            str = "fbUserSession";
                            GQZ gqz2 = blockUserFragmentA022.A03;
                            if (z) {
                                if (gqz2 != null) {
                                    if (blockUserFragmentA022.A00 != null) {
                                        gqz2.A03(blockUserFragmentA022.requireContext(), gtv, gty, str3, str4, zA0D, zA0K);
                                        C34447GSv c34447GSv2 = (C34447GSv) gtd2.A0Q.getValue();
                                        if (z) {
                                            ThreadKey threadKeyA002 = GTD.A00(gtd2);
                                            BlockUserPersistingState blockUserPersistingState6 = gtd2.A0N;
                                            if (blockUserPersistingState6 != null) {
                                                String str5 = blockUserPersistingState6.A04.f3830id;
                                                C24750yX.A0C(str5);
                                                BlockUserPersistingState blockUserPersistingState7 = gtd2.A0N;
                                                if (blockUserPersistingState7 != null) {
                                                    FNA fnaA00 = blockUserPersistingState7.A00();
                                                    C24750yX.A0C(fnaA00);
                                                    EnumC32520FNw enumC32520FNw = gtd2.A01;
                                                    if (enumC32520FNw != null) {
                                                        BlockUserPersistingState blockUserPersistingState8 = gtd2.A0N;
                                                        if (blockUserPersistingState8 != null) {
                                                            c34447GSv2.A0B(enumC32520FNw, threadKeyA002, fnaA00, blockUserPersistingState8.A01(), GTD.A05(gtd2), str5);
                                                        }
                                                    }
                                                    C24750yX.A0O("sourceType");
                                                }
                                            }
                                            C24750yX.A0O("state");
                                        } else {
                                            ThreadKey threadKeyA003 = GTD.A00(gtd2);
                                            BlockUserPersistingState blockUserPersistingState9 = gtd2.A0N;
                                            if (blockUserPersistingState9 != null) {
                                                String str6 = blockUserPersistingState9.A04.f3830id;
                                                C24750yX.A0C(str6);
                                                BlockUserPersistingState blockUserPersistingState10 = gtd2.A0N;
                                                if (blockUserPersistingState10 != null) {
                                                    FNA fnaA002 = blockUserPersistingState10.A00();
                                                    C24750yX.A0C(fnaA002);
                                                    EnumC32520FNw enumC32520FNw2 = gtd2.A01;
                                                    if (enumC32520FNw2 != null) {
                                                        BlockUserPersistingState blockUserPersistingState11 = gtd2.A0N;
                                                        if (blockUserPersistingState11 != null) {
                                                            EnumC32502FMu enumC32502FMuA01 = blockUserPersistingState11.A01();
                                                            Long lA05 = GTD.A05(gtd2);
                                                            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv2.A01), C18M.A00(1719)), 112);
                                                            if (C0JZ.A00(c56332fOA0I)) {
                                                                ECI.A1F(c56332fOA0I, fnaA002);
                                                                C34447GSv.A05(c56332fOA0I, threadKeyA003, c34447GSv2, enumC32502FMuA01, str6);
                                                                ECJ.A0w(c56332fOA0I, enumC32520FNw2, AbstractC93754aD.A0A(AbstractC18180ln.A0g(C34447GSv.A04(threadKeyA003, lA05))));
                                                            }
                                                        }
                                                    }
                                                    C24750yX.A0O("sourceType");
                                                }
                                            }
                                            C24750yX.A0O("state");
                                        }
                                    }
                                    C24750yX.A0O(str);
                                }
                                C24750yX.A0O("blockDialogManager");
                            } else {
                                if (gqz2 != null) {
                                    if (blockUserFragmentA022.A00 != null) {
                                        Context contextRequireContext2 = blockUserFragmentA022.requireContext();
                                        if (zA0D) {
                                            string = null;
                                        } else {
                                            HT1 ht12 = (HT1) C273418w.A0D(gqz2.A03);
                                            if (zA0K) {
                                                i = 2132030055;
                                                objArr = new Object[]{str4};
                                            } else {
                                                i = 2132034803;
                                                objArr = new Object[]{str3};
                                            }
                                            string = ht12.getString(i, objArr);
                                        }
                                        HT1 ht13 = (HT1) C273418w.A0D(gqz2.A03);
                                        if (zA0D) {
                                            i2 = 2132030053;
                                        } else {
                                            i2 = 2132034802;
                                            if (zA0K) {
                                                i2 = 2132030054;
                                                objArr2 = new Object[]{str4};
                                            }
                                            GQZ.A01(contextRequireContext2, gtv, gty, gqz2, string, ECF.A1E(ht13, objArr2, i2));
                                            C34447GSv c34447GSv22 = (C34447GSv) gtd2.A0Q.getValue();
                                            if (z) {
                                            }
                                        }
                                        objArr2 = new Object[]{str3};
                                        GQZ.A01(contextRequireContext2, gtv, gty, gqz2, string, ECF.A1E(ht13, objArr2, i2));
                                        C34447GSv c34447GSv222 = (C34447GSv) gtd2.A0Q.getValue();
                                        if (z) {
                                        }
                                    }
                                    C24750yX.A0O(str);
                                }
                                C24750yX.A0O("blockDialogManager");
                            }
                        } else {
                            C24750yX.A0O("state");
                        }
                    }
                } else {
                    if (!z2) {
                        C273418w.A0G(gtd2.A0B);
                        if (C182508iO.A00(fbUserSession)) {
                        }
                    }
                    BlockUserFragment blockUserFragmentA023 = GTD.A02(gtd2);
                    GTX gtx = new GTX(blockUserFragmentA023, 3, jGenerateNewFlowId, z);
                    GTX gtx2 = new GTX(blockUserFragmentA023, 2, jGenerateNewFlowId, z);
                    String str7 = "fbUserSession";
                    if (z) {
                        C32914Feh c32914Feh = (C32914Feh) AbstractC165617oR.A0l(blockUserFragmentA023, 100200);
                        Context contextRequireContext3 = blockUserFragmentA023.requireContext();
                        MigColorScheme migColorScheme2 = blockUserFragmentA023.A0B;
                        if (migColorScheme2 == null) {
                            str7 = "colorScheme";
                        } else {
                            if (!c32914Feh.A00(contextRequireContext3, blockUserFragmentA023.A04, blockUserFragmentA023.A07, migColorScheme2, AbstractC22358AkJ.A0y(user), ECF.A1H(user))) {
                                GQZ gqz3 = blockUserFragmentA023.A03;
                                if (gqz3 != null) {
                                    if (blockUserFragmentA023.A00 != null) {
                                        gqz3.A02(blockUserFragmentA023.requireContext(), gtx, gtx2, user);
                                        gtd = blockUserFragmentA023.A0A;
                                        if (gtd != null) {
                                            str7 = "blockUserPresenter";
                                        } else {
                                            C27760D2v.A00((C27760D2v) C273418w.A0D(gtd.A06), "block_on_messenger_confirmation_shown", z ? "block" : "unblock");
                                        }
                                    }
                                }
                                C24750yX.A0O("blockDialogManager");
                            }
                            C34447GSv c34447GSv2222 = (C34447GSv) gtd2.A0Q.getValue();
                            if (z) {
                            }
                        }
                        C24750yX.A0O(str7);
                    } else {
                        GQZ gqz4 = blockUserFragmentA023.A03;
                        if (gqz4 != null) {
                            if (blockUserFragmentA023.A00 != null) {
                                Context contextRequireContext4 = blockUserFragmentA023.requireContext();
                                boolean z3 = true;
                                if (!AbstractC93754aD.A1Y(gqz4.A02) && !user.A05) {
                                    z3 = false;
                                }
                                HT1 ht14 = (HT1) C273418w.A0D(gqz4.A03);
                                String strA0l = z3 ? AbstractC93744aC.A0l(ht14, user.A0a.A02(), 2132034786) : ht14.getString(2132034785);
                                C24750yX.A0F(strA0l);
                                if (user.A0C()) {
                                    String str8 = user.A1S;
                                    String str9 = user.A0a.displayName;
                                    if (str9 == null || str9.length() == 0 || str9.equals(str8)) {
                                        ht1 = (HT1) C273418w.A0D(gqz4.A03);
                                        i3 = 2132034784;
                                        objArr3 = new Object[]{gqz4.A05, str8};
                                    } else {
                                        ht1 = (HT1) C273418w.A0D(gqz4.A03);
                                        i3 = 2132034783;
                                        objArr3 = new Object[]{gqz4.A05, str9, str8};
                                    }
                                    strA0t = ECF.A1E(ht1, objArr3, i3);
                                } else {
                                    if (z3) {
                                        strA0t = ((HT1) C273418w.A0D(gqz4.A03)).getString(2132034782);
                                    } else {
                                        strA0t = AbstractC165617oR.A0t((HT1) C273418w.A0D(gqz4.A03), gqz4.A05, user.A0a.A03(), user.A2E ? 2132034781 : 2132034780);
                                    }
                                    C24750yX.A0F(strA0t);
                                }
                                GQZ.A01(contextRequireContext4, gtx, gtx2, gqz4, strA0l, strA0t);
                                gtd = blockUserFragmentA023.A0A;
                                if (gtd != null) {
                                }
                            }
                            C24750yX.A0O(str7);
                        }
                        C24750yX.A0O("blockDialogManager");
                    }
                }
                throw C0RU.createAndThrow();
            }
        } else {
            AbstractC93744aC.A0O(gtd2.A0L).flowEndFail(jGenerateNewFlowId, "no_view", null);
        }
        GTD.A09(gtd2, C0RG.A0N);
    }
}
