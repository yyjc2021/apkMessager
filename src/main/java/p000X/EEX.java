package p000X;

import androidx.media3.common.util.Util;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadKeyByParticipantsParams;
import com.facebook.user.model.User;
import com.facebook.user.model.UserIdentifier;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class EEX implements Predicate {

    /* renamed from: $t */
    public final int f1633$t;
    public final Object A00;

    public EEX(Object obj, int i) {
        this.f1633$t = i;
        this.A00 = obj;
    }

    public static ImmutableList A00(Collection collection, Function1 function1, int i) {
        return ImmutableList.copyOf((Collection) AbstractC1072852c.A00(new EEX(function1, i), collection));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:358:0x0075. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:366:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:613:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:624:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:648:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:651:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:655:? A[RETURN, SYNTHETIC] */
    @Override // com.google.common.base.Predicate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        boolean zApply;
        boolean zA00;
        User user;
        boolean zContains;
        C30246EEu c30246EEu;
        C30424EMn c30424EMn;
        EEv eEv;
        C35393GrH c35393GrH;
        InterfaceC88884Cl interfaceC88884Cl;
        String str;
        Object objA08;
        Boolean bool;
        InterfaceC88884Cl interfaceC88884Cl2;
        boolean z;
        boolean z2;
        QS2 qs2;
        QS2 qs22;
        String strA00;
        boolean zEquals;
        UserIdentifier userIdentifier;
        FFw fFw;
        switch (this.f1633$t) {
            case 0:
                C6LD c6ld = (C6LD) this.A00;
                C132756Mc c132756Mc = (C132756Mc) obj;
                AbstractC40221pF abstractC40221pF = C6LD.A08;
                synchronized (c6ld.A05) {
                    if (!c6ld.A01.A0A || c6ld.A06 || c132756Mc.A06 <= 2) {
                        z = true;
                    } else {
                        String str2 = c132756Mc.A0b;
                        if (str2 != null) {
                            switch (str2.hashCode()) {
                                case -2123537834:
                                    strA00 = AbstractC93724aA.A00(972);
                                    zEquals = str2.equals(strA00);
                                    z2 = true;
                                    if (!zEquals) {
                                        z2 = false;
                                        break;
                                    }
                                    break;
                                case 187078296:
                                    strA00 = "audio/ac3";
                                    zEquals = str2.equals(strA00);
                                    z2 = true;
                                    if (!zEquals) {
                                    }
                                    break;
                                case 187078297:
                                    strA00 = "audio/ac4";
                                    zEquals = str2.equals(strA00);
                                    z2 = true;
                                    if (!zEquals) {
                                    }
                                    break;
                                case 1504578661:
                                    strA00 = "audio/eac3";
                                    zEquals = str2.equals(strA00);
                                    z2 = true;
                                    if (!zEquals) {
                                    }
                                    break;
                                default:
                                    z2 = false;
                                    break;
                            }
                            if ((!z2 || (Util.A00 >= 32 && (qs22 = c6ld.A02) != null && qs22.A05())) && (Util.A00 < 32 || (qs2 = c6ld.A02) == null || !qs2.A05() || !qs2.A03() || !qs2.A04() || !qs2.A06(c6ld.A00, c132756Mc))) {
                                z = false;
                            }
                        }
                    }
                }
                return z;
            case 1:
                InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) obj;
                if (!(interfaceC36419HRz instanceof EYC)) {
                    return true;
                }
                user = ((EYC) interfaceC36419HRz).A06;
                C24750yX.A0C(user);
                userIdentifier = user.A0l;
                fFw = (FFw) this.A00;
                if (userIdentifier != null && !fFw.A08(userIdentifier)) {
                    zContains = fFw.A07(userIdentifier);
                    if (zContains) {
                    }
                    return !z;
                }
                return !z;
            case 2:
                if (!(obj instanceof User)) {
                    return true;
                }
                user = (User) obj;
                userIdentifier = user.A0l;
                fFw = (FFw) this.A00;
                if (userIdentifier != null) {
                    zContains = fFw.A07(userIdentifier);
                    if (zContains) {
                    }
                    return !z;
                }
                return !z;
            case 3:
                Object obj2 = this.A00;
                EnumC38231l6 enumC38231l6 = ((C4LD) obj).A02;
                C3E6 c3e6 = C3E6.$redex_init_class;
                int iOrdinal = enumC38231l6.ordinal();
                return obj2 == (iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? EnumC32503FMv.A0J : EnumC32503FMv.A03 : EnumC32503FMv.A0D : EnumC32503FMv.A09 : EnumC32503FMv.A0C : EnumC32503FMv.A06);
            case 4:
            case 10:
            case 17:
            case 22:
            case 23:
            case 27:
            case 28:
            case 29:
            case 30:
            default:
                return AbstractC165627oS.A1Z(obj, (Function1) this.A00);
            case 5:
                c30246EEu = (C30246EEu) obj;
                if (c30246EEu == null) {
                    return false;
                }
                c30424EMn = ((C35334GqG) this.A00).A01;
                objA08 = c30246EEu.A08(c30424EMn);
                bool = (Boolean) objA08;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            case 6:
                eEv = (EEv) obj;
                if (eEv == null) {
                    return false;
                }
                c35393GrH = ((C35334GqG) this.A00).A02;
                objA08 = eEv.A03(c35393GrH);
                bool = (Boolean) objA08;
                if (bool != null) {
                }
                break;
            case 7:
                c30246EEu = (C30246EEu) obj;
                if (c30246EEu == null) {
                    return false;
                }
                c30424EMn = ((C35332GqE) this.A00).A01;
                objA08 = c30246EEu.A08(c30424EMn);
                bool = (Boolean) objA08;
                if (bool != null) {
                }
                break;
            case 8:
                MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity = (MessengerInternalPresenceDebugActivity) this.A00;
                if (messengerInternalPresenceDebugActivity.A0F.apply(obj)) {
                    return true;
                }
                zApply = messengerInternalPresenceDebugActivity.A0G.apply(obj);
                return zApply;
            case 9:
                return !AnonymousClass001.A0j((Map.Entry) obj).equals("montage_status_reply");
            case 11:
                InterfaceC36419HRz interfaceC36419HRz2 = (InterfaceC36419HRz) obj;
                C30601EVp c30601EVp = (C30601EVp) this.A00;
                ImmutableList immutableList = c30601EVp.A0F.A05;
                if (immutableList != null) {
                    zContains = immutableList.contains(c30601EVp.A0E.A00(interfaceC36419HRz2));
                    boolean z3 = zContains;
                    return !z3;
                }
                return !z3;
            case 12:
                InterfaceC36419HRz interfaceC36419HRz3 = (InterfaceC36419HRz) obj;
                C30601EVp c30601EVp2 = (C30601EVp) this.A00;
                if (!(interfaceC36419HRz3 instanceof EYC)) {
                    return interfaceC36419HRz3 instanceof C34806Gfd;
                }
                if (!((EYC) interfaceC36419HRz3).A06.A1h) {
                    return false;
                }
                ImmutableList immutableList2 = c30601EVp2.A0F.A05;
                if (immutableList2 == null) {
                    return true;
                }
                zA00 = immutableList2.contains(c30601EVp2.A0E.A00(interfaceC36419HRz3));
                return zA00;
            case 13:
                User user2 = (User) obj;
                GRi gRi = ((F2j) this.A00).A06;
                C24750yX.A0G(user2, 0);
                ArrayList arrayList = gRi.A0Z;
                Iterator itA0z = C18N.A0z(arrayList);
                while (itA0z.hasNext()) {
                    if (C24750yX.areEqual(((User) C18N.A0o(itA0z)).A17, user2.A17)) {
                        return false;
                    }
                }
                if (user2.A0B() && !arrayList.isEmpty() && gRi.A0U != C2B8.A0I) {
                    return true;
                }
                if (C18N.A1X(((C32678FVt) C273418w.A0D(gRi.A0A)).A01, 72341938053128121L) && !user2.A0A() && gRi.A02 >= gRi.A00) {
                    return true;
                }
                if (!((C34421dv) C273418w.A0D(gRi.A0I)).A02() || !gRi.A0d) {
                    return false;
                }
                ThreadSummary threadSummaryA00 = GRi.A00(gRi);
                Capabilities capabilities = threadSummaryA00 != null ? threadSummaryA00.A13 : null;
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(gRi.A0W, gRi.A0Z);
                Map map = gRi.A0a;
                if (!ECI.A0E().A02()) {
                    return false;
                }
                if (capabilities == null || capabilities.A00(274)) {
                    zA00 = AbstractC33489FqS.A00(user2, arrayListA0e, map);
                    if (zA00) {
                    }
                } else {
                    zApply = user2.A07;
                    if (zApply) {
                    }
                }
                break;
            case 14:
                User user3 = (User) obj;
                if (user3 == null) {
                    return false;
                }
                F2m f2m = (F2m) this.A00;
                ArrayList arrayList2 = f2m.A1A;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (ECG.A14(it).equals(user3.A17)) {
                        return false;
                    }
                }
                if (user3.A0B() && !arrayList2.isEmpty() && !f2m.A0L.A0Y) {
                    return true;
                }
                if (C18N.A1X(((C32678FVt) f2m.A09.get()).A01, 72341938052931511L) && !user3.A0A() && f2m.A03 >= f2m.A00) {
                    return true;
                }
                if (!((C34421dv) f2m.A0y.get()).A02() || !f2m.A0X) {
                    return false;
                }
                ArrayList arrayListA0v = AnonymousClass001.A0v(arrayList2);
                ThreadSummary threadSummary = f2m.A0H;
                if (threadSummary != null) {
                    ImmutableList immutableListA01 = C1072752b.A01(ECF.A0f(f2m.A0M.A03), threadSummary, false);
                    C24750yX.A0C(immutableListA01);
                    arrayListA0v.addAll(immutableListA01);
                }
                Map map2 = f2m.A0W;
                if (!ECI.A0E().A02()) {
                    return false;
                }
                zApply = !AbstractC33489FqS.A00(user3, arrayListA0v, map2);
                if (zApply) {
                }
                break;
            case 15:
                User user4 = (User) obj;
                if (user4 == null) {
                    return false;
                }
                C30607EVz c30607EVz = ((C34959GiC) this.A00).A00;
                C4GG it2 = c30607EVz.A0S.iterator();
                while (it2.hasNext()) {
                    if (ECG.A14(it2).equals(user4.A17)) {
                        return false;
                    }
                }
                if (user4.A0B() && !c30607EVz.A0S.isEmpty()) {
                    return true;
                }
                if (!C18N.A1X(((C32678FVt) c30607EVz.A09.get()).A01, 72341938052997048L) || c30607EVz.A0S.isEmpty()) {
                    return false;
                }
                int i = c30607EVz.A00;
                if (i != 0 || c30607EVz.A02 <= 0) {
                    return !user4.A0A() && c30607EVz.A02 >= i;
                }
                return true;
            case 16:
                C51802Rf c51802Rf = (C51802Rf) obj;
                if (c51802Rf == null || (interfaceC88884Cl = c51802Rf.A05) == null || !(interfaceC88884Cl instanceof C35000Gis)) {
                    return false;
                }
                str = ((C35000Gis) interfaceC88884Cl).A06;
                zA00 = AbstractC29281Ij.A0A(str);
                if (zA00) {
                }
                break;
            case 18:
                return ((Predicate) this.A00).apply(((G46) obj).A01);
            case 19:
                C4GG c4ggA0e = C18N.A0e((ImmutableCollection) this.A00);
                while (c4ggA0e.hasNext()) {
                    if (C24750yX.areEqual(((C34181GBe) c4ggA0e.next()).A0D, obj)) {
                        return false;
                    }
                }
                return true;
            case 20:
                C30231EEc c30231EEc = (C30231EEc) this.A00;
                C5EG c5egA00 = C30231EEc.A00((InterfaceC163557ke) obj, c30231EEc);
                if (c5egA00 != null) {
                    return c30231EEc.A00.A00.A02(c5egA00.Auf()) >= 0;
                }
                return false;
            case 21:
                return !((C35330GqC) this.A00).A01.equals(((EEv) obj).A03(C30249EEy.A00));
            case 24:
                C51802Rf c51802Rf2 = (C51802Rf) obj;
                if (c51802Rf2 == null || (interfaceC88884Cl2 = c51802Rf2.A05) == null || !(interfaceC88884Cl2 instanceof EFT)) {
                    return false;
                }
                str = ((EFT) interfaceC88884Cl2).A0C;
                zA00 = AbstractC29281Ij.A0A(str);
                if (zA00) {
                }
                break;
            case 25:
                ThreadSummary threadSummary2 = (ThreadSummary) obj;
                FetchThreadKeyByParticipantsParams fetchThreadKeyByParticipantsParams = (FetchThreadKeyByParticipantsParams) this.A00;
                if (!FetchThreadKeyByParticipantsParams.A00(threadSummary2, fetchThreadKeyByParticipantsParams)) {
                    return false;
                }
                HashSet hashSetA0x = AnonymousClass001.A0x();
                C4GG it3 = threadSummary2.A1B.iterator();
                while (it3.hasNext()) {
                    hashSetA0x.add(C2NN.A00(AbstractC93734aB.A0j(it3)));
                }
                return hashSetA0x.equals(fetchThreadKeyByParticipantsParams.A03);
            case 26:
                return FetchThreadKeyByParticipantsParams.A00((ThreadSummary) obj, (FetchThreadKeyByParticipantsParams) this.A00);
            case 31:
                c30246EEu = (C30246EEu) obj;
                if (c30246EEu == null) {
                    return false;
                }
                c30424EMn = ((C35336GqI) this.A00).A01;
                objA08 = c30246EEu.A08(c30424EMn);
                bool = (Boolean) objA08;
                if (bool != null) {
                }
                break;
            case 32:
                eEv = (EEv) obj;
                if (eEv == null) {
                    return false;
                }
                c35393GrH = ((C35336GqI) this.A00).A02;
                objA08 = eEv.A03(c35393GrH);
                bool = (Boolean) objA08;
                if (bool != null) {
                }
                break;
        }
    }

    public EEX(Function1 function1, int i) {
        this.f1633$t = i;
        this.A00 = function1;
    }
}
