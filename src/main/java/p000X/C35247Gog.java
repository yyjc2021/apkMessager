package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.communitymessaging.model.ChannelMember;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Gog */
/* loaded from: classes7.dex */
public final class C35247Gog implements InterfaceC36398HQy {

    /* renamed from: $t */
    public final int f1895$t;
    public final Object A00;

    public C35247Gog(Object obj, int i) {
        this.f1895$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36398HQy
    public void BuE(RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, User user, int i, int i2, int i3) {
        switch (this.f1895$t) {
            case 0:
                C24750yX.A0G(user, 0);
                C30604EVu.A0F((C30604EVu) this.A00, interfaceC36423HSd, user, i3, i2);
                break;
            case 1:
                C24750yX.A0G(user, 0);
                EW3.A06((EW3) this.A00, interfaceC36423HSd, user, i3, i2);
                break;
            case 2:
                C24750yX.A0G(user, 0);
                C30600EVo.A03((C30600EVo) this.A00, user);
                break;
            case 3:
                F2j f2j = (F2j) this.A00;
                GRi gRi = f2j.A06;
                C24750yX.A0G(user, 0);
                ArrayList arrayList = gRi.A0Z;
                boolean z = false;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (C24750yX.areEqual(ECG.A14(it), user.A17)) {
                                z = true;
                            }
                        }
                    }
                }
                if (!z) {
                    Set set = f2j.A06.A0c;
                    String str = user.A17;
                    if (set.contains(str) && C18N.A1X((C4A5) C273418w.A0D(((G9S) f2j.A0J.get()).A00), 72341431246789524L)) {
                        GE4 ge4 = (GE4) f2j.A0M.get();
                        Context contextA05 = ECG.A05(f2j, f2j.A00);
                        String strA0z = AbstractC22353AkE.A0z(user);
                        boolean zA1Z = AbstractC22357AkI.A1Z(strA0z);
                        C23061AwO c23061AwOA0Q = ECJ.A0Q(contextA05, ge4.A00);
                        c23061AwOA0Q.A0P(C18O.A0f(contextA05, strA0z, 2132029508));
                        c23061AwOA0Q.A0J(C18O.A0f(contextA05, strA0z, 2132029507));
                        c23061AwOA0Q.A0K(zA1Z);
                        c23061AwOA0Q.A09(GU8.A00);
                        AbstractC22355AkG.A17(c23061AwOA0Q);
                        break;
                    } else {
                        C2BJ c2bj = f2j.A05;
                        Integer numValueOf = Integer.valueOf(i2);
                        Integer numValueOf2 = Integer.valueOf(i3);
                        String strA03 = F2j.A03(f2j);
                        GRi gRi2 = f2j.A06;
                        Context context = gRi2.A04;
                        C273318u.A05(context, 66955);
                        if (C18N.A1X(C1CO.A0A(gRi2.A07), 36313403027037332L)) {
                            EFI efi = (EFI) C273318u.A05(context, 99236);
                            UserKey userKey = user.A0n;
                            C24750yX.A0C(userKey);
                            efi.A00(userKey);
                        }
                        ECF.A0f(f2j.A02).A05(ImmutableList.m411of((Object) user));
                        c2bj.A06(rankingLoggingItem, null, dataSourceIdentifier, c51b, interfaceC36423HSd, numValueOf, numValueOf2, null, str, strA03, str, user.A1S, false);
                    }
                } else {
                    f2j.A05.A0A(c51b, interfaceC36423HSd, user.A17, i2, i3);
                }
                F2j.A0C(f2j, f2j.A05.A00);
                if (!z) {
                    GRi gRi3 = f2j.A06;
                    if (!(gRi3.A0O.A11() ? gRi3.A07() : gRi3.A08())) {
                        Object objA0l = AbstractC165617oR.A0l(f2j, 49365);
                        C30299EHe c30299EHe = (C30299EHe) AbstractC272018e.A07(f2j.requireContext(), 66697);
                        C1E6.A0E(new H8T(f2j, user, objA0l, i, i2, 0), c30299EHe.A01(user.A0n), ECI.A17());
                        break;
                    } else {
                        ((GE4) f2j.A0M.get()).A01(f2j.requireContext());
                    }
                } else {
                    F2j.A08(f2j, user);
                }
                F2j.A06(f2j);
                F2j.A0B(f2j, f2j.A0C, true);
                f2j.A06.A05();
                break;
            default:
                F2m f2m = (F2m) this.A00;
                F2m.A09(rankingLoggingItem, f2m, dataSourceIdentifier, interfaceC36423HSd, user, i2, i3, false);
                F2m.A0J(f2m, user);
                break;
        }
    }

    @Override // p000X.InterfaceC36398HQy
    public void C0l(String str, Integer num, String str2) throws Resources.NotFoundException {
        String str3;
        String str4;
        String strA0k;
        C37893Hzj c37893HzjA03;
        String strA0k2;
        GE4 ge4;
        Context contextA05;
        GE4 ge42;
        Context contextA052;
        switch (this.f1895$t) {
            case 0:
                C30604EVu c30604EVu = (C30604EVu) this.A00;
                int i = C30604EVu.A0e;
                ChannelMember channelMember = (ChannelMember) c30604EVu.A0R.get(str2);
                if (channelMember != null) {
                    str3 = "colorScheme";
                    str4 = "viewDataModel";
                    if (!channelMember.A02) {
                        String strA11 = AbstractC22359AkK.A11(AbstractC93744aC.A05(c30604EVu), str, 2132022345);
                        C34558GbV c34558GbV = c30604EVu.A05;
                        if (c34558GbV != null) {
                            if (c34558GbV.A01 == AbstractC33026Fie.A00(C0RG.A0C)) {
                                strA11 = AbstractC93744aC.A05(c30604EVu).getString(2132031183);
                            }
                            C0M4 c0m4 = c30604EVu.A02;
                            if (c0m4 != null) {
                                c0m4.get();
                                Context contextRequireContext = c30604EVu.requireContext();
                                MigColorScheme migColorScheme = c30604EVu.A0A;
                                if (migColorScheme != null) {
                                    c37893HzjA03 = C93784aG.A03(contextRequireContext, migColorScheme);
                                    c37893HzjA03.A0B(strA11);
                                    strA0k2 = AbstractC93744aC.A05(c30604EVu).getString(2132022344);
                                    c37893HzjA03.A0A(strA0k2);
                                    c37893HzjA03.A07(null, AbstractC93744aC.A05(c30604EVu).getString(2132022330));
                                    c37893HzjA03.A00().show();
                                    return;
                                }
                                C24750yX.A0O(str3);
                                throw C0RU.createAndThrow();
                            }
                            C24750yX.A0O("alertDialogBuilder");
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0O(str4);
                        throw C0RU.createAndThrow();
                    }
                    if (channelMember.A03) {
                        String strA112 = AbstractC22359AkK.A11(AbstractC93744aC.A05(c30604EVu), str, 2132022329);
                        strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A05(c30604EVu), 2132022328);
                        C34558GbV c34558GbV2 = c30604EVu.A05;
                        if (c34558GbV2 != null) {
                            if (c34558GbV2.A01 == AbstractC33026Fie.A00(C0RG.A0C)) {
                                strA112 = AbstractC93744aC.A05(c30604EVu).getString(2132031183);
                                strA0k2 = AbstractC93744aC.A0l(AbstractC93744aC.A05(c30604EVu), str, 2132031182);
                            }
                            C0M4 c0m42 = c30604EVu.A02;
                            if (c0m42 != null) {
                                c0m42.get();
                                Context contextRequireContext2 = c30604EVu.requireContext();
                                MigColorScheme migColorScheme2 = c30604EVu.A0A;
                                if (migColorScheme2 != null) {
                                    c37893HzjA03 = C93784aG.A03(contextRequireContext2, migColorScheme2);
                                    c37893HzjA03.A0B(strA112);
                                    c37893HzjA03.A0A(strA0k2);
                                    c37893HzjA03.A07(null, AbstractC93744aC.A05(c30604EVu).getString(2132022330));
                                    c37893HzjA03.A00().show();
                                    return;
                                }
                                C24750yX.A0O(str3);
                                throw C0RU.createAndThrow();
                            }
                            C24750yX.A0O("alertDialogBuilder");
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0O(str4);
                        throw C0RU.createAndThrow();
                    }
                    return;
                }
                return;
            case 1:
                EW3 ew3 = (EW3) this.A00;
                C34554GbR c34554GbR = ew3.A03;
                if (c34554GbR != null) {
                    ChannelMember channelMember2 = (ChannelMember) c34554GbR.A0D.get(str2);
                    if (channelMember2 != null) {
                        str3 = "colorScheme";
                        str4 = "alertDialogBuilder";
                        if (!channelMember2.A02) {
                            String strA113 = AbstractC22359AkK.A11(AbstractC93744aC.A05(ew3), str, 2132022345);
                            if (C2TH.A04(ew3.A05)) {
                                strA113 = AbstractC93744aC.A05(ew3).getString(2132031183);
                            }
                            if (ew3.A07 != null) {
                                Context contextRequireContext3 = ew3.requireContext();
                                MigColorScheme migColorScheme3 = ew3.A08;
                                if (migColorScheme3 != null) {
                                    c37893HzjA03 = C93784aG.A03(contextRequireContext3, migColorScheme3);
                                    c37893HzjA03.A0B(strA113);
                                    strA0k = AbstractC93744aC.A05(ew3).getString(2132022344);
                                    c37893HzjA03.A0A(strA0k);
                                    c37893HzjA03.A07(null, AbstractC93744aC.A05(ew3).getString(2132022330));
                                    c37893HzjA03.A00().show();
                                    return;
                                }
                            }
                            C24750yX.A0O(str4);
                            throw C0RU.createAndThrow();
                        }
                        if (channelMember2.A03) {
                            String strA114 = AbstractC22359AkK.A11(AbstractC93744aC.A05(ew3), str, 2132022329);
                            strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(ew3), 2132022328);
                            if (C2TH.A04(ew3.A05)) {
                                strA114 = AbstractC93744aC.A05(ew3).getString(2132031183);
                                strA0k = AbstractC93744aC.A0l(AbstractC93744aC.A05(ew3), str, 2132031182);
                            }
                            if (ew3.A07 != null) {
                                Context contextRequireContext4 = ew3.requireContext();
                                MigColorScheme migColorScheme4 = ew3.A08;
                                if (migColorScheme4 != null) {
                                    c37893HzjA03 = C93784aG.A03(contextRequireContext4, migColorScheme4);
                                    c37893HzjA03.A0B(strA114);
                                    c37893HzjA03.A0A(strA0k);
                                    c37893HzjA03.A07(null, AbstractC93744aC.A05(ew3).getString(2132022330));
                                    c37893HzjA03.A00().show();
                                    return;
                                }
                            }
                            C24750yX.A0O(str4);
                            throw C0RU.createAndThrow();
                        }
                        return;
                    }
                    return;
                }
                str3 = "viewModelController";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 2:
                return;
            case 3:
                int iIntValue = num.intValue();
                if (iIntValue == 2) {
                    F2j f2j = (F2j) this.A00;
                    ge4 = (GE4) f2j.A0M.get();
                    contextA05 = ECG.A05(f2j, f2j.A00);
                    ge4.A02(contextA05, str);
                    return;
                }
                F2j f2j2 = (F2j) this.A00;
                if (iIntValue == 0) {
                    ge42 = (GE4) f2j2.A0M.get();
                    contextA052 = ECG.A05(f2j2, f2j2.A00);
                    ge42.A04(contextA052, str);
                    return;
                }
                Context context = f2j2.getContext();
                if (context != null) {
                    C125865w9 c125865w9 = (C125865w9) AbstractC22356AkH.A0l(f2j2, 49309);
                    GD1 gd1A00 = GRP.A00(context);
                    gd1A00.A05 = C18O.A0f(context, str, 2132017973);
                    gd1A00.A04 = C18O.A0f(context, str, 2132017972);
                    gd1A00.A00 = f2j2.A0B.Ajy();
                    GRP.A01(gd1A00, c125865w9);
                }
                if (f2j2.A00 != null) {
                    f2j2.A0N.get();
                    C34447GSv c34447GSv = new C34447GSv(f2j2.A00, f2j2.requireContext());
                    f2j2.A0A = c34447GSv;
                    Preconditions.checkNotNull(f2j2.A00);
                    String strA0g = C18O.A0g(f2j2.A06.A0O);
                    C24750yX.A0G(str2, 3);
                    C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv.A01), "mci_group_nonaddable_member_tapped"), 86);
                    if (C0JZ.A00(c56332fOA0I)) {
                        c56332fOA0I.A0C("entry_point", "OMNI_PICKER");
                        c56332fOA0I.A0B("other_user_id", C18O.A0c(str2));
                        c56332fOA0I.A0C(Property.SYMBOL_Z_ORDER_SOURCE, "GROUP_THREAD");
                        c56332fOA0I.A0B("thread_id", C18O.A0c(strA0g));
                        c56332fOA0I.Beo();
                        return;
                    }
                    return;
                }
                return;
            default:
                int iIntValue2 = num.intValue();
                if (iIntValue2 == 2) {
                    F2m f2m = (F2m) this.A00;
                    ge4 = (GE4) f2m.A0v.get();
                    contextA05 = f2m.A05;
                    ge4.A02(contextA05, str);
                    return;
                }
                F2m f2m2 = (F2m) this.A00;
                ge42 = (GE4) f2m2.A0v.get();
                contextA052 = f2m2.A05;
                if (iIntValue2 == 1) {
                    ge42.A00(contextA052);
                    return;
                }
                ge42.A04(contextA052, str);
                return;
        }
    }

    @Override // p000X.InterfaceC36398HQy
    public void C7F(String str, boolean z) {
        switch (this.f1895$t) {
            case 3:
                F2j f2j = (F2j) this.A00;
                Context contextRequireContext = f2j.requireContext();
                GE4 ge4 = (GE4) f2j.A0M.get();
                if (!z) {
                    ge4.A01(contextRequireContext);
                    break;
                } else {
                    ge4.A03(contextRequireContext, str);
                    break;
                }
            case 4:
                F2m f2m = (F2m) this.A00;
                GE4 ge42 = (GE4) f2m.A0v.get();
                Context context = f2m.A05;
                if (!z) {
                    ge42.A01(context);
                    break;
                } else {
                    ge42.A03(context, str);
                    break;
                }
        }
    }

    @Override // p000X.InterfaceC36398HQy
    public void CAb(PlatformSearchUserData platformSearchUserData, RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, InterfaceC36423HSd interfaceC36423HSd, int i, int i2) {
        if (4 - this.f1895$t == 0) {
            F2m f2m = (F2m) this.A00;
            C2BJ c2bj = f2m.A0F;
            String str = platformSearchUserData.A05;
            c2bj.A06(rankingLoggingItem, null, dataSourceIdentifier, C51b.A0U, interfaceC36423HSd, Integer.valueOf(i), Integer.valueOf(i2), null, str, F2m.A06(f2m), null, null, true);
            UserKey userKeyA0a = C18N.A0a(str);
            ((C51S) f2m.A11.get()).A07(new Gm6(f2m, userKeyA0a), userKeyA0a);
        }
    }

    @Override // p000X.InterfaceC36398HQy
    public void CAc(RankingLoggingItem rankingLoggingItem, ThreadSummary threadSummary, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, int i, int i2) {
        String strValueOf;
        String str;
        switch (this.f1895$t) {
            case 0:
                C24750yX.A0G(threadSummary, 0);
                C30604EVu c30604EVu = (C30604EVu) this.A00;
                int i3 = C30604EVu.A0e;
                C34558GbV c34558GbV = c30604EVu.A05;
                str = "viewDataModel";
                if (c34558GbV != null) {
                    if (c34558GbV.A0p) {
                        c34558GbV.A0C(threadSummary);
                        C30604EVu.A0C(c30604EVu);
                        return;
                    }
                    InterfaceC875145m interfaceC875145m = c30604EVu.A01;
                    if (interfaceC875145m == null) {
                        return;
                    }
                    GJP gjp = C30604EVu.A0d;
                    Context contextRequireContext = c30604EVu.requireContext();
                    C34558GbV c34558GbV2 = c30604EVu.A05;
                    if (c34558GbV2 != null) {
                        String strA07 = c34558GbV2.A07();
                        C34558GbV c34558GbV3 = c30604EVu.A05;
                        if (c34558GbV3 != null) {
                            ThreadKey threadKey = c34558GbV3.A0O;
                            String str2 = c34558GbV3.A0b;
                            CLR clrA05 = c34558GbV3.A05();
                            String str3 = threadSummary.A1s;
                            if (str3 == null) {
                                str3 = "";
                            }
                            int i4 = CommunityMemberListSource.A0A.value;
                            C34558GbV c34558GbV4 = c30604EVu.A05;
                            if (c34558GbV4 != null) {
                                String str4 = c34558GbV4.A0f;
                                String strValueOf2 = String.valueOf(c34558GbV4.A02);
                                FbUserSession fbUserSession = c30604EVu.A00;
                                if (fbUserSession != null) {
                                    gjp.A01(contextRequireContext, fbUserSession, interfaceC875145m, clrA05, threadKey, AbstractC165617oR.A0j(threadSummary.A0i), strA07, str2, str3, str4, strValueOf2, c34558GbV4.A0g, i4, false);
                                    return;
                                }
                                str = "fbUserSession";
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                C24750yX.A0G(threadSummary, 0);
                EW3 ew3 = (EW3) this.A00;
                if (ew3.A0E) {
                    Integer num = ew3.A09;
                    str = "searchSurfaceType";
                    if (num != null) {
                        if (num != C0RG.A00 && num != C0RG.A0N && num != C0RG.A0j && num != C0RG.A0Y && num != C0RG.A0u) {
                            return;
                        }
                        InterfaceC875145m interfaceC875145m2 = ew3.A01;
                        str = "contentViewManager";
                        if (interfaceC875145m2 != null) {
                            if (!interfaceC875145m2.Baj()) {
                                return;
                            }
                            EW3.A03(ew3);
                            C0X0 c0x0BH4 = ew3.requireActivity().BH4();
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putParcelable("realtime_selected_group_thread", threadSummary);
                            c0x0BH4.A1P("realtime_request_key", bundleA0G);
                            InterfaceC875145m interfaceC875145m3 = ew3.A01;
                            if (interfaceC875145m3 != null) {
                                String str5 = ew3.mTag;
                                if (str5 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                interfaceC875145m3.Coh(str5);
                                return;
                            }
                        }
                    }
                } else {
                    GJP gjp2 = C30604EVu.A0d;
                    Context contextRequireContext2 = ew3.requireContext();
                    String str6 = ew3.A0D;
                    if (str6 == null) {
                        str = "sessionId";
                    } else {
                        InterfaceC875145m interfaceC875145m4 = ew3.A01;
                        if (interfaceC875145m4 == null) {
                            str = "contentViewManager";
                        } else {
                            ThreadKey threadKey2 = ew3.A04;
                            if (threadKey2 == null) {
                                str = "threadKey";
                            } else {
                                String str7 = ew3.A0B;
                                if (str7 == null) {
                                    str = "groupId";
                                } else {
                                    CLR clr = CLR.A07;
                                    String str8 = threadSummary.A1s;
                                    if (str8 == null) {
                                        str8 = "";
                                    }
                                    int i5 = CommunityMemberListSource.A0A.value;
                                    String strValueOf3 = String.valueOf(ew3.A0A);
                                    FbUserSession fbUserSession2 = ew3.A00;
                                    if (fbUserSession2 != null) {
                                        gjp2.A01(contextRequireContext2, fbUserSession2, interfaceC875145m4, clr, threadKey2, AbstractC165617oR.A0j(threadSummary.A0i), str6, str7, str8, "", strValueOf3, "", i5, false);
                                        return;
                                    }
                                    str = "fbUserSession";
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
            case 3:
            default:
                return;
            case 4:
                dataSourceIdentifier.BJC();
                F2m f2m = (F2m) this.A00;
                C2BJ c2bj = f2m.A0F;
                ThreadKey threadKey3 = threadSummary.A0i;
                if (threadKey3 == null) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(threadKey3.A12() ? threadKey3.A02 : threadKey3.A0w());
                }
                Integer numValueOf = Integer.valueOf(i);
                Integer numValueOf2 = Integer.valueOf(i2);
                String strA06 = F2m.A06(f2m);
                ECF.A0f(f2m.A0D).A04(threadSummary);
                c2bj.A06(rankingLoggingItem, null, dataSourceIdentifier, c51b, interfaceC36423HSd, numValueOf, numValueOf2, null, strValueOf, strA06, null, null, true);
                F2m.A0P(f2m, f2m.A0F.A00);
                F2m.A0D(threadKey3, f2m, f2m.A0M.A05(threadSummary), ECF.A0f(f2m.A0D).A04(threadSummary), true);
                f2m.A1b(threadKey3, false);
                return;
        }
    }

    @Override // p000X.InterfaceC36398HQy
    public void CAd(RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, User user, int i, int i2, int i3) {
        switch (this.f1895$t) {
            case 0:
                C30604EVu.A0F((C30604EVu) this.A00, interfaceC36423HSd, user, i3, i2);
                break;
            case 1:
                EW3.A06((EW3) this.A00, interfaceC36423HSd, user, i3, i2);
                break;
            case 2:
                C30600EVo.A03((C30600EVo) this.A00, user);
                break;
            case 3:
                BuE(rankingLoggingItem, dataSourceIdentifier, c51b, interfaceC36423HSd, user, i, i2, i3);
                break;
            default:
                F2m f2m = (F2m) this.A00;
                f2m.A0f = false;
                C0M4 c0m4 = f2m.A0t;
                String str = ((User) c0m4.get()).A17;
                String str2 = user.A17;
                if (!str.equals(str2)) {
                    if (user.A0C() && !C2BO.A01(user)) {
                        ArrayList arrayList = f2m.A1A;
                        F2m.A09(rankingLoggingItem, f2m, dataSourceIdentifier, interfaceC36423HSd, user, i2, i3, arrayList.isEmpty());
                        if (!arrayList.isEmpty()) {
                            G8K g8k = (G8K) AbstractC272018e.A05(99681);
                            Preconditions.checkNotNull(f2m.A06);
                            g8k.A00(f2m.A05, ECF.A0v(f2m.A0q), user);
                            break;
                        } else {
                            F2m.A0L(f2m, user, true, true, false);
                            break;
                        }
                    } else if (user.A0B() && !f2m.A0L.A0Y) {
                        F2m.A09(rankingLoggingItem, f2m, dataSourceIdentifier, interfaceC36423HSd, user, i2, i3, f2m.A1A.isEmpty());
                        F2m.A0B(ThreadKey.A0K(Long.parseLong(str2), Long.parseLong(((User) c0m4.get()).A17)), f2m, user, false, true, false);
                        break;
                    } else {
                        F2m.A09(rankingLoggingItem, f2m, dataSourceIdentifier, interfaceC36423HSd, user, i2, i3, false);
                        F2m.A0J(f2m, user);
                        break;
                    }
                } else {
                    F2m.A09(rankingLoggingItem, f2m, dataSourceIdentifier, interfaceC36423HSd, user, i2, i3, true);
                    f2m.A0f = true;
                    F2m.A0L(f2m, (User) c0m4.get(), false, true, true);
                    break;
                }
                break;
        }
    }
}
