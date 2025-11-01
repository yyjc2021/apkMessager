package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.groups.members.component.seeall.GroupMemberSeeAllRowItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DB5 {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public CRE A0B;

    /* JADX WARN: Removed duplicated region for block: B:205:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x009a A[PHI: r5
      0x009a: PHI (r5v5 X.7iU) = (r5v4 X.7iU), (r5v11 X.7iU), (r5v11 X.7iU) binds: [B:207:0x0097, B:201:0x0058, B:202:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x041f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC163557ke A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, C6Xc c6Xc, E9W e9w, DB5 db5, EnumC25897CIv enumC25897CIv, InterfaceC30071E7i interfaceC30071E7i, EnumC28011By enumC28011By, ThreadSummary threadSummary, C28565Dct c28565Dct, C134936Up c134936Up, ParcelableSecondaryData parcelableSecondaryData, Integer num, HashMap map, boolean z, boolean z2, boolean z3, boolean z4) throws Resources.NotFoundException {
        SpannableStringBuilder spannableStringBuilderA0A;
        InterfaceC162287iU interfaceC162287iUA00;
        String strA00;
        Name name;
        String strA002;
        Integer num2;
        Resources resources;
        int i;
        String string;
        int length;
        Resources resources2;
        int i2;
        String str;
        String str2;
        String str3;
        AnonymousClass572 anonymousClass572;
        InterfaceC78183kB interfaceC78183kBA0U;
        C2KO c2ko;
        Pj5 pj5;
        int i3;
        Object objA00;
        int i4;
        Capabilities capabilities;
        User user = c28565Dct.A03;
        String string2 = null;
        long j = c28565Dct.A00;
        Long lValueOf = j != 0 ? Long.valueOf(j) : null;
        Context context2 = db5.A00;
        C24750yX.A0B(context2);
        String str4 = c28565Dct.A06;
        if (str4 == null || AbstractC18130li.A0Q(str4) || !z) {
            C24750yX.A0B(user);
            Name name2 = user.A0a;
            String strA003 = name2.A00();
            String string3 = (strA003 == null || AbstractC18130li.A0Q(strA003)) ? db5.A00.getResources().getString(2132026132) : name2.A00();
            C24750yX.A0C(string3);
            spannableStringBuilderA0A = AbstractC165607oQ.A0A(string3);
        } else {
            spannableStringBuilderA0A = AbstractC165607oQ.A0A(str4);
        }
        C273418w.A0G(db5.A09);
        EnumC28011By enumC28011By2 = EnumC28011By.A0E;
        if (enumC28011By != enumC28011By2 || lValueOf == null) {
            interfaceC162287iUA00 = AbstractC1083856y.A00(spannableStringBuilderA0A);
            if (enumC28011By != enumC28011By2) {
                C27137CpT c27137CpT = (C27137CpT) C273418w.A0D(db5.A08);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C1CR c1cr = user.A0X;
                if (c1cr == C1CR.A05) {
                    strA00 = user.A1S;
                    if (strA00 != null && !strA00.equals(AbstractC22353AkE.A0z(user))) {
                        arrayListA0t.add(strA00);
                    }
                    if (c1cr == C1CR.A03 && (str2 = user.A1S) != null && str2.length() != 0 && C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136152290539L)) {
                        arrayListA0t.add(AbstractC22999AvA.A00(str2));
                    }
                    if (c28565Dct.A01.A11() && c28565Dct.A02 == C2MG.A02) {
                        resources = context.getResources();
                        i = 2132023298;
                    } else {
                        num2 = c28565Dct.A04;
                        if (num2 == null) {
                            if (C0RG.A0N == num2) {
                                string = context.getString(2132023365);
                            } else {
                                C273418w.A0G(c27137CpT.A00);
                                if (c28565Dct.A02 == C2MG.A04) {
                                    string = "";
                                } else {
                                    resources = context.getResources();
                                    i = 2132029940;
                                }
                            }
                            length = string.length();
                            if (length != 0) {
                                arrayListA0t.add(string);
                            }
                            if (c28565Dct.A09) {
                                arrayListA0t.add(context.getResources().getString(2132023367));
                            }
                            if (c28565Dct.A0A) {
                                arrayListA0t.add(context.getResources().getString(2132023358));
                            }
                            if (user.A02() == C2MA.NOT_BLOCKED) {
                                resources2 = context.getResources();
                                i2 = 2132023354;
                            } else {
                                if (C5S5.A00(user)) {
                                    C273418w.A0G(c27137CpT.A01);
                                    C1BN.A0A();
                                    if (C18N.A1X(C1CO.A03(), 72343806363773129L)) {
                                        resources2 = context.getResources();
                                        i2 = 2132023363;
                                    }
                                }
                                if (length == 0 && (str = c28565Dct.A05) != null && !AbstractC18130li.A0Q(str)) {
                                    arrayListA0t.add(str);
                                }
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                AbstractC29281Ij.A08(null, " \u2022 ", sbA0k, arrayListA0t);
                                string2 = sbA0k.toString();
                            }
                            arrayListA0t.add(resources2.getString(i2));
                            if (length == 0) {
                                arrayListA0t.add(str);
                            }
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            AbstractC29281Ij.A08(null, " \u2022 ", sbA0k2, arrayListA0t);
                            string2 = sbA0k2.toString();
                        } else if (num2 == C0RG.A01) {
                            resources = context.getResources();
                            i = 2132023364;
                        } else if (num2 == C0RG.A0C) {
                            resources = context.getResources();
                            i = 2132023366;
                        }
                    }
                    string = resources.getString(i);
                    length = string.length();
                    if (length != 0) {
                    }
                    if (c28565Dct.A09) {
                    }
                    if (c28565Dct.A0A) {
                    }
                    if (user.A02() == C2MA.NOT_BLOCKED) {
                    }
                    arrayListA0t.add(resources2.getString(i2));
                    if (length == 0) {
                    }
                    StringBuilder sbA0k22 = AnonymousClass001.A0k();
                    AbstractC29281Ij.A08(null, " \u2022 ", sbA0k22, arrayListA0t);
                    string2 = sbA0k22.toString();
                } else {
                    if (str4 == null || str4.length() == 0 || (strA002 = (name = user.A0a).A00()) == null || strA002.length() == 0) {
                        strA00 = user.A1R;
                        if (strA00 != null && strA00.length() != 0 && c28565Dct.A01.A1N()) {
                        }
                        if (c1cr == C1CR.A03) {
                            arrayListA0t.add(AbstractC22999AvA.A00(str2));
                        }
                        if (c28565Dct.A01.A11()) {
                            num2 = c28565Dct.A04;
                            if (num2 == null) {
                            }
                        }
                    } else {
                        strA00 = name.A00();
                    }
                    arrayListA0t.add(strA00);
                    if (c1cr == C1CR.A03) {
                    }
                    if (c28565Dct.A01.A11()) {
                    }
                }
            }
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            String str5 = user.A17;
            c1083656wA0c.A00 = AbstractC93734aB.A09(str5);
            c1083656wA0c.A05(AbstractC165627oS.A0o(db5.A04));
            c1083656wA0c.A07(string2);
            str3 = c28565Dct.A07;
            C273418w.A0G(db5.A07);
            C36571hz c36571hz = (C36571hz) AbstractC93754aD.A0m(db5.A01, fbUserSession, 16670);
            if (str3 == null) {
                anonymousClass572 = new AnonymousClass572();
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str3);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                interfaceC78183kBA0U = c36571hz.A0F(uriA04, ImmutableList.m411of((Object) user.A0n));
            } else {
                anonymousClass572 = new AnonymousClass572();
                interfaceC78183kBA0U = c36571hz.A0U(user, C0RG.A00, z3);
            }
            anonymousClass572.A03(interfaceC78183kBA0U);
            anonymousClass572.A02(AbstractC165627oS.A0o(db5.A04));
            anonymousClass572.A03 = true;
            AnonymousClass573 anonymousClass573A00 = anonymousClass572.A00();
            C24750yX.A0F(anonymousClass573A00);
            c1083656wA0c.A03 = anonymousClass573A00;
            if (interfaceC162287iUA00 != null) {
                throw AnonymousClass001.A0O();
            }
            c1083656wA0c.A03(interfaceC162287iUA00);
            c1083656wA0c.A05 = new DRW(e9w, c28565Dct, 0);
            if (z4) {
                boolean zA00 = (threadSummary == null || (capabilities = threadSummary.A13) == null) ? false : capabilities.A00(21);
                int iOrdinal = enumC25897CIv.ordinal();
                C2KN c2kn = iOrdinal != 1 ? C2KN.A0A : C2KN.A09;
                if (iOrdinal != 1) {
                    c2ko = C2KO.A0D;
                    pj5 = Pj5.A06;
                } else {
                    c2ko = C2KO.A1L;
                    pj5 = Pj5.A05;
                }
                C1CQ c1cq = user.A0e;
                C22583Ao2 c22583Ao2 = (C22583Ao2) C273418w.A0D(db5.A06);
                C24750yX.A0F(c1cq);
                c22583Ao2.A07(c2kn, c2ko, c1cq);
                C1CQ c1cq2 = C1CQ.INCOMING_REQUEST;
                if (c1cq.equals(c1cq2)) {
                    ((C22583Ao2) C273418w.A0D(db5.A06)).A00(pj5, AbstractC93734aB.A09(str5));
                }
                if ((enumC25897CIv == EnumC25897CIv.A03 && C18N.A1X(AbstractC165617oR.A0Q(db5.A02), 72341972412801090L)) || (enumC25897CIv == EnumC25897CIv.A02 && C18N.A1X(AbstractC165617oR.A0Q(db5.A02), 72341972412866627L))) {
                    C1CQ c1cq3 = C1CQ.CAN_REQUEST;
                    Context context3 = db5.A00;
                    if (c1cq == c1cq3) {
                        i4 = 2132023369;
                    } else {
                        i4 = 2132023371;
                        if (c1cq == c1cq2) {
                            i4 = 2132023383;
                        }
                    }
                    objA00 = AbstractC22363AkO.A0T(new DSG(c0x0, pj5, c2kn, c2ko, fbUserSession, db5, enumC25897CIv, c1cq, user, 0, zA00), AbstractC165627oS.A0o(db5.A04), C18N.A0t(context3, i4), "");
                } else {
                    C1CQ c1cq4 = C1CQ.CAN_REQUEST;
                    Context context4 = db5.A00;
                    if (c1cq == c1cq4) {
                        i3 = 2132023369;
                    } else {
                        i3 = 2132023371;
                        if (c1cq == c1cq2) {
                            i3 = 2132023383;
                        }
                    }
                    objA00 = AbstractC22770ArN.A00(new DSG(c0x0, pj5, c2kn, c2ko, fbUserSession, db5, enumC25897CIv, c1cq, user, 1, zA00), AbstractC165627oS.A0o(db5.A04), C18N.A0t(context4, i3), "");
                }
                AbstractC22355AkG.A1S(c1083656wA0c, objA00);
            }
            if (((C208769vz) C273418w.A0D(db5.A05)).A00(context, fbUserSession, enumC28011By, user)) {
                int i5 = CommunityMemberListSource.A02.value;
                if (num == null || num.intValue() != i5) {
                    DRR.A00(c1083656wA0c, e9w, c28565Dct, 16);
                }
            } else if (c134936Up != null && !z4) {
                AbstractC22355AkG.A1S(c1083656wA0c, C109255Au.A01(context.getDrawable(C01892.fb_ic_dots_3_vertical_filled_24), new GwP(fbUserSession, db5, c134936Up, user), AbstractC22353AkE.A0v(db5.A00, 2132023375), AbstractC165627oS.A0o(db5.A04).B7P()));
            }
            C26721CiU c26721CiU = (C26721CiU) C1Y5.A00("com_facebook_messaging_groups_plugins_interfaces_memberlistitem_MemberListItemInterfaceSpec", "Top", new Object[]{db5.A00, AbstractC165627oS.A0o(db5.A04), fbUserSession, interfaceC30071E7i, enumC28011By, num, parcelableSecondaryData, c0x0, c28565Dct, threadSummary});
            CRE cre = new CRE();
            cre.A00 = c26721CiU;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            db5.A0B = cre;
            ImmutableList immutableListAX3 = c26721CiU.A00.AX3();
            if (immutableListAX3 != null) {
                c1083656wA0c.A06(immutableListAX3);
            }
            if ((enumC28011By == EnumC28011By.A0F || z) && c6Xc != null) {
                c1083656wA0c.A02(new C5E8(new DRY(fbUserSession, c6Xc, db5, c28565Dct, map)));
            }
            return AbstractC22353AkE.A0W(c1083656wA0c);
        }
        interfaceC162287iUA00 = AbstractC1083856y.A00(spannableStringBuilderA0A);
        Drawable drawable = context2.getDrawable(C01903.f3567x6732e2e2);
        int iA00 = EnumC45451zD.A07.A00();
        if (interfaceC162287iUA00 != null && drawable != null) {
            interfaceC162287iUA00 = new C5DU(drawable, interfaceC162287iUA00, null, 16.0f, 16.0f, iA00);
        }
        if (z || z2) {
        }
        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
        String str52 = user.A17;
        c1083656wA0c2.A00 = AbstractC93734aB.A09(str52);
        c1083656wA0c2.A05(AbstractC165627oS.A0o(db5.A04));
        c1083656wA0c2.A07(string2);
        str3 = c28565Dct.A07;
        C273418w.A0G(db5.A07);
        C36571hz c36571hz2 = (C36571hz) AbstractC93754aD.A0m(db5.A01, fbUserSession, 16670);
        if (str3 == null) {
        }
        anonymousClass572.A03(interfaceC78183kBA0U);
        anonymousClass572.A02(AbstractC165627oS.A0o(db5.A04));
        anonymousClass572.A03 = true;
        AnonymousClass573 anonymousClass573A002 = anonymousClass572.A00();
        C24750yX.A0F(anonymousClass573A002);
        c1083656wA0c2.A03 = anonymousClass573A002;
        if (interfaceC162287iUA00 != null) {
        }
    }

    public static final InterfaceC163557ke A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, E9W e9w, DB5 db5, EnumC25897CIv enumC25897CIv, EnumC28011By enumC28011By, ThreadSummary threadSummary, C28565Dct c28565Dct, C134936Up c134936Up, HashMap map, boolean z) {
        return A00(context, c0x0, fbUserSession, null, e9w, db5, enumC25897CIv, null, enumC28011By, threadSummary, c28565Dct, c134936Up, null, null, map, false, z, true, false);
    }

    public static final MigColorScheme A02(DB5 db5) {
        return AbstractC165627oS.A0o(db5.A04);
    }

    public static final void A03(Context context, C0X0 c0x0, FbUserSession fbUserSession, E9W e9w, DB5 db5, EnumC25897CIv enumC25897CIv, EnumC28011By enumC28011By, ThreadSummary threadSummary, C134936Up c134936Up, ImmutableList.Builder builder, Integer num, List list, boolean z, boolean z2, boolean z3) {
        ThreadKey threadKey;
        C271918d c271918d = new C271918d(db5.A01.A00.A00, 66265);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        int iOrdinal = enumC25897CIv.ordinal();
        C2KN c2kn = iOrdinal != 1 ? C2KN.A0A : C2KN.A09;
        C2KO c2ko = iOrdinal != 1 ? C2KO.A0D : C2KO.A1L;
        Iterator it = list.iterator();
        C28565Dct c28565Dct = null;
        while (it.hasNext()) {
            C28565Dct c28565Dct2 = (C28565Dct) it.next();
            User user = c28565Dct2.A03;
            String str = user.A17;
            if (C24750yX.areEqual(str, ((User) c271918d.get()).A17)) {
                c28565Dct = c28565Dct2;
            } else {
                C1CQ c1cq = user.A0e;
                if (c1cq == C1CQ.ARE_FRIENDS) {
                    arrayListA0t.add(c28565Dct2);
                    String str2 = user.A0a.displayName;
                    if (str2 != null) {
                        C24750yX.A0C(str);
                        String strA06 = user.A06();
                        if (strA06 == null) {
                            strA06 = "";
                        }
                        Uri uriA0F = AbstractC93734aB.A0F(strA06);
                        UserKey userKey = user.A0n;
                        C24750yX.A0C(userKey);
                        C2MG c2mg = c28565Dct2.A02;
                        GroupMemberSeeAllRowItem groupMemberSeeAllRowItem = new GroupMemberSeeAllRowItem();
                        groupMemberSeeAllRowItem.A04 = str;
                        groupMemberSeeAllRowItem.A05 = str2;
                        groupMemberSeeAllRowItem.A00 = uriA0F;
                        groupMemberSeeAllRowItem.A02 = userKey;
                        groupMemberSeeAllRowItem.A03 = num;
                        groupMemberSeeAllRowItem.A01 = c2mg;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t2.add(groupMemberSeeAllRowItem);
                    }
                } else if (c1cq == C1CQ.INCOMING_REQUEST && z3) {
                    arrayListA0t3.add(c28565Dct2);
                } else if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A14() || !user.A0B()) {
                    arrayListA0t4.add(c28565Dct2);
                } else {
                    arrayListA0t5.add(c28565Dct2);
                }
            }
        }
        if (c28565Dct != null) {
            if (z3) {
                arrayListA0t4.add(c28565Dct);
            } else {
                builder.add((Object) A01(context, null, fbUserSession, e9w, db5, EnumC25897CIv.A03, enumC28011By, threadSummary, c28565Dct, c134936Up, AnonymousClass001.A0w(), z));
            }
        }
        if (!arrayListA0t.isEmpty()) {
            ((C22583Ao2) C273418w.A0D(db5.A06)).A05(c2kn, c2ko, enumC25897CIv == EnumC25897CIv.A03 ? C2KS.A12 : C2KS.A0D);
            if (arrayListA0t.size() <= 4 || !z3) {
                if (!z2) {
                    A06(db5, builder, context.getString(2132023381));
                }
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    builder.add((Object) A01(context, null, fbUserSession, e9w, db5, enumC25897CIv, enumC28011By, threadSummary, (C28565Dct) it2.next(), c134936Up, AnonymousClass001.A0w(), z));
                }
            } else {
                if (!z2) {
                    String strA0t = C18N.A0t(context, 2132023381);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(db5.A04);
                    InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
                    C24750yX.A0D(interfaceC90634Ku);
                    long jHashCode = strA0t.hashCode();
                    String string = db5.A00.getString(2132023374);
                    DF0 df0 = new DF0(1, c0x0, fbUserSession, e9w, db5, enumC25897CIv, threadSummary, arrayListA0t2);
                    if (migColorSchemeA0o == null) {
                        throw AnonymousClass001.A0O();
                    }
                    builder.add((Object) new C1086258j(df0, null, interfaceC90634Ku, null, migColorSchemeA0o, strA0t, string, null, null, 1, jHashCode, true));
                }
                Iterator it3 = AbstractC12100Xa.A0p(arrayListA0t, 4).iterator();
                while (it3.hasNext()) {
                    builder.add((Object) A01(context, null, fbUserSession, e9w, db5, enumC25897CIv, enumC28011By, threadSummary, (C28565Dct) it3.next(), c134936Up, AnonymousClass001.A0w(), z));
                }
            }
        }
        if (!arrayListA0t5.isEmpty()) {
            if (!z2) {
                A06(db5, builder, context.getString(2132023379));
            }
            Iterator it4 = arrayListA0t5.iterator();
            while (it4.hasNext()) {
                C28565Dct c28565Dct3 = (C28565Dct) it4.next();
                User user2 = c28565Dct3.A03;
                C24750yX.A0B(user2);
                builder.add((Object) A00(context, c0x0, fbUserSession, null, e9w, db5, enumC25897CIv, null, enumC28011By, threadSummary, c28565Dct3, c134936Up, null, null, AnonymousClass001.A0w(), false, z, true, A07(user2)));
            }
        }
        if (arrayListA0t4.isEmpty() && arrayListA0t3.isEmpty()) {
            return;
        }
        ((C22583Ao2) C273418w.A0D(db5.A06)).A05(c2kn, c2ko, enumC25897CIv == EnumC25897CIv.A03 ? C2KS.A12 : C2KS.A0W);
        if (!z2) {
            A06(db5, builder, context.getString(2132023382));
        }
        Iterator it5 = arrayListA0t3.iterator();
        while (it5.hasNext()) {
            C28565Dct c28565Dct4 = (C28565Dct) it5.next();
            User user3 = c28565Dct4.A03;
            C24750yX.A0B(user3);
            builder.add((Object) A00(context, c0x0, fbUserSession, null, e9w, db5, enumC25897CIv, null, enumC28011By, threadSummary, c28565Dct4, c134936Up, null, null, AnonymousClass001.A0w(), false, z, true, A07(user3)));
        }
        Iterator it6 = arrayListA0t4.iterator();
        while (it6.hasNext()) {
            C28565Dct c28565Dct5 = (C28565Dct) it6.next();
            User user4 = c28565Dct5.A03;
            C24750yX.A0B(user4);
            builder.add((Object) A00(context, c0x0, fbUserSession, null, e9w, db5, enumC25897CIv, null, enumC28011By, threadSummary, c28565Dct5, c134936Up, null, null, AnonymousClass001.A0w(), false, z, true, A07(user4)));
        }
    }

    public static final void A04(C0X0 c0x0, String str) {
        C272118f.A01(66945);
        if (C18N.A1X(C1CO.A03(), 72341349643721548L)) {
            GQ2.A00.A01(c0x0, C39E.GROUP_MEMBERS, str);
        }
    }

    public static final void A05(CKK ckk, C6Xc c6Xc, DB5 db5, C28565Dct c28565Dct, HashMap map) {
        HashMap map2 = new HashMap(map);
        String str = c28565Dct.A03.A17;
        map2.put("contact_id", str);
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0G(c08540FuA0E, 3);
        CS7 cs7 = new CS7();
        cs7.A00 = map2;
        cs7.A01 = c08540FuA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0C(str);
        String str2 = (String) map2.get("origin");
        boolean zA1W = C18O.A1W(ckk, CKK.A02);
        long jA00 = C273418w.A00(db5.A03);
        c6Xc.A05(new C28042DJn(ckk, str, str2, C17700kr.A00, new CS7[]{cs7}, zA1W ? 1 : 0, jA00));
    }

    public static void A06(DB5 db5, ImmutableList.Builder builder, String str) {
        C24750yX.A0C(str);
        MigColorScheme migColorSchemeA02 = A02(db5);
        C27789D4g c27789D4g = new C27789D4g();
        c27789D4g.A00 = str.hashCode();
        c27789D4g.A06 = str;
        c27789D4g.A03 = migColorSchemeA02;
        builder.add((Object) c27789D4g.A01());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A07(User user) {
        boolean z;
        C1CQ c1cq = user.A0e;
        if (c1cq == C1CQ.CANNOT_REQUEST || c1cq == C1CQ.ARE_FRIENDS || c1cq == C1CQ.UNKNOWN || user.A05 || ((C34421dv) C272118f.A01(67655)).A01()) {
            z = false;
        } else {
            z = true;
            if (user.A07) {
            }
        }
        return z && !user.A0r.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
    }

    public final ImmutableList A08(Context context, C0X0 c0x0, FbUserSession fbUserSession, C6Xc c6Xc, E9W e9w, InterfaceC30071E7i interfaceC30071E7i, EnumC28011By enumC28011By, ThreadSummary threadSummary, C134936Up c134936Up, ParcelableSecondaryData parcelableSecondaryData, Integer num, Integer num2, HashMap map, List list, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0H(fbUserSession, 0, list);
        C24750yX.A0G(e9w, 6);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (num2 != null && num2.intValue() == 0) {
            C26721CiU c26721CiU = (C26721CiU) C1Y5.A00("com_facebook_messaging_groups_plugins_interfaces_memberlistitem_MemberListItemInterfaceSpec", "Top", new Object[]{this.A00, AbstractC165627oS.A0o(this.A04), fbUserSession, null, enumC28011By, num, parcelableSecondaryData, c0x0, null, threadSummary});
            CRE cre = new CRE();
            cre.A00 = c26721CiU;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0B = cre;
            InterfaceC163557ke interfaceC163557keAwJ = cre.A00.A00.AwJ(context, DRS.A00(e9w, 110));
            if (interfaceC163557keAwJ != null) {
                builderA0x.add((Object) interfaceC163557keAwJ);
            }
        }
        int i = CommunityMemberListSource.A0L.value;
        if ((num == null || num.intValue() != i) && num2 != null && num2.intValue() == 0 && threadSummary != null && C18N.A1X(AbstractC165617oR.A0Q(this.A02), 72341972412735553L)) {
            A03(context, c0x0, fbUserSession, e9w, this, EnumC25897CIv.A02, enumC28011By, threadSummary, c134936Up, builderA0x, num2, list, z3, false, C18N.A1X(AbstractC165617oR.A0Q(this.A02), 72341972412735553L));
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                builderA0x.add((Object) A00(context, c0x0, fbUserSession, c6Xc, e9w, this, EnumC25897CIv.A03, interfaceC30071E7i, enumC28011By, threadSummary, (C28565Dct) it.next(), c134936Up, parcelableSecondaryData, num, map, z2, z3, z4, false));
            }
        }
        C26721CiU c26721CiU2 = (C26721CiU) C1Y5.A00("com_facebook_messaging_groups_plugins_interfaces_memberlistitem_MemberListItemInterfaceSpec", "Bottom", new Object[]{this.A00, AbstractC165627oS.A0o(this.A04), fbUserSession, null, enumC28011By, num, parcelableSecondaryData, c0x0, null, threadSummary});
        CRE cre2 = new CRE();
        cre2.A00 = c26721CiU2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = cre2;
        InterfaceC163557ke interfaceC163557keAwJ2 = c26721CiU2.A00.AwJ(context, DRS.A00(e9w, 111));
        if (interfaceC163557keAwJ2 != null) {
            builderA0x.add((Object) interfaceC163557keAwJ2);
        }
        if (z) {
            builderA0x.add((Object) new C52P(36, 36));
        }
        return C1C4.A01(builderA0x);
    }
}
