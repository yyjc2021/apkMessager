package p000X;

import android.content.res.Resources;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EMQ implements HR2 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ InterfaceC36423HSd A04;
    public final /* synthetic */ C30246EEu A05;
    public final /* synthetic */ EMP A06;
    public final /* synthetic */ EMU A07;

    public EMQ(InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, EMP emp, EMU emu, int i, int i2, int i3, int i4) {
        this.A06 = emp;
        this.A05 = c30246EEu;
        this.A04 = interfaceC36423HSd;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A03 = i4;
        this.A07 = emu;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) throws Resources.NotFoundException {
        EMP emp = this.A06;
        C30246EEu c30246EEu = this.A05;
        InterfaceC36423HSd interfaceC36423HSd = this.A04;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A03;
        EMU emu = this.A07;
        GwG gwG = new GwG(interfaceC36423HSd, c30246EEu, emp, emu, i, i2, i3, i4, 0);
        EG4 eg4 = new EG4(interfaceC36423HSd, c30246EEu, emp, emu, i, i2, i3, i4, 0);
        C30417EMf c30417EMf = emp.A0A;
        C18P.A1I(c30417EMf, platformSearchUserData);
        EMC emc = c30417EMf.A04;
        InterfaceC162287iU interfaceC162287iUA0A = emc.A0A(platformSearchUserData);
        long jHashCode = platformSearchUserData.A05.hashCode();
        C51332Ox c51332OxA0N = ((C36571hz) C273418w.A0D(emc.A0F)).A0N(((PlatformSearchData) platformSearchUserData).A02, ((G7j) C273418w.A0D(emc.A0A)).A00(platformSearchUserData));
        C53292Zf c53292Zf = AbstractC53282Ze.A06;
        C24750yX.A0D(c53292Zf);
        AnonymousClass573 anonymousClass573A05 = EMC.A05(emc, c53292Zf, c51332OxA0N);
        C109915Di c109915DiA04 = EMC.A04(platformSearchUserData, emc);
        if (interfaceC162287iUA0A == null) {
            C18960nH.A0E("PlatformSearchResult", "Could not create ListItemName for user with ID");
            return null;
        }
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A05(c30417EMf.A05);
        c1083656wA0c.A00 = jHashCode;
        c1083656wA0c.A03(interfaceC162287iUA0A);
        c1083656wA0c.A03 = anonymousClass573A05;
        c1083656wA0c.A02 = c109915DiA04;
        c1083656wA0c.A06(C18N.A0c());
        c1083656wA0c.A04 = eg4;
        InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) eg4, (Object) gwG);
        C24750yX.A0G(immutableListM412of, 0);
        return ECI.A0K(interfaceC163557keA00, immutableListM412of);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        GKO gko;
        EMP emp = this.A06;
        C30246EEu c30246EEu = this.A05;
        InterfaceC36423HSd interfaceC36423HSd = this.A04;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A03;
        EMU emu = this.A07;
        EG4 eg4 = new EG4(interfaceC36423HSd, c30246EEu, emp, emu, i, i2, i3, i4, 3);
        ImmutableList immutableList = threadSummary.A1B;
        if (immutableList.size() == 2) {
            String str = threadSummary.A1s;
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
                if (AbstractC57752iI.A00(C2NN.A01(threadParticipantA0j), str)) {
                    ParticipantInfo participantInfo = threadParticipantA0j.A05;
                    HashMap mapA0w = emp.A0E;
                    if (mapA0w == null) {
                        mapA0w = AnonymousClass001.A0w();
                    }
                    gko = new GKO(threadSummary, interfaceC36423HSd, new EMS(interfaceC36423HSd, c30246EEu, emp, emu, i, i2, i3, i4, 1), emp.A0A, participantInfo.A0G, mapA0w);
                }
            }
            C30417EMf c30417EMf = emp.A0A;
            AbstractC22357AkI.A1T(c30417EMf, interfaceC36423HSd, 3);
            gko = new GKO(ECI.A0Z(threadSummary, c30417EMf.A04), threadSummary, interfaceC36423HSd, c30417EMf);
        } else {
            C30417EMf c30417EMf2 = emp.A0A;
            AbstractC22357AkI.A1T(c30417EMf2, interfaceC36423HSd, 3);
            gko = new GKO(ECI.A0Z(threadSummary, c30417EMf2.A04), threadSummary, interfaceC36423HSd, c30417EMf2);
        }
        C1083656w c1083656wA00 = gko.A00();
        c1083656wA00.A04 = eg4;
        return ECI.A0K(c1083656wA00.A00(), eg4);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKv(C32998Fgy c32998Fgy) {
        EMP emp = this.A06;
        C30246EEu c30246EEu = this.A05;
        EG4 eg4 = new EG4(this.A04, c30246EEu, emp, this.A07, this.A00, this.A02, this.A01, this.A03, 1);
        C24750yX.A0G(c32998Fgy, 0);
        C59M c59m = new C59M();
        c59m.A00 = c32998Fgy;
        c59m.A01 = eg4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) eg4);
        C24750yX.A0G(immutableListM411of, 0);
        return ECI.A0K(c59m, immutableListM411of);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // p000X.HR2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DKw(User user) {
        boolean z;
        final EMP emp = this.A06;
        final C30246EEu c30246EEu = this.A05;
        final InterfaceC36423HSd interfaceC36423HSd = this.A04;
        final int i = this.A00;
        final int i2 = this.A02;
        final int i3 = this.A01;
        final int i4 = this.A03;
        EMU emu = this.A07;
        FN5 fn5 = emp.A06;
        if (fn5 == null) {
            fn5 = FN5.A0Q;
        }
        C2B8 c2b8 = emp.A07;
        if (c2b8 != null) {
            z = c2b8 == C2B8.A02;
        }
        EMS ems = new EMS(interfaceC36423HSd, c30246EEu, emp, emu, i, i2, i3, i4, 0);
        InterfaceC36300HNb interfaceC36300HNb = new InterfaceC36300HNb() { // from class: X.EMR
            @Override // p000X.InterfaceC36300HNb
            public final void C78() {
                EMP emp2 = emp;
                C30246EEu c30246EEu2 = c30246EEu;
                InterfaceC36423HSd interfaceC36423HSd2 = interfaceC36423HSd;
                int i5 = i2;
                int i6 = i3;
                int i7 = i4;
                HRI hri = emp2.A09;
                if (hri != null) {
                    FN5 fn52 = emp2.A06;
                    if (fn52 == null) {
                        fn52 = FN5.A0Q;
                    }
                    hri.C79(fn52, interfaceC36423HSd2, c30246EEu2, i5, i6, i7);
                }
            }
        };
        boolean z2 = interfaceC36423HSd == EL0.A0f;
        C30417EMf c30417EMf = emp.A0A;
        HashMap map = emp.A0E;
        Integer num = C0RG.A00;
        C24750yX.A0G(c30417EMf, 1);
        C24750yX.A0G(user, 2);
        C24750yX.A0G(num, 11);
        C1083656w c1083656wA00 = new EMD(fn5, interfaceC36300HNb, ems, c30417EMf, c30246EEu, user, num, map, true, false, z, z2).A00();
        if (c1083656wA00 == null) {
            return null;
        }
        EG4 eg4 = new EG4(interfaceC36423HSd, c30246EEu, emp, emu, i, i2, i3, i4, 2);
        EMT emt = C1070551c.A02(c30246EEu.A08) ? null : new EMT(interfaceC36423HSd, c30246EEu, emp, emu, i, i2, i3, i4, 0);
        c1083656wA00.A04 = eg4;
        c1083656wA00.A05 = emt;
        InterfaceC163557ke interfaceC163557keA00 = c1083656wA00.A00();
        ImmutableList immutableListM412of = emt != null ? ImmutableList.m412of((Object) eg4, (Object) emt) : ImmutableList.m411of((Object) eg4);
        C24750yX.A0G(immutableListM412of, 0);
        return new AnonymousClass575(interfaceC163557keA00, new C5E4(immutableListM412of));
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DL6() {
        return null;
    }
}
