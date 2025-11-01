package p000X;

import android.content.Context;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class EMD {
    public final long A00;
    public final Context A01;
    public final InterfaceC162287iU A02;
    public final InterfaceC162297iV A03;
    public final E7D A04;
    public final C30417EMf A05;
    public final EMC A06;
    public final InterfaceC165347no A07;
    public final User A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EMD(FN5 fn5, InterfaceC36300HNb interfaceC36300HNb, InterfaceC36301HNc interfaceC36301HNc, C30417EMf c30417EMf, C30246EEu c30246EEu, User user, Integer num, HashMap map, boolean z, boolean z2, boolean z3, boolean z4) {
        E7D e7dA05;
        boolean z5;
        MontageBucketPreview montageBucketPreview;
        C24750yX.A0G(c30417EMf, 1);
        C24750yX.A0G(fn5, 4);
        C24750yX.A0G(num, 13);
        this.A05 = c30417EMf;
        this.A08 = user;
        this.A0A = z;
        this.A09 = z4;
        Context context = c30417EMf.A00;
        this.A01 = context;
        EMC emc = c30417EMf.A04;
        this.A06 = emc;
        this.A02 = emc.A09(context, user);
        UserKey userKey = user.A0n;
        this.A00 = userKey.hashCode();
        if (map == null || (montageBucketPreview = (MontageBucketPreview) map.get(userKey)) == null || Long.valueOf(montageBucketPreview.A03.A00) == null) {
            Integer num2 = C0RG.A00;
            C24750yX.A0G(num2, 2);
            emc.A00 = z3;
            InterfaceC78183kB interfaceC78183kBA07 = EMC.A07(emc, user, num2);
            C53292Zf c53292Zf = AbstractC53282Ze.A06;
            C24750yX.A0D(c53292Zf);
            e7dA05 = EMC.A05(emc, c53292Zf, interfaceC78183kBA07);
        } else {
            Integer num3 = ((C2P2) emc.A09.A00.get()).A00(montageBucketPreview) ? montageBucketPreview.A0B ? C0RG.A01 : C0RG.A0C : C0RG.A00;
            C24750yX.A0G(num3, 2);
            emc.A00 = z3;
            InterfaceC78183kB interfaceC78183kBA072 = EMC.A07(emc, user, num3);
            C53292Zf c53292Zf2 = AbstractC53282Ze.A06;
            C24750yX.A0D(c53292Zf2);
            e7dA05 = new C5CZ(EMC.A05(emc, c53292Zf2, interfaceC78183kBA072), new EMX(montageBucketPreview, interfaceC36301HNc));
        }
        this.A04 = e7dA05;
        if ((c30246EEu != null ? c30246EEu.A07 : null) == ClientDataSourceIdentifier.A0R) {
            z5 = true;
        } else {
            if ((c30246EEu != null ? c30246EEu.A07 : null) != ClientDataSourceIdentifier.A0V) {
                z5 = false;
                if ((c30246EEu != null ? c30246EEu.A08 : null) == C51b.A0R) {
                }
            }
        }
        this.A03 = emc.A0C(fn5, user, num, z5, z2);
        MigColorScheme migColorScheme = c30417EMf.A05;
        C1CQ c1cq = user.A0e;
        C24750yX.A0C(c1cq);
        String string = context.getString(c1cq == C1CQ.OUTGOING_REQUEST ? 2132026005 : 2132025976);
        C24750yX.A0C(string);
        this.A07 = AbstractC22770ArN.A00(new Gw3(interfaceC36300HNb, 9), migColorScheme, string, "");
    }

    public C1083656w A00() {
        InterfaceC162287iU interfaceC162287iU = this.A02;
        if (interfaceC162287iU == null) {
            C18960nH.A0N("UserSearchResult", "Could not create ListItemName for user with ID:%s", this.A08.A17);
            return null;
        }
        C30417EMf c30417EMf = this.A05;
        C1083656w c1083656w = new C1083656w();
        c1083656w.A05(c30417EMf.A05);
        c1083656w.A00 = this.A00;
        c1083656w.A03 = this.A04;
        c1083656w.A03(interfaceC162287iU);
        if (this.A0A) {
            c1083656w.A02 = this.A03;
        }
        if (!this.A09) {
            return c1083656w;
        }
        if (!AbstractC061004r.A0I(this.A08.A0e, C30417EMf.A06)) {
            return c1083656w;
        }
        c1083656w.A06(ImmutableList.m411of((Object) this.A07));
        return c1083656w;
    }
}
