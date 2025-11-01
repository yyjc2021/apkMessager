package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.constants.FreeFormDataSourceIdentifier;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.GrE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35390GrE implements InterfaceC36381HQg {
    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC36422HSc A00(DataSourceIdentifier dataSourceIdentifier) {
        EnumC32537FOn enumC32537FOn;
        if (!(dataSourceIdentifier instanceof FreeFormDataSourceIdentifier)) {
            if (dataSourceIdentifier instanceof ClientDataSourceIdentifier) {
                ClientDataSourceIdentifier clientDataSourceIdentifier = (ClientDataSourceIdentifier) dataSourceIdentifier;
                AbstractC33290Fn6 abstractC33290Fn6 = AbstractC33290Fn6.$redex_init_class;
                switch (clientDataSourceIdentifier.ordinal()) {
                    case 2:
                    case 7:
                    case 29:
                        enumC32537FOn = EnumC32537FOn.A0B;
                        break;
                    case 4:
                    case 8:
                    case 30:
                        enumC32537FOn = EnumC32537FOn.A0E;
                        break;
                    case 10:
                    case 12:
                        enumC32537FOn = EnumC32537FOn.A03;
                        break;
                    case 15:
                        enumC32537FOn = EnumC32537FOn.A04;
                        break;
                    case 20:
                        enumC32537FOn = EnumC32537FOn.A02;
                        break;
                    case 21:
                        enumC32537FOn = EnumC32537FOn.A0S;
                        break;
                    case 22:
                        enumC32537FOn = EnumC32537FOn.A07;
                        break;
                    case 23:
                        enumC32537FOn = EnumC32537FOn.A08;
                        break;
                    case 24:
                        enumC32537FOn = EnumC32537FOn.A0F;
                        break;
                    case 25:
                        enumC32537FOn = EnumC32537FOn.A0Q;
                        break;
                    case 26:
                        enumC32537FOn = EnumC32537FOn.A0K;
                        break;
                    case 31:
                        enumC32537FOn = EnumC32537FOn.A0J;
                        break;
                    case 32:
                        enumC32537FOn = EnumC32537FOn.A0R;
                        break;
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                        enumC32537FOn = EnumC32537FOn.A0V;
                        break;
                    case 57:
                        enumC32537FOn = EnumC32537FOn.A0G;
                        break;
                    case 58:
                        enumC32537FOn = EnumC32537FOn.A0I;
                        break;
                    default:
                        C18960nH.A0N("ClientSearchSectionType", "Unknown data source identifier: %s", clientDataSourceIdentifier._loggingName);
                        enumC32537FOn = EnumC32537FOn.A0U;
                        break;
                }
            } else {
                C18960nH.A0E("ClientSearchSectionType", "Null data source identifier!");
                enumC32537FOn = EnumC32537FOn.A0U;
            }
        } else {
            String str = ((FreeFormDataSourceIdentifier) dataSourceIdentifier).A00;
            C24750yX.A0G(str, 0);
            C35297Gpf c35297Gpf = new C35297Gpf();
            c35297Gpf.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            enumC32537FOn = c35297Gpf;
        }
        return enumC32537FOn;
    }

    public static final InterfaceC36423HSd A01(InterfaceC36422HSc interfaceC36422HSc) {
        InterfaceC36423HSd elv;
        if (!(interfaceC36422HSc instanceof C35297Gpf)) {
            if (interfaceC36422HSc instanceof EnumC32537FOn) {
                switch (((EnumC32537FOn) interfaceC36422HSc).ordinal()) {
                    case 0:
                        elv = EL0.A0o;
                        break;
                    case 1:
                        elv = EL0.A0w;
                        break;
                    case 2:
                        elv = EL0.A0q;
                        break;
                    case 3:
                        elv = EL0.A0r;
                        break;
                    case 4:
                        elv = EL0.A0m;
                        break;
                    case 5:
                        elv = EL0.A0U;
                        break;
                    case 6:
                        elv = EL0.A0J;
                        break;
                    case 7:
                    case 9:
                    case 12:
                    case 14:
                    case 16:
                    default:
                        C18960nH.A0N("RankSectionIdentifier", "Unknown section type: %s", interfaceC36422HSc);
                        elv = EL0.A11;
                        break;
                    case 8:
                        elv = EL0.A0L;
                        break;
                    case 10:
                        elv = EL0.A0M;
                        break;
                    case 11:
                        elv = EL0.A0s;
                        break;
                    case 13:
                        elv = EL0.A0u;
                        break;
                    case 15:
                        elv = EL0.A0v;
                        break;
                    case 17:
                        elv = EL0.A0P;
                        break;
                    case 18:
                        elv = EL0.A0x;
                        break;
                    case 19:
                        elv = EL0.A0R;
                        break;
                    case 20:
                        elv = EL0.A0G;
                        break;
                    case 21:
                    case 24:
                        elv = EL0.A0X;
                        break;
                    case 22:
                        elv = EL0.A0j;
                        break;
                    case 23:
                        elv = EL0.A0c;
                        break;
                    case 25:
                        elv = EL0.A0a;
                        break;
                    case 26:
                        elv = EL0.A0F;
                        break;
                }
            } else {
                C18960nH.A0E("RankSectionIdentifier", "Null section type!");
                elv = EL0.A11;
            }
        } else {
            String str = ((C35297Gpf) interfaceC36422HSc).A00;
            C24750yX.A0G(str, 0);
            elv = new ELV(str);
        }
        return elv;
    }

    @Override // p000X.InterfaceC36381HQg
    public /* bridge */ /* synthetic */ Object DKo(G3Q g3q, Object obj) {
        String str = g3q.A03;
        InterfaceC36423HSd interfaceC36423HSd = g3q.A00;
        C24750yX.A0G(str, 1);
        return new F2r(interfaceC36423HSd, str);
    }

    @Override // p000X.InterfaceC36381HQg
    public /* bridge */ /* synthetic */ Object DKu(C30246EEu c30246EEu, Object obj) {
        FSz f2q;
        InterfaceC36423HSd interfaceC36423HSd = (InterfaceC36423HSd) obj;
        if (interfaceC36423HSd == null) {
            interfaceC36423HSd = EL0.A11;
        }
        User user = c30246EEu.A0C;
        if (user != null) {
            C51b c51b = c30246EEu.A08;
            C24750yX.A0B(c51b);
            DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
            C24750yX.A0B(dataSourceIdentifier);
            f2q = new F2s(c30246EEu.A03, dataSourceIdentifier, c51b, interfaceC36423HSd, user);
        } else {
            ThreadSummary threadSummary = c30246EEu.A04;
            if (threadSummary != null) {
                C51b c51b2 = c30246EEu.A08;
                C24750yX.A0B(c51b2);
                EnumEntries enumEntries = EL0.A01;
                DataSourceIdentifier dataSourceIdentifier2 = c30246EEu.A07;
                InterfaceC36423HSd interfaceC36423HSdA01 = A01(A00(dataSourceIdentifier2));
                C24750yX.A0B(dataSourceIdentifier2);
                f2q = new F2q(c30246EEu.A03, threadSummary, dataSourceIdentifier2, c51b2, interfaceC36423HSdA01);
            } else {
                PlatformSearchUserData platformSearchUserData = c30246EEu.A02;
                if (platformSearchUserData == null) {
                    if (c30246EEu.A0A == null && c30246EEu.A09 == null && c30246EEu.A00 == null && c30246EEu.A05 == null && c30246EEu.A06 == null) {
                        throw ECG.A0l();
                    }
                    return null;
                }
                C51b c51b3 = c30246EEu.A08;
                C24750yX.A0B(c51b3);
                EnumEntries enumEntries2 = EL0.A01;
                DataSourceIdentifier dataSourceIdentifier3 = c30246EEu.A07;
                InterfaceC36423HSd interfaceC36423HSdA012 = A01(A00(dataSourceIdentifier3));
                C24750yX.A0B(dataSourceIdentifier3);
                RankingLoggingItem rankingLoggingItem = c30246EEu.A03;
                C24750yX.A0G(interfaceC36423HSdA012, 3);
                F2p f2p = new F2p();
                f2p.A00 = platformSearchUserData;
                f2p.A03 = c51b3;
                f2p.A04 = interfaceC36423HSdA012;
                f2p.A02 = dataSourceIdentifier3;
                f2p.A01 = rankingLoggingItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                f2q = f2p;
            }
        }
        f2q.A00 = c30246EEu.A01;
        return f2q;
    }

    @Override // p000X.InterfaceC36381HQg
    public /* bridge */ /* synthetic */ Object DL4(Integer num) {
        F2o f2o = new F2o();
        f2o.A00 = num == C0RG.A01 ? EL0.A0G : EL0.A11;
        return f2o;
    }

    @Override // p000X.InterfaceC36381HQg
    public /* bridge */ /* synthetic */ Object DL8() {
        return null;
    }
}
