package p000X;

import android.content.Context;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.platformmetadata.types.marketplace.MarketplaceTabPlatformMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5wq */
/* loaded from: classes4.dex */
public final class C126255wq {
    public static final ImmutableMap A0A;
    public final C1Ae A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C100704n9 A03;
    public final C51S A04;
    public final C47P A05;
    public final C126275ws A06;
    public final C126285wt A07;
    public final C126295wu A08;
    public final C126265wr A09;

    static {
        ImmutableMap immutableMapM427of = ImmutableMap.m427of((Object) "log:thread-name", (Object) C2A9.A0R, (Object) "log:thread-image", (Object) C2A9.A0Q, (Object) "log:unsubscribe", (Object) C2A9.A0P, (Object) "log:subscribe", (Object) C2A9.A03);
        C24750yX.A0C(immutableMapM427of);
        A0A = immutableMapM427of;
    }

    public C126255wq(C1Ae c1Ae) {
        this.A00 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 147865);
        this.A02 = C273318u.A03(interfaceC76673fl, 82985);
        C126265wr c126265wr = (C126265wr) AbstractC272018e.A09(interfaceC76673fl, 49314);
        C126275ws c126275ws = (C126275ws) AbstractC272018e.A09(interfaceC76673fl, 49315);
        C47P c47p = (C47P) C272118f.A01(98421);
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        C24750yX.A0G(context, 1);
        C51S c51s = (C51S) C28231Dh.A01(context, 65901);
        C126285wt c126285wt = (C126285wt) AbstractC272018e.A09(interfaceC76673fl, 49316);
        C126295wu c126295wu = (C126295wu) AbstractC272018e.A09(interfaceC76673fl, 49317);
        C100704n9 c100704n9 = (C100704n9) AbstractC272018e.A09(interfaceC76673fl, 115128);
        this.A09 = c126265wr;
        this.A06 = c126275ws;
        this.A05 = c47p;
        this.A04 = c51s;
        this.A07 = c126285wt;
        this.A08 = c126295wu;
        this.A03 = c100704n9;
    }

    public static final C5Yc A00(AbstractC38141kx abstractC38141kx) {
        C5Yc c5Yc = C5Yc.NONE;
        if (abstractC38141kx.A0d("j")) {
            switch (AbstractC93754aD.A02(abstractC38141kx, "j")) {
                case 1:
                    return C5Yc.PHOTO;
                case 2:
                    return C5Yc.VIDEO;
                case 3:
                    return C5Yc.VOICE;
                case 4:
                    return C5Yc.STICKER;
                case 5:
                    return C5Yc.OTHER;
                case 6:
                    return C5Yc.P2P_PAYMENT;
                case 7:
                    return C5Yc.ANIMATED_IMAGE;
                case 8:
                    return C5Yc.AUDIO;
                case 9:
                    return C5Yc.LOCATION;
                case 10:
                    return C5Yc.LINK;
            }
        }
        return c5Yc;
    }

    public static final C5QF A01(AbstractC38141kx abstractC38141kx) {
        String strA03 = A03(C0FA.A0J(abstractC38141kx.A0G("author"), null));
        if (strA03 == null) {
            return null;
        }
        UserKey userKeyA0a = C18N.A0a(strA03);
        C79113lz c79113lz = new C79113lz();
        c79113lz.A0A = userKeyA0a;
        c79113lz.A0E = null;
        ParticipantInfo participantInfoA00 = c79113lz.A00();
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "log_message_body", null);
        long jA08 = AbstractC93754aD.A08(abstractC38141kx, "timestamp");
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "message_id", null);
        if (strA0q2 != null && C24750yX.A0W("m_", 1, strA0q2)) {
            strA0q2 = AbstractC93734aB.A18(strA0q2, 2);
        }
        C5QF c5qf = new C5QF();
        c5qf.A0L = participantInfoA00;
        C5QF.A00(c5qf, strA0q);
        c5qf.A05 = jA08;
        c5qf.A0D(strA0q2);
        return c5qf;
    }

    public static final ServerMessageAlertFlags A02(AbstractC38141kx abstractC38141kx) {
        return new ServerMessageAlertFlags(AbstractC93744aC.A1T(abstractC38141kx, "disable_sound", false), AbstractC93744aC.A1T(abstractC38141kx, "disable_vibrate", false), AbstractC93744aC.A1T(abstractC38141kx, "disable_light", false), false);
    }

    public static final String A03(String str) {
        List listA0t;
        if (str == null || !C24750yX.A0W("fbid:", 1, str)) {
            return null;
        }
        List listA0x = AbstractC93744aC.A0x(str, ":", 0);
        if (listA0x.isEmpty()) {
            listA0t = C17700kr.A00;
        } else {
            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
            while (listIteratorA0z.hasPrevious()) {
                if (C18P.A09(listIteratorA0z) != 0) {
                    listA0t = C18P.A0t(listA0x, listIteratorA0z);
                    break;
                }
            }
            listA0t = C17700kr.A00;
        }
        String[] strArrA1b = C18N.A1b(listA0t, 0);
        if (strArrA1b.length == 2) {
            return strArrA1b[1];
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:296:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x051e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Message A04(FbUserSession fbUserSession, C5QH c5qh, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, boolean z, boolean z2) {
        ThreadKey threadKeyA02;
        String strA0q;
        String str4;
        C2A9 c2a9;
        String str5;
        C5Yc c5YcA00;
        C5QF c5qf;
        String strA0q2;
        AbstractC38141kx abstractC38141kxA0F;
        String strAVe;
        String strA00;
        String strA0q3;
        String strA0q4;
        String strA0o = str;
        String strA0o2 = str2;
        C18O.A1P(c5qh, 4, fbUserSession);
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("uid"), null);
        if (C24750yX.areEqual(strA0J, ConstantsKt.CAMERA_ID_FRONT) || strA0J == null) {
            return null;
        }
        ViewerContext viewerContextB4H = ((AnonymousClass497) C272118f.A01(65648)).B4H();
        int iA02 = C0FA.A02(abstractC38141kx.A0G("g"), 0);
        int iA022 = AbstractC93744aC.A02(abstractC38141kx, "tt", 0);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx, "t_k", null);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (iA02 == 1) {
            if (abstractC38141kx.A0d("f")) {
                AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("f");
                if (iA022 == 5) {
                    threadKeyA02 = ThreadKey.A0D(C0FA.A03(abstractC38141kxA0G, 0L));
                } else if (iA022 == 18) {
                    threadKeyA02 = ThreadKey.A05(C0FA.A03(abstractC38141kxA0G, 0L));
                } else if (iA022 == 152) {
                    threadKeyA02 = ThreadKey.A07(C0FA.A03(abstractC38141kxA0G, 0L));
                } else if (iA022 != 154) {
                    long jA03 = C0FA.A03(abstractC38141kxA0G, 0L);
                    if (iA022 != 202) {
                        threadKeyA02 = ThreadKey.A0A(jA03);
                    } else {
                        threadKeyA02 = ThreadKey.A03(jA03);
                    }
                } else {
                    threadKeyA02 = ThreadKey.A08(C0FA.A03(abstractC38141kxA0G, 0L));
                }
                if (abstractC38141kx.A0d(OG9.__redex_internal_original_name)) {
                    int iA023 = AbstractC93744aC.A02(abstractC38141kx, OG9.__redex_internal_original_name, 0);
                    if (iA023 == 0) {
                        c2a9 = C2A9.A04;
                    } else if (iA023 == 1) {
                        c2a9 = C2A9.A03;
                    } else if (iA023 == 2) {
                        c2a9 = C2A9.A0P;
                    } else if (iA023 == 3) {
                        c2a9 = C2A9.A0R;
                    } else if (iA023 == 4) {
                        c2a9 = C2A9.A0Q;
                    } else if (iA023 == 5) {
                        c2a9 = C2A9.A07;
                    }
                } else {
                    c2a9 = C2A9.A0N;
                }
                int i = 0;
                boolean zA1N = AnonymousClass001.A1N(AbstractC93744aC.A02(abstractC38141kx, "l_m", 0));
                if (str == null) {
                    strA0o2 = "";
                    strA0o = strA0o2;
                } else if (c2a9 == C2A9.A04 || zA1N) {
                    strA0o2 = "";
                } else if (str2 == null) {
                    String[] strArrA1b = C18N.A1b(AbstractC93744aC.A0x(strA0o, ":", 2), 0);
                    if (strArrA1b.length == 2) {
                        String str6 = strArrA1b[0];
                        int length = str6.length() - 1;
                        boolean z3 = false;
                        while (i <= length) {
                            int i2 = length;
                            if (!z3) {
                                i2 = i;
                            }
                            boolean zA1J = AbstractC93764aE.A1J(str6, i2);
                            if (z3) {
                                if (!zA1J) {
                                    break;
                                }
                                length--;
                            } else if (zA1J) {
                                i++;
                            } else {
                                z3 = true;
                            }
                        }
                        strA0o2 = AbstractC93754aD.A0o(length, i, str6);
                        String str7 = strArrA1b[1];
                        int length2 = str7.length() - 1;
                        int i3 = 0;
                        boolean z4 = false;
                        while (i3 <= length2) {
                            int i4 = length2;
                            if (!z4) {
                                i4 = i3;
                            }
                            boolean zA1J2 = AbstractC93764aE.A1J(str7, i4);
                            if (z4) {
                                if (!zA1J2) {
                                    break;
                                }
                                length2--;
                            } else if (zA1J2) {
                                i3++;
                            } else {
                                z4 = true;
                            }
                        }
                        strA0o = AbstractC93754aD.A0o(length2, i3, str7);
                    }
                }
                String strA0q6 = AbstractC93744aC.A0q(abstractC38141kx, "n", null);
                String strA0q7 = AbstractC93744aC.A0q(abstractC38141kx, "oti", null);
                C79113lz c79113lz = new C79113lz();
                EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
                c79113lz.A0A = new UserKey(enumC27841Bf, strA0J);
                c79113lz.A0E = strA0o2;
                c79113lz.A0D = AbstractC10760Rg.A0Z(strA0J, "@facebook.com");
                ParticipantInfo participantInfoA00 = c79113lz.A00();
                if (abstractC38141kx.A0d(MDq.__redex_internal_original_name)) {
                    int iA024 = AbstractC93744aC.A02(abstractC38141kx, MDq.__redex_internal_original_name, 0);
                    if (iA024 == 1) {
                        str5 = "web";
                    } else if (iA024 == 2) {
                        str5 = "mobile";
                    } else if (iA024 == 3) {
                        str5 = "messenger";
                    }
                } else {
                    str5 = null;
                }
                long jA032 = C0FA.A03(abstractC38141kx.A0G(MDp.__redex_internal_original_name), 0L);
                String strA0q8 = abstractC38141kx.A0d("s_i") ? AbstractC93744aC.A0q(abstractC38141kx, "s_i", null) : null;
                Long lValueOf = abstractC38141kx.A0d("ttl") ? Long.valueOf(C0FA.A03(abstractC38141kx.A0G("ttl"), 0L)) : null;
                boolean zA1T = abstractC38141kx.A0d("m_n") ? AbstractC93744aC.A1T(abstractC38141kx, "m_n", false) : false;
                c5YcA00 = A00(abstractC38141kx);
                String str8 = ((FbUserSessionImpl) fbUserSession).A00;
                c5qf = new C5QF();
                c5qf.A0D(strA0q6);
                c5qf.A0V = threadKeyA02;
                c5qf.A1q = strA0q7;
                C5QF.A00(c5qf, strA0o);
                c5qf.A05 = jA032;
                c5qf.A1w = strA0q8;
                c5qf.A0L = participantInfoA00;
                c5qf.A2C = true;
                c5qf.A03(c5qh);
                c5qf.A1v = str5;
                c5qf.A05(c2a9);
                c5qf.A06(Publicity.A01);
                c5qf.A1V = lValueOf;
                c5qf.A2A = zA1N;
                c5qf.A16 = zA1T ? ImmutableList.m411of((Object) new ProfileRange(C0RG.A01, str8, 0, 0)) : null;
                c5qf.A0C = c5YcA00;
                c5qf.A1E = Boolean.valueOf(z2);
                if (AbstractC93744aC.A02(abstractC38141kx, "m_f", 0) == 1) {
                    MarketplaceTabPlatformMetadata marketplaceTabPlatformMetadata = new MarketplaceTabPlatformMetadata();
                    marketplaceTabPlatformMetadata.A00 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c5qf.A0L(AbstractC126755xw.A03(marketplaceTabPlatformMetadata));
                }
                if (iA022 == 5 && abstractC38141kx.A0d("mp_s_id") && (strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "mp_s_id", null)) != null) {
                    c5qf.A0K(C5YT.A00(new Map.Entry[]{new AbstractMap.SimpleEntry("for_sale_item_id", strA0q4)}));
                }
                if (c5YcA00 == C5Yc.PHOTO) {
                    c5qf.A1o = AbstractC93744aC.A0q(abstractC38141kx, "j_u", null);
                    c5qf.A1K = abstractC38141kx.A0d("a_c") ? Integer.valueOf(AbstractC93744aC.A02(abstractC38141kx, "a_c", 0)) : null;
                }
                if (c2a9 == C2A9.A07) {
                    C24750yX.A0G(strA0o, 1);
                    AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("c_s");
                    long jA0A = abstractC38141kxA0G2 != null ? abstractC38141kxA0G2.A0A() : jA032;
                    AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G("c_d");
                    long jA0A2 = abstractC38141kxA0G3 != null ? abstractC38141kxA0G3.A0A() : 0L;
                    AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kx.A0G("c_t");
                    if (abstractC38141kxA0G4 != null) {
                        int iA09 = abstractC38141kxA0G4.A09(3);
                        boolean z5 = Integer.valueOf(iA09) == null || !(iA09 == 3 || iA09 == 4);
                        c5qf.A02(A5J.A01(null, null, null, Boolean.valueOf(z5), false, Long.valueOf(jA0A2), Long.valueOf(jA0A), strA0o, strA0J, strA0J, null));
                    }
                }
                if (abstractC38141kx.A0d("ga_t") && abstractC38141kx.A0d("ga_p")) {
                    strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "ga_t", null);
                    try {
                        abstractC38141kxA0F = this.A05.A0F(AbstractC93744aC.A0q(abstractC38141kx, "ga_p", null));
                        if (strA0q2 == null) {
                            strAVe = GraphQLStringDefUtil.A00().AVe("GraphQLExtensibleMessageAdminTextType", strA0q2);
                            C24750yX.A0C(strAVe);
                        } else {
                            strAVe = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                        }
                        if ((ECE.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS).equals(strAVe) || ECE.A00(123).equals(strAVe)) && abstractC38141kxA0F != null) {
                            strA00 = C18M.A00(55);
                            if (abstractC38141kxA0F.A0d(strA00)) {
                                String strA0q9 = AbstractC93744aC.A0q(abstractC38141kxA0F, strA00, null);
                                boolean z6 = !abstractC38141kxA0F.A0d("group_call_type") || (strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0F, "group_call_type", null)) == null || strA0q3.equalsIgnoreCase(ConstantsKt.CAMERA_ID_BACK);
                                ImmutableBiMap immutableBiMap = GenericAdminMessageInfo.A0P;
                                GenericAdminMessageInfo genericAdminMessageInfoA00 = AbstractC33152Fkp.A00(null, null, null, null, null, null, strAVe, null, null, null, null, null, null, strA0q9, null, null, null, 0, 0, 0, false, false, z6, false, true);
                                c5qf.A05(C2A9.A04);
                                c5qf.A0D = genericAdminMessageInfoA00;
                            }
                        }
                    } catch (IOException e) {
                        AbstractC19000nL.A01(C126255wq.class, "Failed to parse generic admin message data JSON", e);
                    }
                }
                if (abstractC38141kx.A0d("lti")) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("should_land_in_thread_list", ConstantsKt.CAMERA_ID_BACK);
                    c5qf.A0J(mapA0w);
                }
                if (abstractC38141kx.A0d("nt")) {
                    String strA0q10 = AbstractC93744aC.A0q(abstractC38141kx, "nt", null);
                    if (strA0q10 != null && strA0q10.equalsIgnoreCase(EnumC83273tb.A2t.toString())) {
                        HashMultimap hashMultimap = new HashMultimap();
                        Integer num = C0RG.A00;
                        Long lValueOf2 = Long.valueOf(jA032);
                        if (lValueOf2 == null) {
                            C2N6.A07(lValueOf2, "reactionTimestamp");
                            throw C0RU.createAndThrow();
                        }
                        hashMultimap.Cjv("reaction", new ReactionMetaData(new UserKey(enumC27841Bf, strA0J), num, lValueOf2, ""));
                        c5qf.A0C(hashMultimap);
                    }
                    if ((strA0q10 != null && strA0q10.equals("msg_video_share")) || (strA0q10 != null && strA0q10.equals("msg_reels_share"))) {
                        c5qf.A1h = strA0q10;
                        c5qf.A1o = AbstractC93744aC.A0q(abstractC38141kx, "j_u", null);
                    }
                }
                Message messageA0g = AbstractC93734aB.A0g(c5qf);
                ((C182348i4) AbstractC93754aD.A0m(this.A00, fbUserSession, 65537)).A01(messageA0g, EnumC182358i5.PUSH_C2DM_DELIVERY);
                return messageA0g;
            }
            C18960nH.A02(C126255wq.class, "Received C2DM push for group without threadFbId.");
            threadKeyA02 = null;
        } else if (viewerContextB4H != null && (str4 = viewerContextB4H.mUserId) != null) {
            threadKeyA02 = AbstractC76803hP.A0A(strA0J, str4);
        } else {
            if (iA022 != ThreadKey.A00(C2M9.A03)) {
                if (strA0q5 == null) {
                    if (!z || str3 == null || str3.length() == 0) {
                        C1CL.A02(fbUserSession);
                        threadKeyA02 = this.A04.A02(Long.parseLong(strA0J));
                    } else {
                        threadKeyA02 = AbstractC76803hP.A0A(strA0J, str3);
                    }
                } else if (iA022 != ThreadKey.A00(C2M9.A0M) || strA0q5.equals(strA0J) || (strA0q = AbstractC93744aC.A0q(abstractC38141kx, "messaging_source_tag", null)) == null || !AbstractC18130li.A0V(strA0q, "ai_bot", false)) {
                    String strA0q11 = AbstractC93744aC.A0q(abstractC38141kx, "messaging_source_tag", null);
                    if (iA022 == ThreadKey.A00(C2M9.A0H) && strA0q11 != null && AbstractC18130li.A0V(strA0q11, "source:messenger:commerce", false) && C18N.A1X(interfaceC90164IoA08, 36311105222609670L)) {
                        threadKeyA02 = ThreadKey.A0D(Long.parseLong(strA0q5));
                    }
                } else {
                    threadKeyA02 = this.A04.A02(Long.parseLong(strA0q5));
                }
                if (abstractC38141kx.A0d(OG9.__redex_internal_original_name)) {
                }
                int i5 = 0;
                boolean zA1N2 = AnonymousClass001.A1N(AbstractC93744aC.A02(abstractC38141kx, "l_m", 0));
                if (str == null) {
                }
                String strA0q62 = AbstractC93744aC.A0q(abstractC38141kx, "n", null);
                String strA0q72 = AbstractC93744aC.A0q(abstractC38141kx, "oti", null);
                C79113lz c79113lz2 = new C79113lz();
                EnumC27841Bf enumC27841Bf2 = EnumC27841Bf.FACEBOOK;
                c79113lz2.A0A = new UserKey(enumC27841Bf2, strA0J);
                c79113lz2.A0E = strA0o2;
                c79113lz2.A0D = AbstractC10760Rg.A0Z(strA0J, "@facebook.com");
                ParticipantInfo participantInfoA002 = c79113lz2.A00();
                if (abstractC38141kx.A0d(MDq.__redex_internal_original_name)) {
                }
                long jA0322 = C0FA.A03(abstractC38141kx.A0G(MDp.__redex_internal_original_name), 0L);
                if (abstractC38141kx.A0d("s_i")) {
                }
                if (abstractC38141kx.A0d("ttl")) {
                }
                if (abstractC38141kx.A0d("m_n")) {
                }
                c5YcA00 = A00(abstractC38141kx);
                String str82 = ((FbUserSessionImpl) fbUserSession).A00;
                c5qf = new C5QF();
                c5qf.A0D(strA0q62);
                c5qf.A0V = threadKeyA02;
                c5qf.A1q = strA0q72;
                C5QF.A00(c5qf, strA0o);
                c5qf.A05 = jA0322;
                c5qf.A1w = strA0q8;
                c5qf.A0L = participantInfoA002;
                c5qf.A2C = true;
                c5qf.A03(c5qh);
                c5qf.A1v = str5;
                c5qf.A05(c2a9);
                c5qf.A06(Publicity.A01);
                c5qf.A1V = lValueOf;
                c5qf.A2A = zA1N2;
                c5qf.A16 = zA1T ? ImmutableList.m411of((Object) new ProfileRange(C0RG.A01, str82, 0, 0)) : null;
                c5qf.A0C = c5YcA00;
                c5qf.A1E = Boolean.valueOf(z2);
                if (AbstractC93744aC.A02(abstractC38141kx, "m_f", 0) == 1) {
                }
                if (iA022 == 5) {
                    c5qf.A0K(C5YT.A00(new Map.Entry[]{new AbstractMap.SimpleEntry("for_sale_item_id", strA0q4)}));
                }
                if (c5YcA00 == C5Yc.PHOTO) {
                }
                if (c2a9 == C2A9.A07) {
                }
                if (abstractC38141kx.A0d("ga_t")) {
                    strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "ga_t", null);
                    abstractC38141kxA0F = this.A05.A0F(AbstractC93744aC.A0q(abstractC38141kx, "ga_p", null));
                    if (strA0q2 == null) {
                    }
                    if (ECE.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS).equals(strAVe)) {
                        strA00 = C18M.A00(55);
                        if (abstractC38141kxA0F.A0d(strA00)) {
                        }
                    } else {
                        strA00 = C18M.A00(55);
                        if (abstractC38141kxA0F.A0d(strA00)) {
                        }
                    }
                }
                if (abstractC38141kx.A0d("lti")) {
                }
                if (abstractC38141kx.A0d("nt")) {
                }
                Message messageA0g2 = AbstractC93734aB.A0g(c5qf);
                ((C182348i4) AbstractC93754aD.A0m(this.A00, fbUserSession, 65537)).A01(messageA0g2, EnumC182358i5.PUSH_C2DM_DELIVERY);
                return messageA0g2;
            }
            threadKeyA02 = this.A04.A01(Long.parseLong(strA0J));
        }
        if (iA022 == 15 || iA022 == 16) {
            long jA08 = AbstractC93754aD.A08(abstractC38141kx, "t_k");
            C273418w.A0G(this.A01);
            SettableFuture settableFutureA0f = C18N.A0f();
            MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession, 66406);
            ED3 ed3 = new ED3(settableFutureA0f, 6);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, ed3);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new EGZ(0, jA08, mailboxFutureImplA06, mailboxFeature), false);
            try {
                Number number = (Number) settableFutureA0f.get();
                if (number != null) {
                    long jLongValue = number.longValue();
                    threadKeyA02 = iA022 == 15 ? ThreadKey.A02(jLongValue) : ThreadKey.A01(jLongValue);
                }
            } catch (InterruptedException | ExecutionException e2) {
                C18960nH.A05(C53104Q1z.class, "Failure on call fetchClientThreadPk", e2);
            }
            ((C94424bR) C273418w.A0D(this.A02)).A03(C0RG.A00, "secure_message", "notif_suppressed", null, null, "unable to find matching client thread key");
            return null;
        }
        if (abstractC38141kx.A0d(OG9.__redex_internal_original_name)) {
        }
        int i52 = 0;
        boolean zA1N22 = AnonymousClass001.A1N(AbstractC93744aC.A02(abstractC38141kx, "l_m", 0));
        if (str == null) {
        }
        String strA0q622 = AbstractC93744aC.A0q(abstractC38141kx, "n", null);
        String strA0q722 = AbstractC93744aC.A0q(abstractC38141kx, "oti", null);
        C79113lz c79113lz22 = new C79113lz();
        EnumC27841Bf enumC27841Bf22 = EnumC27841Bf.FACEBOOK;
        c79113lz22.A0A = new UserKey(enumC27841Bf22, strA0J);
        c79113lz22.A0E = strA0o2;
        c79113lz22.A0D = AbstractC10760Rg.A0Z(strA0J, "@facebook.com");
        ParticipantInfo participantInfoA0022 = c79113lz22.A00();
        if (abstractC38141kx.A0d(MDq.__redex_internal_original_name)) {
        }
        long jA03222 = C0FA.A03(abstractC38141kx.A0G(MDp.__redex_internal_original_name), 0L);
        if (abstractC38141kx.A0d("s_i")) {
        }
        if (abstractC38141kx.A0d("ttl")) {
        }
        if (abstractC38141kx.A0d("m_n")) {
        }
        c5YcA00 = A00(abstractC38141kx);
        String str822 = ((FbUserSessionImpl) fbUserSession).A00;
        c5qf = new C5QF();
        c5qf.A0D(strA0q622);
        c5qf.A0V = threadKeyA02;
        c5qf.A1q = strA0q722;
        C5QF.A00(c5qf, strA0o);
        c5qf.A05 = jA03222;
        c5qf.A1w = strA0q8;
        c5qf.A0L = participantInfoA0022;
        c5qf.A2C = true;
        c5qf.A03(c5qh);
        c5qf.A1v = str5;
        c5qf.A05(c2a9);
        c5qf.A06(Publicity.A01);
        c5qf.A1V = lValueOf;
        c5qf.A2A = zA1N22;
        c5qf.A16 = zA1T ? ImmutableList.m411of((Object) new ProfileRange(C0RG.A01, str822, 0, 0)) : null;
        c5qf.A0C = c5YcA00;
        c5qf.A1E = Boolean.valueOf(z2);
        if (AbstractC93744aC.A02(abstractC38141kx, "m_f", 0) == 1) {
        }
        if (iA022 == 5) {
        }
        if (c5YcA00 == C5Yc.PHOTO) {
        }
        if (c2a9 == C2A9.A07) {
        }
        if (abstractC38141kx.A0d("ga_t")) {
        }
        if (abstractC38141kx.A0d("lti")) {
        }
        if (abstractC38141kx.A0d("nt")) {
        }
        Message messageA0g22 = AbstractC93734aB.A0g(c5qf);
        ((C182348i4) AbstractC93754aD.A0m(this.A00, fbUserSession, 65537)).A01(messageA0g22, EnumC182358i5.PUSH_C2DM_DELIVERY);
        return messageA0g22;
    }
}
