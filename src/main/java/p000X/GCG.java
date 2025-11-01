package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GCG {
    public C1Ae A00;
    public C273418w A01;

    public static final GDU A00(FbUserSession fbUserSession, C2B8 c2b8, GCG gcg, ImmutableSet immutableSet, boolean z, boolean z2) {
        GDU gdu;
        InterfaceC76673fl interfaceC76673fl = gcg.A00.A00.A00;
        AbstractC272018e.A09(interfaceC76673fl, 147484);
        FLI fli = FLI.MESSENGER;
        boolean zAsBoolean = ((TriState) AbstractC272018e.A09(interfaceC76673fl, 66263)).asBoolean(false);
        C32933FfO c32933FfO = new C32933FfO();
        c32933FfO.A01 = fli;
        c32933FfO.A00 = c2b8;
        c32933FfO.A03 = zAsBoolean;
        c32933FfO.A04 = z;
        c32933FfO.A02 = immutableSet;
        c32933FfO.A05 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC76673fl interfaceC76673fl2 = gcg.A00.A00.A00;
        Set setA0C = AbstractC272018e.A0C(interfaceC76673fl2, 342);
        C24750yX.A0C(setA0C);
        Set setA02 = C272118f.A02(371);
        C24750yX.A0C(setA02);
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        linkedHashSetA1B.addAll(setA0C);
        linkedHashSetA1B.addAll(setA02);
        Iterator it = linkedHashSetA1B.iterator();
        while (true) {
            if (!it.hasNext()) {
                C18960nH.A0O("DataSourcesConfigurationProvider", "Unable to find a DataSourcesConfigurationCreator for input: %s", c32933FfO);
                AbstractC272018e.A09(interfaceC76673fl2, 82062);
                HashSet hashSetA12 = ECH.A12();
                ImmutableList immutableListM412of = ImmutableList.m412of((Object) new GCF(ClientDataSourceIdentifier.A0K, null), (Object) new GCF(ClientDataSourceIdentifier.A07, null));
                C2N6.A07(immutableListM412of, "dataSourceConfigurations");
                gdu = new GDU(immutableListM412of, null, hashSetA12, false);
                break;
            }
            HPN hpn = (HPN) it.next();
            if (hpn.ADR(c32933FfO)) {
                gdu = hpn.AJm(fbUserSession, c32933FfO);
                break;
            }
        }
        C24750yX.A0C(gdu);
        return gdu;
    }

    public final GDU A01(FbUserSession fbUserSession, C2B8 c2b8) {
        C24750yX.A0G(fbUserSession, 0);
        return A02(fbUserSession, c2b8, false, true);
    }

    public final GDU A02(FbUserSession fbUserSession, C2B8 c2b8, boolean z, boolean z2) {
        C18O.A1K(fbUserSession, 0, c2b8);
        if (C273418w.A0D(this.A01) == C02P.A0Q) {
            RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
            C24750yX.A0C(regularImmutableSet);
            return A00(fbUserSession, c2b8, this, regularImmutableSet, z, z2);
        }
        C18960nH.A0N("DataSourcesConfigurationProvider", "not supported in this product! (%s)", C273418w.A0D(this.A01));
        HashSet hashSetA12 = ECH.A12();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C2N6.A07(immutableListM410of, "dataSourceConfigurations");
        return new GDU(immutableListM410of, null, hashSetA12, false);
    }
}
