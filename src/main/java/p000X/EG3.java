package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.montage.model.IGCrossPostEligibleContent;
import com.facebook.messaging.rtc.links.api.VideoChatLinkRingableParticipant;
import com.facebook.user.model.Name;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.model.WorkUserInfo;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.zero.common.ZeroToken;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EG3 implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f1643$t;
    public final Object A00;
    public final Object A01;

    public EG3(Object obj, Object obj2, int i) {
        this.f1643$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:268:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x02c0 A[PHI: r30
      0x02c0: PHI (r30v2 boolean) = (r30v0 boolean), (r30v3 boolean) binds: [B:344:0x02be, B:342:0x02ba] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        HT4 ht4A0I;
        HT4 ht4A0F;
        HT4 ht4A0J;
        String strA0t;
        Object objBAr;
        HT4 ht4A0J2;
        EnumC32488FMg enumC32488FMg;
        ImmutableList immutableListM410of;
        ImmutableList immutableListBuild;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        HT4 ht4A0J7;
        HT4 ht4A0J8;
        C31685Eqm c31685Eqm;
        C1CP c1cpA0g;
        WorkUserInfo workUserInfo;
        HT4 ht4A0J9;
        HT4 ht4A0I2;
        Class cls;
        int i;
        G2L g2l;
        C69753He c69753He;
        Object objBAr2;
        switch (this.f1643$t) {
            case 0:
                if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (ht4A0F = AbstractC165607oQ.A0F(ht4A0I, C104254uD.class, -314348007)) != null && (ht4A0J = C18N.A0J(ht4A0F, C104264uE.class, 156614799, 74700186)) != null && (strA0t = ht4A0J.A0t(-1844486752)) != null) {
                    C33351bn c33351bn = (C33351bn) this.A01;
                    if (((C1VZ) C273418w.A0D(c33351bn.A02)).A00().enableFetchRegionHintFromWww) {
                        C0M4 c0m4 = c33351bn.A04.A00;
                        C48c c48cA0U = C18P.A0U(c0m4);
                        c48cA0U.CkF(C33351bn.A05, strA0t);
                        c48cA0U.commit();
                        C18P.A13(c33351bn.A01.A00, C18P.A0U(c0m4), C33351bn.A06);
                        break;
                    }
                } else {
                    C18960nH.A0E(AbstractC93724aA.A00(790), "refreshRegionHint: GraphQL query in messaging-region-query.graphql returned empty");
                    break;
                }
                break;
            case 1:
                if (interfaceC50532OXf != null && (ht4A0I2 = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null) {
                    cls = C31146Eho.class;
                    i = -65013637;
                    HT4 ht4A0J10 = C18N.A0J(ht4A0I2, cls, 139401606, i);
                    IGCrossPostEligibleContent iGCrossPostEligibleContent = ht4A0J10 == null ? new IGCrossPostEligibleContent(ht4A0J10.A0t(-2015581442), ht4A0J10.A0t(820007375), ht4A0J10.A0t(1939875509), ht4A0J10.A0t(2140787348), ht4A0J10.A0t(-984983170), ht4A0J10.A0t(1825632156)) : null;
                    C34671GdP.A05 = iGCrossPostEligibleContent;
                    g2l = ((C33832FwY) this.A00).A00.A00;
                    if (g2l == null && g2l.A02.A01 != null && C34671GdP.A00()) {
                        C41681s6 c41681s6 = g2l.A01;
                        int i2 = g2l.A00 + 1;
                        if (c41681s6.A02 != null) {
                            c41681s6.A0S(AbstractC22360AkL.A0S(Integer.valueOf(i2)), C18M.A00(2203));
                            break;
                        }
                    }
                }
                C34671GdP.A05 = iGCrossPostEligibleContent;
                g2l = ((C33832FwY) this.A00).A00.A00;
                if (g2l == null) {
                }
                break;
            case 2:
                if (interfaceC50532OXf != null && (ht4A0I2 = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null) {
                    cls = C31147Ehp.class;
                    i = 1062421957;
                    HT4 ht4A0J102 = C18N.A0J(ht4A0I2, cls, 139401606, i);
                    if (ht4A0J102 == null) {
                    }
                    C34671GdP.A05 = iGCrossPostEligibleContent;
                    g2l = ((C33832FwY) this.A00).A00.A00;
                    if (g2l == null) {
                    }
                }
                C34671GdP.A05 = iGCrossPostEligibleContent;
                g2l = ((C33832FwY) this.A00).A00.A00;
                if (g2l == null) {
                }
                break;
            case 3:
                C3Bw c3Bw = (C3Bw) this.A00;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                if (interfaceC50532OXf != null && (objBAr = interfaceC50532OXf.BAr()) != null && (ht4A0J2 = C18N.A0J((HT4) objBAr, C58462jc.class, 116079, 1681541082)) != null && (enumC32488FMg = (EnumC32488FMg) ht4A0J2.A0h(EnumC32488FMg.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -366612090)) != null) {
                    EnumC94414bQ enumC94414bQApw = interfaceC50532OXf.Apw();
                    if (enumC94414bQApw == EnumC94414bQ.A06 || enumC94414bQApw == EnumC94414bQ.A05) {
                        C1q2 c1q2 = c3Bw.A04;
                        ImmutableList.m410of();
                        boolean booleanValue = ht4A0J2.getBooleanValue(-1427848611);
                        boolean booleanValue2 = ht4A0J2.getBooleanValue(2082110527);
                        boolean booleanValue3 = ht4A0J2.getBooleanValue(334125399);
                        long jA07 = ECF.A07(ht4A0J2, -282471749);
                        HT4 ht4A0J11 = C18N.A0J(ht4A0J2, C58462jc.class, -413613072, 1873768648);
                        if (ht4A0J11 == null || (ht4A0J7 = C18N.A0J(ht4A0J11, C58462jc.class, -999475142, 1016316964)) == null || (ht4A0J8 = C18N.A0J(ht4A0J7, C58462jc.class, -390647839, 1662729821)) == null) {
                            immutableListM410of = ImmutableList.m410of();
                        } else {
                            ImmutableList immutableListA0a = ht4A0J8.A0a(-1492171400, C58462jc.class);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            ImmutableList.Builder builder2 = ImmutableList.builder();
                            ImmutableList.Builder builder3 = ImmutableList.builder();
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            C4GG it = immutableListA0a.iterator();
                            while (true) {
                                boolean z = false;
                                if (it.hasNext()) {
                                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                                    C31656EqJ c31656EqJ = (C31656EqJ) ht4A0V.A0W(C31656EqJ.class, 576158275, 2645995, 1485934037);
                                    if (c31656EqJ != null) {
                                        HT4 ht4A0J12 = C18N.A0J(c31656EqJ, C31279Ejz.class, -420572559, 713863273);
                                        WorkUserForeignEntityInfo workUserForeignEntityInfoA0W = ht4A0J12 == null ? null : ECJ.A0W(ht4A0J12);
                                        String strA0m = ht4A0V.A0m();
                                        if (!AbstractC29281Ij.A0A(strA0m) && c31656EqJ.A0L(1254546617, C31278Ejy.class, 1783689793) != null) {
                                            c1cpA0g = AbstractC22352AkD.A0g();
                                            c1cpA0g.A04(strA0m);
                                            c1cpA0g.A0S = EL7.A01((HS1) AbstractC165607oQ.A0H(C18N.A0J(c31656EqJ, C31278Ejy.class, 1254546617, 1783689793), C31685Eqm.class, 862874948, -810688903));
                                            ECJ.A14(c31656EqJ, c1cpA0g);
                                            c1cpA0g.A0f = workUserForeignEntityInfoA0W;
                                            String strA0l = (c31656EqJ.A0w() == null || c31656EqJ.A0w().A0L(1621168187, C31280Ek0.class, 648327405) == null) ? null : C18N.A0J(c31656EqJ.A0w(), C31280Ek0.class, 1621168187, 648327405).A0l();
                                            if (workUserForeignEntityInfoA0W != null) {
                                                boolean z2 = true;
                                                if (workUserForeignEntityInfoA0W.A00 == EnumC28091Ch.FOREIGN) {
                                                    z2 = false;
                                                    if (workUserForeignEntityInfoA0W != null) {
                                                        if (workUserForeignEntityInfoA0W.A00 != EnumC28091Ch.LIMITED) {
                                                            z = true;
                                                        }
                                                    }
                                                    workUserInfo = new WorkUserInfo(null, strA0l, c31656EqJ.A0w() != null ? c31656EqJ.A0w().A0t(1472962390) : null, z2, z);
                                                    c1cpA0g.A0g = workUserInfo;
                                                    ECH.A1U(c1cpA0g, builder2);
                                                }
                                            }
                                        }
                                    } else {
                                        HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0V, C31277Ejx.class, 967069227, 1492338898, 102986400);
                                        if (ht4A0O != null) {
                                            String strA0m2 = ht4A0V.A0m();
                                            if (!AbstractC29281Ij.A0A(strA0m2) && ht4A0O.A0l() != null) {
                                                C1CP c1cpA0g2 = AbstractC22352AkD.A0g();
                                                c1cpA0g2.A04(strA0m2);
                                                c1cpA0g2.A0S = new Name(ht4A0O.A0l());
                                                HT4 ht4A0J13 = C18N.A0J(ht4A0O, C31276Ejw.class, -420572559, 1467552887);
                                                c1cpA0g2.A0f = ht4A0J13 == null ? null : ECJ.A0W(ht4A0J13);
                                                c1cpA0g2.A0h = ELA.A00(C18N.A0K((HT4) ((HS2) AbstractC165607oQ.A0H(ht4A0O, C31686Eqn.class, -1660211234, 1116012952)), -1058332932, 1679342960), C18N.A0K((HT4) ((HS2) AbstractC165607oQ.A0H(ht4A0O, C31686Eqn.class, -1660211234, 1116012952)), 1372341280, 1679342960), C18N.A0K((HT4) ((HS2) AbstractC165607oQ.A0H(ht4A0O, C31686Eqn.class, -1660211234, 1116012952)), -1065138896, 1679342960));
                                                ECH.A1U(c1cpA0g2, builder);
                                            }
                                            hashSetA0x.add(strA0m2);
                                        } else {
                                            HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0V, C31289Ek9.class, 1120381712, -438970306, 1082362348);
                                            if (ht4A0O2 != null && (ht4A0J9 = C18N.A0J(ht4A0O2, C31288Ek8.class, 1254546617, -488718416)) != null) {
                                                Name nameA01 = EL7.A01((HS1) AbstractC165607oQ.A0H(ht4A0J9, C31685Eqm.class, 862874948, -810688903));
                                                HT4 ht4 = (HT4) ((HS2) AbstractC165607oQ.A0H(ht4A0O2, C31686Eqn.class, -1660211234, 1116012952));
                                                PicSquare picSquareA00 = ELA.A00(C18N.A0K(ht4, -1058332932, 1679342960), C18N.A0K(ht4, 1372341280, 1679342960), C18N.A0K(ht4, -1065138896, 1679342960));
                                                if (picSquareA00 != null) {
                                                    String strA0t2 = ht4A0O2.A0t(747804969);
                                                    c1cpA0g = AbstractC22352AkD.A0g();
                                                    c1cpA0g.A04(ht4A0V.A0m());
                                                    c1cpA0g.A0S = nameA01;
                                                    c1cpA0g.A0h = picSquareA00;
                                                    c1cpA0g.A2A = ht4A0O2.getBooleanValue(-351255718);
                                                    workUserInfo = new WorkUserInfo(null, null, strA0t2, false, false);
                                                    c1cpA0g.A0g = workUserInfo;
                                                    ECH.A1U(c1cpA0g, builder2);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    ImmutableList immutableListBuild2 = builder.build();
                                    C48332Ba c48332BaA0f = ECH.A0f(anonymousClass473);
                                    c48332BaA0f.A04(immutableListBuild2, true);
                                    ImmutableList immutableListBuild3 = builder2.build();
                                    c48332BaA0f.A02(immutableListBuild3, new String[]{"name", "is_blocked_by_viewer", C18M.A00(1446), C18M.A00(2243), "work_user_info"});
                                    C4GG it2 = ht4A0J7.A0c(-544080109, C58462jc.class, -1087270749).iterator();
                                    while (it2.hasNext()) {
                                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                                        String strA0m3 = ht4A0V2.A0m();
                                        if (!AbstractC29281Ij.A0A(strA0m3) && (c31685Eqm = (C31685Eqm) ht4A0V2.A0L(1254546617, C31685Eqm.class, -810688903)) != null && !hashSetA0x.contains(strA0m3)) {
                                            C1CP c1cpA0g3 = AbstractC22352AkD.A0g();
                                            c1cpA0g3.A04(strA0m3);
                                            c1cpA0g3.A0S = EL7.A01(c31685Eqm);
                                            c1cpA0g3.A1q = true;
                                            ECH.A1U(c1cpA0g3, builder3);
                                        }
                                    }
                                    ImmutableList immutableListBuild4 = builder3.build();
                                    c48332BaA0f.A02(immutableListBuild4, new String[]{"name", "is_blocked_by_viewer"});
                                    ImmutableList.Builder builder4 = ImmutableList.builder();
                                    builder4.addAll(immutableListBuild3);
                                    builder4.addAll(immutableListBuild2);
                                    immutableListM410of = C1C4.A02(builder4, immutableListBuild4);
                                }
                            }
                        }
                        C2N6.A07(immutableListM410of, "activeCallParticipants");
                        if (ht4A0J11 == null || (ht4A0J5 = C18N.A0J(ht4A0J11, C58462jc.class, -999475142, 1016316964)) == null || (ht4A0J6 = C18N.A0J(ht4A0J5, C58462jc.class, 1500525361, -1336039604)) == null) {
                            immutableListBuild = null;
                        } else {
                            HT4 ht42 = (HT4) ht4A0J6.A0K(1359943809, C31287Ek7.class, 1365366370);
                            ImmutableList.Builder builder5 = ImmutableList.builder();
                            if (ht42 != null) {
                                C24750yX.A0C(ht42.A0b(1561893439, C31286Ek6.class));
                                C4GG it3 = AbstractC22354AkF.A0q(ht42, C31286Ek6.class, 1561893439).iterator();
                                while (it3.hasNext()) {
                                    HT4 ht4A0V3 = AbstractC93734aB.A0V(it3);
                                    C31660EqN c31660EqN = (C31660EqN) ht4A0V3.A0T(C31660EqN.class, 878866191);
                                    if (c31660EqN != null && c31660EqN.A0w() != null && c31660EqN.A0w().A0w() != null && c31660EqN.A0w().A0w().A0w() != null && c31660EqN.A0w().A0w().A0w().A0N(C31657EqK.class, 331873067) != null) {
                                        boolean booleanValue4 = (ht4A0V3.A0T(C31660EqN.class, 878866191) == null || AbstractC22353AkE.A0N(ht4A0V3, C31660EqN.class, 878866191).A0N(C31285Ek5.class, 501348771) == null) ? false : AbstractC22353AkE.A0N(ht4A0V3, C31660EqN.class, 878866191).A0N(C31285Ek5.class, 501348771).getBooleanValue(-283565444);
                                        String strA10 = ht4A0V3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerCallUserInviteType", -1503652176) == null ? "UNSET_OR_UNRECOGNIZED_ENUM_VALUE" : ECG.A10(ht4A0V3, "GraphQLMessengerCallUserInviteType", -1503652176);
                                        C2N6.A07(strA10, "inviteType");
                                        C31658EqL c31658EqLA0w = c31660EqN.A0w().A0w();
                                        String typeName = c31660EqN.getTypeName();
                                        C31284Ek4 c31284Ek4A0w = c31658EqLA0w.A0w();
                                        C06D.A02(c31284Ek4A0w);
                                        C31657EqK c31657EqK = (C31657EqK) c31284Ek4A0w.A0N(C31657EqK.class, 331873067);
                                        C06D.A02(c31657EqK);
                                        C1CP c1cpA0g4 = AbstractC22352AkD.A0g();
                                        String strA0m4 = c31284Ek4A0w.A0m();
                                        C06D.A02(strA0m4);
                                        c1cpA0g4.A04(strA0m4);
                                        c1cpA0g4.A00(AbstractC65172xI.A00(typeName));
                                        if (c31657EqK.A0w() != null) {
                                            c1cpA0g4.A0S = EL7.A01((HS1) AbstractC165607oQ.A0H(c31657EqK.A0w(), C31685Eqm.class, 862874948, -810688903));
                                            if (c31657EqK.A0w().A0L(-234190070, C31282Ek2.class, 730592613) != null) {
                                                c1cpA0g4.A0T = EL7.A01((HS1) AbstractC165607oQ.A0H(C18N.A0J(c31657EqK.A0w(), C31282Ek2.class, -234190070, 730592613), C31685Eqm.class, 862874948, -810688903));
                                            }
                                        } else if (c31284Ek4A0w.A0l() != null) {
                                            c1cpA0g4.A0v = c31284Ek4A0w.A0l();
                                        }
                                        Object obj = (HS2) AbstractC165607oQ.A0H(c31658EqLA0w.A0w(), C31686Eqn.class, -1660211234, 1116012952);
                                        if (obj != null) {
                                            HT4 ht43 = (HT4) obj;
                                            c1cpA0g4.A0h = ELA.A00(C18N.A0K(ht43, -1058332932, 1679342960), C18N.A0K(ht43, 1372341280, 1679342960), C18N.A0K(ht43, -1065138896, 1679342960));
                                        }
                                        builder5.add((Object) new VideoChatLinkRingableParticipant(ECF.A11(c1cpA0g4), ECH.A0q(ht4A0V3, 1849420911), strA10, booleanValue4));
                                    }
                                }
                            }
                            immutableListBuild = builder5.build();
                        }
                        String strA0l2 = ht4A0J2.A0l();
                        boolean booleanValue5 = ht4A0J2.getBooleanValue(1304148602);
                        boolean booleanValue6 = ht4A0J2.getBooleanValue(-425215151);
                        String strA0t3 = ht4A0J2.A0t(96632902);
                        C31275Ejv c31275Ejv = (ht4A0J11 == null || (ht4A0J3 = C18N.A0J(ht4A0J11, C58462jc.class, -999475142, 1016316964)) == null || (ht4A0J4 = C18N.A0J(ht4A0J3, C58462jc.class, -2121658875, -1241116186)) == null) ? null : (C31275Ejv) ht4A0J4.A0K(1950600620, C31275Ejv.class, -970049462);
                        C68713Cs c68713Cs = new C68713Cs();
                        c68713Cs.A00 = jA07;
                        C2N6.A07(immutableListM410of, "activeCallParticipants");
                        c68713Cs.A03 = immutableListM410of;
                        c68713Cs.A05 = strA0t3;
                        c68713Cs.A07 = booleanValue;
                        c68713Cs.A08 = booleanValue5;
                        c68713Cs.A09 = booleanValue3;
                        c68713Cs.A0A = booleanValue2;
                        c68713Cs.A0B = booleanValue6;
                        c68713Cs.A02 = c31275Ejv;
                        c68713Cs.A01 = enumC32488FMg;
                        c68713Cs.A06 = strA0l2;
                        c68713Cs.A04 = immutableListBuild;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C1q0 c1q0 = c1q2.A00.A0L;
                        ScheduledFuture scheduledFuture = c1q0.A01;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        C0Js c0Js = c1q0.A02;
                        long jNow = c0Js.now();
                        long j = c1q0.A00;
                        if (j != 0 && jNow - j <= 500) {
                            c1q0.A01 = c1q0.A04.schedule(new RunnableC36045HCn(c1q0, c68713Cs), Math.max(0L, 500 - (c0Js.now() - c1q0.A00)), TimeUnit.MILLISECONDS);
                            break;
                        } else {
                            c1q0.A00 = c0Js.now();
                            c1q0.A03.AUq(c68713Cs);
                            break;
                        }
                    }
                }
                break;
            default:
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                if (interfaceC50532OXf == null || (objBAr2 = interfaceC50532OXf.BAr()) == null) {
                    c69753He = C69753He.A02;
                } else {
                    HT4 ht44 = (HT4) objBAr2;
                    if (ht44.A0O(C31619Epi.class, 414493787) != null) {
                        HT4 ht4A0F2 = AbstractC165607oQ.A0F(ht44, C31619Epi.class, 414493787);
                        HT4 ht4A0J14 = C18N.A0J(ht4A0F2, C31618Eph.class, 685661281, -793597905);
                        HT4 ht4A0J15 = C18N.A0J(ht4A0F2, C31616Epf.class, -295131044, 1114512550);
                        HT4 ht4A0J16 = C18N.A0J(ht4A0F2, C31617Epg.class, 494686369, -6818242);
                        if (ht4A0J14 != null && ht4A0J15 != null && ht4A0J16 != null) {
                            C69753He c69753He2 = C69753He.A02;
                            ZeroToken zeroTokenA00 = C5H9.A00((C31615Epe) AbstractC165607oQ.A0H(ht4A0J14, C31615Epe.class, -2075953448, -1857807958), (C31621Epk) AbstractC165607oQ.A0H(ht4A0J15, C31621Epk.class, 80988633, 1167748985));
                            ZeroToken zeroTokenA002 = C5H9.A00((C31615Epe) AbstractC165607oQ.A0H(ht4A0J14, C31615Epe.class, -2075953448, -1857807958), (C31621Epk) AbstractC165607oQ.A0H(ht4A0J16, C31621Epk.class, 80988633, 1167748985));
                            c69753He = new C69753He();
                            c69753He.A00 = zeroTokenA00;
                            c69753He.A01 = zeroTokenA002;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                }
                abstractC62992t9.set(c69753He);
                break;
        }
    }
}
