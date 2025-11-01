package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.GroupMembersPage;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Evj */
/* loaded from: classes7.dex */
public final class C31917Evj extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public GroupMembersPage A02;
    public C33792Fvn A03;
    public MigColorScheme A04;

    /* JADX WARN: Removed duplicated region for block: B:110:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0081  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C27552CxL c27552CxL;
        C4GG c4ggA0e;
        HT1 ht1;
        int i;
        Object[] objArr;
        String strA03;
        String string;
        InterfaceC163557ke interfaceC163557keA00;
        C24750yX.A0G(c479229a, 0);
        C33791Fvm c33791Fvm = (C33791Fvm) AbstractC272018e.A05(99578);
        ImmutableList.Builder builder = ImmutableList.builder();
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        GroupMembersPage groupMembersPage = this.A02;
        Integer numA01 = groupMembersPage.A01();
        C24750yX.A0C(numA01);
        MigColorScheme migColorScheme = this.A04;
        C24750yX.A0G(migColorScheme, 3);
        int iIntValue = numA01.intValue();
        if (iIntValue == 1) {
            String strA0t = C18N.A0t(c41681s6.A0C, 2132026246);
            c27552CxL = new C27552CxL();
            c27552CxL.A02 = strA0t.hashCode();
            c27552CxL.A04 = migColorScheme;
            c27552CxL.A07 = strA0t;
        } else {
            if (iIntValue != 2) {
                C18960nH.A0E("GroupMembersComponentSpec", "Attempting to update header views with unknown page source");
                ImmutableList immutableList = groupMembersPage.A00;
                C24750yX.A0C(immutableList);
                ImmutableList immutableList2 = groupMembersPage.A01;
                C24750yX.A0C(immutableList2);
                C33792Fvn c33792Fvn = this.A03;
                C18O.A1M(fbUserSession, 0, c33792Fvn);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    User user = (User) c4ggA0e.next();
                    C24750yX.A0F(user);
                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 16670);
                    Name name = user.A0a;
                    String strA00 = name.A00();
                    int iIntValue2 = numA01.intValue();
                    boolean z = false;
                    if (iIntValue2 != 2) {
                        if (iIntValue2 != 1) {
                            throw AnonymousClass001.A0L("Unknown group members page source");
                        }
                        if (user.A02() != C2MA.FULLY_BLOCKED) {
                            z = true;
                        }
                    } else if (!immutableList2.contains(user.A17)) {
                    }
                    if (strA00 != null && strA00.length() != 0) {
                        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                        c1083656wA0c.A00 = AbstractC93744aC.A03(user.A17, 1 - iIntValue2 != 0 ? "REPORT" : "BLOCK");
                        c1083656wA0c.A05(migColorScheme);
                        c1083656wA0c.A08 = ((C36571hz) c29931LmA0L.get()).A0Q(user);
                        c1083656wA0c.A08(strA00);
                        if (numA01 == C0RG.A01) {
                            int iOrdinal = user.A02().ordinal();
                            if (iOrdinal != 2) {
                                if (iOrdinal == 1) {
                                    ht1 = c33791Fvm.A00;
                                    i = 2132026224;
                                    objArr = new Object[1];
                                    strA03 = ECG.A0x(ht1);
                                    objArr[0] = strA03;
                                    string = ht1.getString(i, objArr);
                                    c1083656wA0c.A07(string);
                                    c1083656wA0c.A04 = new Gv3(7, user, c33792Fvn, numA01);
                                    c1083656wA0c.A0C = z;
                                    interfaceC163557keA00 = c1083656wA0c.A00();
                                    if (interfaceC163557keA00 != null) {
                                        builder2.add((Object) interfaceC163557keA00);
                                    }
                                }
                                string = null;
                                c1083656wA0c.A07(string);
                                c1083656wA0c.A04 = new Gv3(7, user, c33792Fvn, numA01);
                                c1083656wA0c.A0C = z;
                                interfaceC163557keA00 = c1083656wA0c.A00();
                                if (interfaceC163557keA00 != null) {
                                }
                            } else {
                                ht1 = c33791Fvm.A00;
                                i = 2132026223;
                                objArr = new Object[]{ECG.A0w(ht1), ECG.A0x(ht1)};
                                string = ht1.getString(i, objArr);
                                c1083656wA0c.A07(string);
                                c1083656wA0c.A04 = new Gv3(7, user, c33792Fvn, numA01);
                                c1083656wA0c.A0C = z;
                                interfaceC163557keA00 = c1083656wA0c.A00();
                                if (interfaceC163557keA00 != null) {
                                }
                            }
                        } else {
                            if (!z) {
                                ht1 = c33791Fvm.A00;
                                i = 2132026248;
                                objArr = new Object[1];
                                strA03 = name.A03();
                                objArr[0] = strA03;
                                string = ht1.getString(i, objArr);
                                c1083656wA0c.A07(string);
                                c1083656wA0c.A04 = new Gv3(7, user, c33792Fvn, numA01);
                                c1083656wA0c.A0C = z;
                                interfaceC163557keA00 = c1083656wA0c.A00();
                                if (interfaceC163557keA00 != null) {
                                }
                            }
                            string = null;
                            c1083656wA0c.A07(string);
                            c1083656wA0c.A04 = new Gv3(7, user, c33792Fvn, numA01);
                            c1083656wA0c.A0C = z;
                            interfaceC163557keA00 = c1083656wA0c.A00();
                            if (interfaceC163557keA00 != null) {
                            }
                        }
                    }
                }
                builder.addAll(C1C4.A01(builder2));
                C29Y c29y = C29X.A02;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(C0RG.A00, new C480229l(migColorScheme.BHB()), 2));
                C2H4 c2h4A00 = C1GB.A00(c41681s6);
                c2h4A00.A00(this.A01);
                C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
                C41681s6 c41681s62 = c2h4A00.A00;
                C2H4 c2h4A002 = C1GB.A00(c41681s62);
                C31881Euy c31881EuyA05 = C32014Exa.A05(c2h4A002.A00);
                c31881EuyA05.A2R(fbUserSession);
                c31881EuyA05.A0Y(1.0f);
                c31881EuyA05.A2S(builder.build());
                AbstractC165627oS.A1I(c31881EuyA05.A2N(), c41681s62, c2h4A002, c2h4A00, c29xA00);
                return C2H5.A0F(c41681s6, c2h4A00, c29xA0d);
            }
            Context context = c41681s6.A0C;
            String strA0t2 = C18N.A0t(context, 2132026247);
            String strA0t3 = C18N.A0t(context, 2132023362);
            c27552CxL = new C27552CxL();
            c27552CxL.A02 = AbstractC93744aC.A03(strA0t2, strA0t3);
            c27552CxL.A04 = migColorScheme;
            c27552CxL.A07 = strA0t2;
            c27552CxL.A05 = strA0t3;
            c27552CxL.A00 = 4;
        }
        builder.add((Object) c27552CxL.A00());
        ImmutableList immutableList3 = groupMembersPage.A00;
        C24750yX.A0C(immutableList3);
        ImmutableList immutableList22 = groupMembersPage.A01;
        C24750yX.A0C(immutableList22);
        C33792Fvn c33792Fvn2 = this.A03;
        C18O.A1M(fbUserSession, 0, c33792Fvn2);
        ImmutableList.Builder builder22 = ImmutableList.builder();
        c4ggA0e = C18N.A0e(immutableList3);
        while (c4ggA0e.hasNext()) {
        }
        builder.addAll(C1C4.A01(builder22));
        C29Y c29y2 = C29X.A02;
        C29X c29xA0d2 = AbstractC165607oQ.A0d(null, new C61692qy(C0RG.A00, new C480229l(migColorScheme.BHB()), 2));
        C2H4 c2h4A003 = C1GB.A00(c41681s6);
        c2h4A003.A00(this.A01);
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s622 = c2h4A003.A00;
        C2H4 c2h4A0022 = C1GB.A00(c41681s622);
        C31881Euy c31881EuyA052 = C32014Exa.A05(c2h4A0022.A00);
        c31881EuyA052.A2R(fbUserSession);
        c31881EuyA052.A0Y(1.0f);
        c31881EuyA052.A2S(builder.build());
        AbstractC165627oS.A1I(c31881EuyA052.A2N(), c41681s622, c2h4A0022, c2h4A003, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A003, c29xA0d2);
    }
}
