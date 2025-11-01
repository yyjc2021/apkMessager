package p000X;

import com.facebook.messaging.location.model.NearbyPlace;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Glz */
/* loaded from: classes7.dex */
public final class C35185Glz implements InterfaceC55678Rmf {
    public final C273418w A00 = AbstractC165607oQ.A0O();

    @Override // p000X.InterfaceC55678Rmf
    public /* bridge */ /* synthetic */ ImmutableList DFX(C48673NGf c48673NGf, Object obj) {
        ImmutableList immutableListM410of;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String str;
        String strA0t;
        String strA0t2;
        HT4 ht4A0w;
        int i;
        HT4 ht4A0P;
        HT4 ht4A0w2;
        HT4 ht4A0J3;
        HT4 ht4 = (HT4) obj;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C31074Egd.class, -422531696, -818184931)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C31073Egc.class, 323846074, 1732607366)) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList immutableListA0p = AbstractC22353AkE.A0p(ht4A0J2, C31650EqD.class, -1309688850);
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableListA0p);
            while (c4ggA0e.hasNext()) {
                C31650EqD c31650EqD = (C31650EqD) c4ggA0e.next();
                if (c31650EqD == null || c31650EqD.A0w() == null || ((c31650EqD.A0w().A0t(-266148157) == null && c31650EqD.A0w().A0t(-1921392712) == null) || c31650EqD.A0w().A0x() == null)) {
                    C0NH c0nhA06 = C273418w.A06(this.A00);
                    StringBuilder sb = new StringBuilder("Lightweight event places contains invalid results: ");
                    if (c31650EqD == null) {
                        str = "Node is null.";
                    } else if (c31650EqD.A0w() == null) {
                        str = "City street is null.";
                    } else {
                        sb.append("Node is missing data. PlaceName: ");
                        sb.append(c31650EqD.A0w().A0t(-266148157));
                        sb.append("; StreetAddress: ");
                        sb.append(c31650EqD.A0w().A0t(-1921392712));
                        if (c31650EqD.A0w().A0x() == null) {
                            str = "; Location is null";
                        }
                        C18P.A12(c0nhA06, "LWEventsPlacesResultTransformer", C24750yX.A03(sb));
                        immutableListM410of = ImmutableList.m410of();
                    }
                    sb.append(str);
                    C18P.A12(c0nhA06, "LWEventsPlacesResultTransformer", C24750yX.A03(sb));
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    boolean z = false;
                    C31676Eqd c31676EqdA0w = c31650EqD.A0w();
                    String strA0n = null;
                    if (c31676EqdA0w != null && (ht4A0J3 = C18N.A0J(c31676EqdA0w, C31072Egb.class, 341399802, -432934555)) != null && ht4A0J3.A0n() != null) {
                        strA0n = ECI.A0I(c31650EqD.A0w(), C31072Egb.class, 341399802, -432934555).A0n();
                    }
                    C31070EgZ c31070EgZA0x = c31650EqD.A0w().A0x();
                    if (c31070EgZA0x == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Double dValueOf = Double.valueOf(c31070EgZA0x.getDoubleValue(-1439978388));
                    C31070EgZ c31070EgZA0x2 = c31650EqD.A0w().A0x();
                    C24750yX.A0F(c31070EgZA0x2);
                    Double dValueOf2 = Double.valueOf(c31070EgZA0x2.getDoubleValue(137365935));
                    C31676Eqd c31676EqdA0w2 = c31650EqD.A0w();
                    String strA0t3 = null;
                    if (c31676EqdA0w2 == null || (ht4A0P = ECF.A0P(c31676EqdA0w2, C31071Ega.class, 1322269051)) == null || ht4A0P.A0m() == null) {
                        strA0t = c31650EqD.A0w().A0t(-1921392712);
                        strA0t2 = c31650EqD.A0w().A0t(-1921392712);
                        ht4A0w = c31650EqD.A0w().A0w();
                        if (ht4A0w != null) {
                            i = 3373707;
                            strA0t3 = ht4A0w.A0t(i);
                        }
                    } else {
                        z = true;
                        HT4 ht4A0P2 = ECF.A0P(c31650EqD.A0w(), C31071Ega.class, 1322269051);
                        C24750yX.A0F(ht4A0P2);
                        strA0t = ht4A0P2.A0m();
                        strA0t2 = c31650EqD.A0w().A0t(-266148157);
                        int i2 = -1921392712;
                        String strA0t4 = c31650EqD.A0w().A0t(-1921392712);
                        if (strA0t4 == null || strA0t4.length() == 0) {
                            if (c31650EqD.A0w().A0w() != null) {
                                C31069EgY c31069EgYA0w = c31650EqD.A0w().A0w();
                                C24750yX.A0F(c31069EgYA0w);
                                i2 = 3373707;
                                String strA0l = c31069EgYA0w.A0l();
                                if (strA0l != null && strA0l.length() != 0) {
                                    ht4A0w2 = c31650EqD.A0w().A0w();
                                    C24750yX.A0F(ht4A0w2);
                                }
                            }
                            ht4A0w = c31650EqD.A0w();
                            i = 87218496;
                            strA0t3 = ht4A0w.A0t(i);
                        } else {
                            ht4A0w2 = c31650EqD.A0w();
                        }
                        strA0t3 = ht4A0w2.A0t(i2);
                    }
                    builder.add((Object) new NearbyPlace(null, dValueOf, dValueOf2, null, null, strA0t3, strA0t, strA0t2, strA0n, false, z, false));
                }
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
