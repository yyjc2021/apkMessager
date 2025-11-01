package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EMf */
/* loaded from: classes7.dex */
public final class C30417EMf {
    public static final C1CQ[] A06 = {C1CQ.CAN_REQUEST, C1CQ.OUTGOING_REQUEST};
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final EMC A04;
    public final MigColorScheme A05;

    public C30417EMf(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = ECG.A0H();
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 49244);
        this.A05 = AbstractC93754aD.A0Y(context);
        ECG.A19(164115);
        this.A04 = new EMC(fbUserSession, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00d7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A00(InterfaceC36423HSd interfaceC36423HSd, C30417EMf c30417EMf, E88 e88, ImmutableList immutableList, int i) {
        EMC emc;
        EFT eft;
        AnonymousClass573 anonymousClass573A05;
        InterfaceC162287iU interfaceC162287iUA09;
        C22777ArU c22777ArU;
        EFJ efjA00;
        int i2;
        C1083956z c1083956zA00;
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = immutableList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C30246EEu c30246EEu = (C30246EEu) immutableList.get(i3);
            C22776ArT c22776ArT = new C22776ArT(e88, c30246EEu, i3, i);
            Context context = c30417EMf.A00;
            EFC efc = (EFC) C273318u.A05(context, 98615);
            User user = c30246EEu.A0C;
            if (user != null) {
                EMC emc2 = c30417EMf.A04;
                C51b c51b = c30246EEu.A08;
                C24750yX.A0B(c51b);
                DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
                C24750yX.A0B(dataSourceIdentifier);
                int i4 = i3 / i;
                RankingLoggingItem rankingLoggingItem = c30246EEu.A03;
                AbstractC272018e.A05(66955);
                if (C18N.A1X(C1CO.A0A(c30417EMf.A01), 36313403027102869L)) {
                    EFI efi = (EFI) AbstractC272018e.A05(99236);
                    UserKey userKey = user.A0n;
                    C24750yX.A0C(userKey);
                    efjA00 = efi.A00(userKey);
                } else {
                    efjA00 = null;
                }
                boolean zA05 = ((C1072752b) C273418w.A0D(c30417EMf.A03)).A05(ImmutableList.m411of((Object) user));
                String str = user.A17;
                ImmutableList immutableListA0y = AbstractC93734aB.A0y(str);
                boolean zA1S = AnonymousClass001.A1S(c30246EEu.A08(efc));
                C24750yX.A0C(str);
                C1CQ c1cq = user.A0e;
                if (c1cq == null) {
                    i2 = 5;
                    EFT eft2 = new EFT(efjA00, rankingLoggingItem, dataSourceIdentifier, c51b, interfaceC36423HSd, immutableListA0y, Integer.valueOf(i2), null, str, null, i4, i3, 0, zA05, zA1S);
                    c1083956zA00 = AbstractC1083856y.A00(user.A0a.A03());
                    if (c1083956zA00 == null) {
                        InterfaceC78183kB interfaceC78183kBA07 = EMC.A07(emc2, user, C0RG.A00);
                        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
                        C24750yX.A0D(c53292Zf);
                        c22777ArU = new C22777ArU(c1083956zA00, EMC.A05(emc2, c53292Zf, interfaceC78183kBA07), c22776ArT, eft2, emc2.A0H);
                        builder.add((Object) c22777ArU);
                    }
                } else {
                    int iOrdinal = c1cq.ordinal();
                    if (iOrdinal != 1) {
                        i2 = 2;
                        if (iOrdinal == 2) {
                            i2 = 1;
                        } else if (iOrdinal != 3) {
                            i2 = 4;
                            if (iOrdinal == 4) {
                                i2 = 3;
                            } else if (iOrdinal != 5) {
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                    EFT eft22 = new EFT(efjA00, rankingLoggingItem, dataSourceIdentifier, c51b, interfaceC36423HSd, immutableListA0y, Integer.valueOf(i2), null, str, null, i4, i3, 0, zA05, zA1S);
                    c1083956zA00 = AbstractC1083856y.A00(user.A0a.A03());
                    if (c1083956zA00 == null) {
                    }
                }
            } else {
                ThreadSummary threadSummary = c30246EEu.A04;
                if (threadSummary != null) {
                    emc = c30417EMf.A04;
                    C51b c51b2 = c30246EEu.A08;
                    C24750yX.A0B(c51b2);
                    DataSourceIdentifier dataSourceIdentifier2 = c30246EEu.A07;
                    C24750yX.A0B(dataSourceIdentifier2);
                    int i5 = i3 / i;
                    RankingLoggingItem rankingLoggingItem2 = c30246EEu.A03;
                    C0M4 c0m4 = c30417EMf.A03.A00;
                    boolean zA04 = ((C1072752b) c0m4.get()).A04(threadSummary);
                    ImmutableList immutableListA00 = C1072752b.A00((C1072752b) c0m4.get(), threadSummary, true);
                    C24750yX.A0C(immutableListA00);
                    String strA0x = AbstractC22353AkE.A0x(threadSummary.A0i);
                    ThreadKey threadKey = threadSummary.A0g;
                    Long lA0j = threadKey != null ? AbstractC165617oR.A0j(threadKey) : null;
                    C24750yX.A0G(strA0x, 0);
                    eft = new EFT(null, rankingLoggingItem2, dataSourceIdentifier2, c51b2, interfaceC36423HSd, immutableListA00, null, lA0j, strA0x, null, i5, i3, 0, zA04, false);
                    C53292Zf c53292Zf2 = AbstractC53282Ze.A0A;
                    C24750yX.A0D(c53292Zf2);
                    anonymousClass573A05 = EMC.A05(emc, c53292Zf2, EMC.A03(threadSummary, emc));
                    interfaceC162287iUA09 = emc.A0B(threadSummary);
                } else {
                    PlatformSearchUserData platformSearchUserData = c30246EEu.A02;
                    if (platformSearchUserData != null) {
                        emc = c30417EMf.A04;
                        C1CP c1cpA0g = AbstractC22352AkD.A0g();
                        String str2 = platformSearchUserData.A05;
                        c1cpA0g.A04(str2);
                        c1cpA0g.A0v = ((PlatformSearchData) platformSearchUserData).A01.displayName;
                        c1cpA0g.A0h = ((PlatformSearchData) platformSearchUserData).A02;
                        c1cpA0g.A0P = C1CR.A08;
                        c1cpA0g.A1s = platformSearchUserData.A07;
                        User userA11 = ECF.A11(c1cpA0g);
                        C51b c51b3 = c30246EEu.A08;
                        C24750yX.A0B(c51b3);
                        DataSourceIdentifier dataSourceIdentifier3 = c30246EEu.A07;
                        C24750yX.A0B(dataSourceIdentifier3);
                        RankingLoggingItem rankingLoggingItem3 = c30246EEu.A03;
                        ImmutableList immutableListA0y2 = AbstractC93734aB.A0y(str2);
                        boolean zA1S2 = AnonymousClass001.A1S(c30246EEu.A08(efc));
                        C24750yX.A0G(str2, 0);
                        eft = new EFT(null, rankingLoggingItem3, dataSourceIdentifier3, c51b3, interfaceC36423HSd, immutableListA0y2, null, null, str2, null, i3 / i, i3, 0, false, zA1S2);
                        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
                        if (userA11.A0D()) {
                            EMC.A08(emc);
                            if (C18N.A1X(C1CO.A03(), 72342522168419165L) && ((C46M) C273418w.A0D(emc.A0B)).BcN(userA11.A0n)) {
                                EMC.A08(emc);
                                if (!C18N.A1X(C1CO.A03(), 72342522168353628L)) {
                                }
                            } else if (userA11.A1w) {
                                enumC51172Oe = EnumC51172Oe.A01;
                                C273418w.A0G(emc.A06);
                                C8VF.A00(emc.A03, C0RG.A00, userA11.A17);
                            }
                        }
                        InterfaceC78183kB interfaceC78183kBA0S = ((C36571hz) C273418w.A0D(emc.A0F)).A0S(userA11, enumC51172Oe);
                        C53292Zf c53292Zf3 = AbstractC53282Ze.A0A;
                        C24750yX.A0D(c53292Zf3);
                        anonymousClass573A05 = EMC.A05(emc, c53292Zf3, interfaceC78183kBA0S);
                        interfaceC162287iUA09 = emc.A09(context, userA11);
                    } else if (c30246EEu.A0A == null && c30246EEu.A09 == null && c30246EEu.A00 == null) {
                        C32998Fgy c32998Fgy = c30246EEu.A0B;
                        if (c32998Fgy != null) {
                            EMC emc3 = c30417EMf.A04;
                            String str3 = c32998Fgy.A01;
                            List listA0w = C18O.A0w(String.valueOf(str3), "/", 0);
                            String strA0w = listA0w.size() > 2 ? C18N.A0w(listA0w, 2) : "";
                            C51b c51b4 = c30246EEu.A08;
                            C24750yX.A0B(c51b4);
                            DataSourceIdentifier dataSourceIdentifier4 = c30246EEu.A07;
                            C24750yX.A0B(dataSourceIdentifier4);
                            RankingLoggingItem rankingLoggingItem4 = c30246EEu.A03;
                            ImmutableList immutableListA0c = C18N.A0c();
                            String.valueOf(str3);
                            C24750yX.A0G(strA0w, 0);
                            C22777ArU c22777ArUA0D = emc3.A0D(c22776ArT, c32998Fgy, new EFT(null, rankingLoggingItem4, dataSourceIdentifier4, c51b4, interfaceC36423HSd, immutableListA0c, null, null, strA0w, null, i3 / i, i3, 0, false, false));
                            if (c22777ArUA0D != null) {
                                builder.add((Object) c22777ArUA0D);
                            }
                        } else if (c30246EEu.A05 == null && c30246EEu.A06 == null) {
                            throw ECG.A0l();
                        }
                    }
                }
                c22777ArU = new C22777ArU(interfaceC162287iUA09, anonymousClass573A05, c22776ArT, eft, emc.A0H);
                builder.add((Object) c22777ArU);
            }
        }
        return C1C4.A01(builder);
    }

    public final C59I A01(C44811xz c44811xz, InterfaceC36423HSd interfaceC36423HSd, E88 e88, ImmutableList immutableList) {
        C18P.A1I(interfaceC36423HSd, immutableList);
        long jHashCode = immutableList.hashCode() + 31;
        ImmutableList immutableListA00 = A00(interfaceC36423HSd, this, e88, immutableList, 3);
        C59I c59i = new C59I();
        c59i.A01 = jHashCode;
        c59i.A03 = immutableListA00;
        c59i.A02 = c44811xz;
        c59i.A00 = immutableListA00.size();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59i;
    }

    public final EMK A02() {
        EMK emk = (EMK) AbstractC272018e.A05(81997);
        emk.A04 = this.A05;
        return emk;
    }
}
