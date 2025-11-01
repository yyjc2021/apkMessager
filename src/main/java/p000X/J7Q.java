package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class J7Q {
    public C0NH A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0265, code lost:
    
        if (r6.A04.equals(r0.A17) != false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(FbUserSession fbUserSession, C118265hN c118265hN, C40972Ja1 c40972Ja1, InterfaceC44560Kyg interfaceC44560Kyg) throws Resources.NotFoundException {
        User user;
        String string;
        ML3 ml3;
        JQR jqr;
        String string2;
        Context context;
        int i;
        Object[] objArr;
        EnumC56804SWm enumC56804SWm;
        Context context2;
        int i2;
        ImmutableList immutableListM410of;
        C40968JZx c40968JZx;
        InterfaceC44561Kyh kfh;
        String string3;
        ML3 ml32;
        JQR jqr2;
        JQR jqr3;
        CurrencyAmount currencyAmount;
        String str;
        String quantityString;
        User user2;
        Resources resources;
        int i3;
        Object[] objArrA1a;
        C4GG it;
        int i4;
        int i5;
        int i6;
        C4GG it2;
        int size;
        C58462jc c58462jcA0K;
        User user3;
        Resources resources2;
        int i7;
        Object[] objArr2;
        ImmutableList immutableList = c40972Ja1.A0D;
        if (immutableList != null && !immutableList.isEmpty()) {
            KFG kfg = new KFG(fbUserSession, (J2I) this.A03.get(), c40972Ja1, interfaceC44560Kyg);
            CurrencyAmount currencyAmount2 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList.m410of();
            Integer numA10 = AbstractC93734aB.A10();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String str2 = "";
            ImmutableList immutableList2 = c40972Ja1.A0C;
            C2N6.A07(immutableList2, "actions");
            C40283J8d c40283J8d = c40972Ja1.A06;
            String str3 = c40972Ja1.A0J;
            I6E i6e = c40972Ja1.A07;
            Boolean bool = c40972Ja1.A0F;
            C2N6.A07(bool, "shouldHideDetails");
            Uri uri = c40972Ja1.A00;
            String str4 = c40972Ja1.A0I;
            if (!TextUtils.isEmpty(str4)) {
                str2 = str4;
                C2N6.A07(str4, "infoText");
            }
            CurrencyAmount currencyAmount3 = c40972Ja1.A04;
            if (currencyAmount3 != null) {
                currencyAmount2 = currencyAmount3;
                hashSetA0x = AbstractC93764aE.A0e("amount", hashSetA0x, hashSetA0x);
            }
            interfaceC44560Kyg.ABc(c118265hN, new C40968JZx(uri, null, currencyAmount2, c40283J8d, i6e, null, immutableList2, immutableList, immutableListM410of2, bool, numA10, str2, str3, null, null, "", hashSetA0x), kfg);
            return;
        }
        ImmutableList immutableList3 = c40972Ja1.A0E;
        if (!immutableList3.isEmpty()) {
            J5F j5f = (J5F) this.A01.get();
            C41884Jr5 c41884Jr5 = j5f.A01;
            if (C41884Jr5.A01(c41884Jr5, c40972Ja1)) {
                string3 = c41884Jr5.A00.getString(2132030170);
                ml32 = ML3.PAY;
            } else if (c41884Jr5.A03(c40972Ja1)) {
                string3 = c41884Jr5.A00.getString(2132030167);
                ml32 = ML3.ACCEPT_MONEY;
            } else {
                AbstractC36437HSs.A1Q(c41884Jr5.A03);
                if (!C41884Jr5.A02(c41884Jr5, c40972Ja1)) {
                    User user4 = c40972Ja1.A0A;
                    if (user4 == null) {
                        c41884Jr5.A01.DBI(AnonymousClass001.A0Y(c41884Jr5), "Requester was null on the view model");
                    }
                    jqr2 = new JQR();
                    if (C41884Jr5.A01(c41884Jr5, c40972Ja1)) {
                        jqr3 = new JQR();
                    } else {
                        String string4 = c41884Jr5.A00.getString(2132030169);
                        ML3 ml33 = ML3.DECLINE_REQUEST;
                        jqr3 = new JQR();
                        jqr3.A01 = string4;
                        jqr3.A00 = ml33;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    ImmutableList immutableListM410of3 = ImmutableList.m410of();
                    ImmutableList.m410of();
                    currencyAmount = c40972Ja1.A04;
                    HashSet hashSetA0m = ECJ.A0m(currencyAmount, "amount", hashSetA0x2, hashSetA0x2);
                    C45908LmE c45908LmE = c40972Ja1.A08;
                    C58462jc c58462jc = c40972Ja1.A02;
                    str = c40972Ja1.A0J;
                    if (str != null || str.trim().length() <= 0) {
                        if (currencyAmount != null || (user2 = c40972Ja1.A0A) == null) {
                            c41884Jr5.A01.DBR("GroupRequestPaymentBubbleTextHelper", "Unexpected null data in getInfoTextNoMemo");
                            quantityString = "";
                        } else {
                            AbstractC36437HSs.A1Q(c41884Jr5.A03);
                            String strA03 = currencyAmount.A03(C0RG.A0C, c41884Jr5.A02.A04());
                            int size2 = C41884Jr5.A00(c40972Ja1).size();
                            if (user2.A17.equals(c41884Jr5.A04)) {
                                resources = c41884Jr5.A00.getResources();
                                i3 = R.plurals._name_removed__res_0x7f120047;
                                objArrA1a = AnonymousClass001.A1a(strA03, size2);
                            } else {
                                boolean zA02 = C41884Jr5.A02(c41884Jr5, c40972Ja1);
                                resources = c41884Jr5.A00.getResources();
                                if (zA02) {
                                    quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f120049, size2 - 1, C18O.A1a(user2.A0a, strA03, size2 - 1));
                                } else {
                                    i3 = R.plurals._name_removed__res_0x7f120045;
                                    objArrA1a = C18O.A1a(user2.A0a, strA03, size2);
                                }
                            }
                            quantityString = resources.getQuantityString(i3, size2, objArrA1a);
                        }
                    } else if (currencyAmount == null || (user3 = c40972Ja1.A0A) == null) {
                        c41884Jr5.A01.DBI("GroupRequestPaymentBubbleTextHelper", "Unexpected null data in getInfoText");
                        quantityString = "";
                    } else {
                        AbstractC36437HSs.A1Q(c41884Jr5.A03);
                        String strA032 = currencyAmount.A03(C0RG.A0C, c41884Jr5.A02.A04());
                        int size3 = C41884Jr5.A00(c40972Ja1).size();
                        if (user3.A17.equals(c41884Jr5.A04)) {
                            resources2 = c41884Jr5.A00.getResources();
                            i7 = R.plurals._name_removed__res_0x7f120046;
                            objArr2 = new Object[]{strA032, Integer.valueOf(size3), str};
                        } else {
                            boolean zA022 = C41884Jr5.A02(c41884Jr5, c40972Ja1);
                            resources2 = c41884Jr5.A00.getResources();
                            if (zA022) {
                                quantityString = resources2.getQuantityString(R.plurals._name_removed__res_0x7f120048, size3 - 1, user3.A0a, strA032, Integer.valueOf(size3 - 1), str);
                            } else {
                                i7 = R.plurals._name_removed__res_0x7f120044;
                                objArr2 = new Object[]{user3.A0a, strA032, Integer.valueOf(size3), str};
                            }
                        }
                        quantityString = resources2.getQuantityString(i7, size3, objArr2);
                    }
                    C2N6.A07(quantityString, "infoText");
                    it = immutableList3.iterator();
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    while (it.hasNext()) {
                        MJ7 mj7 = (MJ7) AbstractC93734aB.A0V(it).A0h(MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1704809566);
                        if (mj7 != null) {
                            int iOrdinal = mj7.ordinal();
                            if (iOrdinal == 6) {
                                i4++;
                            } else if (iOrdinal == 2) {
                                i5++;
                            }
                        }
                        i6++;
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    if (i4 > 0) {
                        sbA0k.append(c41884Jr5.A00.getString(2132030244, AnonymousClass001.A1Z(i4)));
                    }
                    if (i5 > 0) {
                        if (sbA0k.length() > 0) {
                            sbA0k.append(" \u00b7 ");
                        }
                        sbA0k.append(c41884Jr5.A00.getString(2132030243, AnonymousClass001.A1Z(i5)));
                    }
                    if (i6 > 0) {
                        if (sbA0k.length() > 0) {
                            sbA0k.append(" \u00b7 ");
                        }
                        sbA0k.append(c41884Jr5.A00.getString(2132030245, AnonymousClass001.A1Z(i6)));
                    }
                    String string5 = sbA0k.toString();
                    C2N6.A07(string5, "statusText");
                    String str5 = jqr2.A01;
                    String str6 = jqr3.A01;
                    C40283J8d c40283J8d2 = c40972Ja1.A06;
                    I6E i6e2 = c40972Ja1.A07;
                    Boolean bool2 = c40972Ja1.A0F;
                    C2N6.A07(bool2, "shouldHideDetails");
                    Uri uri2 = c40972Ja1.A00;
                    Context context3 = interfaceC44560Kyg.getContext();
                    HashMap mapA0w = AnonymousClass001.A0w();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    it2 = immutableList3.iterator();
                    while (it2.hasNext()) {
                        C38102I7r c38102I7r = (C38102I7r) it2.next();
                        if (c38102I7r.A0h(MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1704809566) == MJ7.TRANSFER_COMPLETED && (c58462jcA0K = C18N.A0K(c38102I7r, 693933935, 684260477)) != null) {
                            C48332Ba c48332Ba = (C48332Ba) C1C7.A03(j5f.A00, fbUserSession, 65744);
                            String strA0m = c58462jcA0K.A0m();
                            User userA0f = ECI.A0f(c48332Ba, strA0m);
                            if (userA0f != null) {
                                arrayListA0t.add(userA0f);
                            }
                            mapA0w.put(strA0m, c38102I7r);
                        }
                    }
                    Collections.sort(arrayListA0t, new C22903Atb(j5f, mapA0w, 4));
                    size = arrayListA0t.size();
                    if (size > 5) {
                        size = 4;
                    }
                    List<User> listSubList = arrayListA0t.subList(0, size);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    for (User user5 : listSubList) {
                        int iA0J = AbstractC36435HSq.A0J(context3.getResources(), C01882._name_removed__res_0x7f19000e);
                        PicSquare picSquareA04 = user5.A04();
                        if (picSquareA04 != null) {
                            builderA0x.add((Object) picSquareA04.A00(iA0J).url);
                        }
                    }
                    ImmutableList immutableListBuild = builderA0x.build();
                    C2N6.A07(immutableListBuild, "facepileUris");
                    Integer numValueOf = Integer.valueOf(mapA0w.size());
                    C2N6.A07(numValueOf, "facepileTotal");
                    c40968JZx = new C40968JZx(uri2, c58462jc, currencyAmount, c40283J8d2, i6e2, c45908LmE, immutableListM410of3, null, immutableListBuild, bool2, numValueOf, quantityString, str, str5, str6, string5, hashSetA0m);
                    kfh = new KFI(fbUserSession, j5f, c40972Ja1, jqr2, jqr3, interfaceC44560Kyg);
                }
                string3 = c41884Jr5.A00.getString(2132030172);
                ml32 = ML3.VIEW_RECEIPT;
            }
            jqr2 = new JQR();
            jqr2.A01 = string3;
            jqr2.A00 = ml32;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (C41884Jr5.A01(c41884Jr5, c40972Ja1)) {
            }
            HashSet hashSetA0x22 = AnonymousClass001.A0x();
            ImmutableList immutableListM410of32 = ImmutableList.m410of();
            ImmutableList.m410of();
            currencyAmount = c40972Ja1.A04;
            HashSet hashSetA0m2 = ECJ.A0m(currencyAmount, "amount", hashSetA0x22, hashSetA0x22);
            C45908LmE c45908LmE2 = c40972Ja1.A08;
            C58462jc c58462jc2 = c40972Ja1.A02;
            str = c40972Ja1.A0J;
            if (str != null) {
                if (currencyAmount != null) {
                    c41884Jr5.A01.DBR("GroupRequestPaymentBubbleTextHelper", "Unexpected null data in getInfoTextNoMemo");
                    quantityString = "";
                    C2N6.A07(quantityString, "infoText");
                    it = immutableList3.iterator();
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    while (it.hasNext()) {
                    }
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    if (i4 > 0) {
                    }
                    if (i5 > 0) {
                    }
                    if (i6 > 0) {
                    }
                    String string52 = sbA0k2.toString();
                    C2N6.A07(string52, "statusText");
                    String str52 = jqr2.A01;
                    String str62 = jqr3.A01;
                    C40283J8d c40283J8d22 = c40972Ja1.A06;
                    I6E i6e22 = c40972Ja1.A07;
                    Boolean bool22 = c40972Ja1.A0F;
                    C2N6.A07(bool22, "shouldHideDetails");
                    Uri uri22 = c40972Ja1.A00;
                    Context context32 = interfaceC44560Kyg.getContext();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    it2 = immutableList3.iterator();
                    while (it2.hasNext()) {
                    }
                    Collections.sort(arrayListA0t2, new C22903Atb(j5f, mapA0w2, 4));
                    size = arrayListA0t2.size();
                    if (size > 5) {
                    }
                    List<User> listSubList2 = arrayListA0t2.subList(0, size);
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    while (r5.hasNext()) {
                    }
                    ImmutableList immutableListBuild2 = builderA0x2.build();
                    C2N6.A07(immutableListBuild2, "facepileUris");
                    Integer numValueOf2 = Integer.valueOf(mapA0w2.size());
                    C2N6.A07(numValueOf2, "facepileTotal");
                    c40968JZx = new C40968JZx(uri22, c58462jc2, currencyAmount, c40283J8d22, i6e22, c45908LmE2, immutableListM410of32, null, immutableListBuild2, bool22, numValueOf2, quantityString, str, str52, str62, string52, hashSetA0m2);
                    kfh = new KFI(fbUserSession, j5f, c40972Ja1, jqr2, jqr3, interfaceC44560Kyg);
                }
            }
        } else {
            User user6 = c40972Ja1.A0B;
            if (user6 == null || (user = c40972Ja1.A09) == null) {
                this.A00.DBR("CompositeP2pPaymentBubbleController", "Tried to bind unsupported bubble data.");
                return;
            }
            J4Z j4z = (J4Z) this.A02.get();
            C41856Jqb c41856Jqb = j4z.A01;
            String str7 = c40972Ja1.A0H;
            if (str7 == null) {
                jqr = new JQR();
            } else {
                Context context4 = c41856Jqb.A00;
                AbstractC93744aC.A17(context4);
                if (!C41856Jqb.A02(c41856Jqb, c40972Ja1) || c40972Ja1.A0L == null) {
                    string = context4.getString(2132030171);
                    ml3 = ML3.VIEW_RECEIPT;
                } else {
                    string = context4.getString(2132030168);
                    ml3 = ML3.ACCEPT_MONEY;
                }
                jqr = new JQR();
                jqr.A01 = string;
                jqr.A00 = ml3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            HashSet hashSetA0x3 = AnonymousClass001.A0x();
            ImmutableList.m410of();
            ImmutableList.m410of();
            CurrencyAmount currencyAmount4 = c40972Ja1.A04;
            HashSet hashSetA0m3 = ECJ.A0m(currencyAmount4, "amount", hashSetA0x3, hashSetA0x3);
            String str8 = c40972Ja1.A0J;
            if (str8 == null || str8.trim().length() <= 0) {
                AbstractC93744aC.A17(c41856Jqb.A00);
                if (C41856Jqb.A02(c41856Jqb, c40972Ja1) && c40972Ja1.A0L != null) {
                    string2 = C41856Jqb.A01(c41856Jqb, c40972Ja1);
                } else if (currencyAmount4 != null) {
                    String strA00 = C41856Jqb.A00(c41856Jqb, c40972Ja1);
                    boolean zEquals = user6.A17.equals(c41856Jqb.A04);
                    context = c41856Jqb.A00;
                    if (zEquals) {
                        i = 2132030156;
                        objArr = new Object[2];
                    } else {
                        i = 2132030159;
                        objArr = new Object[2];
                        user = user6;
                    }
                    objArr[0] = user.A0a;
                    objArr[1] = strA00;
                    string2 = context.getString(i, objArr);
                } else {
                    C0NH c0nh = c41856Jqb.A01;
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("Failed to getPaymentInfoTextNoMemo. amount: ");
                    sbA0k3.append(currencyAmount4);
                    sbA0k3.append(", sender: ");
                    sbA0k3.append(user6);
                    c0nh.DBR("IndividualPaymentBubbleTextHelper", AnonymousClass001.A0Z(user, ", receiverProfile: ", sbA0k3));
                    string2 = "";
                }
                C2N6.A07(string2, "infoText");
                enumC56804SWm = c40972Ja1.A01;
                if (enumC56804SWm == null) {
                    int iOrdinal2 = enumC56804SWm.ordinal();
                    context2 = c41856Jqb.A00;
                    switch (iOrdinal2) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                        case 7:
                            i2 = 2132033428;
                            break;
                        case 5:
                        default:
                            i2 = 2132033430;
                            break;
                        case 8:
                            i2 = 2132033429;
                            break;
                    }
                } else {
                    context2 = c41856Jqb.A00;
                    i2 = 2132030292;
                }
                String string6 = context2.getString(i2);
                C2N6.A07(string6, "statusText");
                c41856Jqb.A03.now();
                ImmutableList immutableListM410of4 = ImmutableList.m410of();
                C2N6.A07(immutableListM410of4, "facepileUris");
                String str9 = jqr.A01;
                immutableListM410of = c40972Ja1.A0C;
                if (immutableListM410of == null) {
                    immutableListM410of = ImmutableList.m410of();
                }
                C2N6.A07(immutableListM410of, "actions");
                I6E i6e3 = c40972Ja1.A07;
                Boolean bool3 = c40972Ja1.A0F;
                C2N6.A07(bool3, "shouldHideDetails");
                Uri uri3 = c40972Ja1.A00;
                ImmutableList immutableList4 = immutableListM410of;
                String str10 = string2;
                if (str7 != null) {
                    c40968JZx = new C40968JZx(uri3, null, currencyAmount4, null, i6e3, null, immutableList4, immutableList, immutableListM410of4, bool3, 0, str10, str8, str9, null, string6, hashSetA0m3);
                    kfh = null;
                } else {
                    c40968JZx = new C40968JZx(uri3, null, currencyAmount4, null, i6e3, null, immutableList4, immutableList, immutableListM410of4, bool3, 0, str10, str8, str9, null, string6, hashSetA0m3);
                    kfh = new KFH(fbUserSession, j4z, c40972Ja1, jqr, interfaceC44560Kyg);
                }
            } else {
                AbstractC93744aC.A17(c41856Jqb.A00);
                if (!C41856Jqb.A02(c41856Jqb, c40972Ja1) || c40972Ja1.A0L == null) {
                    if (currencyAmount4 != null) {
                        String strA002 = C41856Jqb.A00(c41856Jqb, c40972Ja1);
                        boolean zEquals2 = user6.A17.equals(c41856Jqb.A04);
                        context = c41856Jqb.A00;
                        if (zEquals2) {
                            i = 2132030155;
                            objArr = new Object[3];
                        } else {
                            i = 2132030157;
                            objArr = new Object[3];
                            user = user6;
                        }
                        objArr[0] = user.A0a;
                        objArr[1] = strA002;
                        objArr[2] = str8;
                        string2 = context.getString(i, objArr);
                    } else {
                        C0NH c0nh2 = c41856Jqb.A01;
                        StringBuilder sbA0k4 = AnonymousClass001.A0k();
                        sbA0k4.append("Failed to getPaymentInfoText. amount: ");
                        sbA0k4.append(currencyAmount4);
                        sbA0k4.append(", sender: ");
                        sbA0k4.append(user6);
                        c0nh2.DBR("IndividualPaymentBubbleTextHelper", AnonymousClass001.A0Z(user, ", receiverProfile: ", sbA0k4));
                        string2 = "";
                    }
                }
                C2N6.A07(string2, "infoText");
                enumC56804SWm = c40972Ja1.A01;
                if (enumC56804SWm == null) {
                }
                String string62 = context2.getString(i2);
                C2N6.A07(string62, "statusText");
                c41856Jqb.A03.now();
                ImmutableList immutableListM410of42 = ImmutableList.m410of();
                C2N6.A07(immutableListM410of42, "facepileUris");
                String str92 = jqr.A01;
                immutableListM410of = c40972Ja1.A0C;
                if (immutableListM410of == null) {
                }
                C2N6.A07(immutableListM410of, "actions");
                I6E i6e32 = c40972Ja1.A07;
                Boolean bool32 = c40972Ja1.A0F;
                C2N6.A07(bool32, "shouldHideDetails");
                Uri uri32 = c40972Ja1.A00;
                ImmutableList immutableList42 = immutableListM410of;
                String str102 = string2;
                if (str7 != null) {
                }
            }
        }
        interfaceC44560Kyg.ABd(c40968JZx, kfh);
    }
}
