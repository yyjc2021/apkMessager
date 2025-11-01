package p000X;

import android.location.Location;
import com.facebook.messaging.location.model.NearbyPlace;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gly */
/* loaded from: classes7.dex */
public final class C35184Gly implements InterfaceC55678Rmf {
    @Override // p000X.InterfaceC55678Rmf
    public /* bridge */ /* synthetic */ ImmutableList DFX(C48673NGf c48673NGf, Object obj) {
        ImmutableList immutableListM410of;
        HT4 ht4A0J;
        C30783Ebu c30783EbuA0w;
        HT4 ht4A0J2;
        HT4 ht4A0O;
        HT4 ht4A0J3;
        String strA0t;
        HT4 ht4 = (HT4) obj;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C30784Ebv.class, -2082586024, -1015251874)) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            C24750yX.A0C(ht4A0J.A0c(1097546742, C31635Epy.class, -2087866409));
            ImmutableList.Builder builder = ImmutableList.builder();
            HT4 ht4A0J4 = C18N.A0J(ht4, C30784Ebv.class, -2082586024, -1015251874);
            for (C31635Epy c31635Epy : ht4A0J4 != null ? AbstractC165607oQ.A0x(ht4A0J4, C31635Epy.class, 1097546742, -2087866409) : C17700kr.A00) {
                if (c31635Epy != null && c31635Epy.A0l() != null && c31635Epy.A0t(-740565257) != null) {
                    String strA0l = c31635Epy.A0l();
                    String strA0t2 = c31635Epy.A0t(-740565257);
                    String strA0t3 = c31635Epy.A0t(-1425085296);
                    C30783Ebu c30783EbuA0w2 = c31635Epy.A0w();
                    if (c30783EbuA0w2 != null && c30783EbuA0w2.hasFieldValue(-1439978388) && (c30783EbuA0w = c31635Epy.A0w()) != null && c30783EbuA0w.hasFieldValue(137365935)) {
                        Location location = c48673NGf.A00;
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        C30783Ebu c30783EbuA0w3 = c31635Epy.A0w();
                        if (c30783EbuA0w3 != null) {
                            double doubleValue = c30783EbuA0w3.getDoubleValue(-1439978388);
                            C30783Ebu c30783EbuA0w4 = c31635Epy.A0w();
                            if (c30783EbuA0w4 != null) {
                                double doubleValue2 = c30783EbuA0w4.getDoubleValue(137365935);
                                C30783Ebu c30783EbuA0w5 = c31635Epy.A0w();
                                Double dValueOf = c30783EbuA0w5 != null ? Double.valueOf(c30783EbuA0w5.getDoubleValue(-1439978388)) : null;
                                C30783Ebu c30783EbuA0w6 = c31635Epy.A0w();
                                Double dValueOf2 = c30783EbuA0w6 != null ? Double.valueOf(c30783EbuA0w6.getDoubleValue(137365935)) : null;
                                Double dValueOf3 = Double.valueOf(JDK.A00(doubleValue, doubleValue2, latitude, longitude));
                                HT4 ht4A0O2 = AbstractC22353AkE.A0O(c31635Epy, C30782Ebt.class, -1523556120, 2479791, -1238464692);
                                if (ht4A0O2 != null && (ht4A0J2 = C18N.A0J(ht4A0O2, C30781Ebs.class, -1147692044, 1377285135)) != null && ht4A0J2.A0t(434280568) != null && (ht4A0O = AbstractC22353AkE.A0O(c31635Epy, C30782Ebt.class, -1523556120, 2479791, -1238464692)) != null && (ht4A0J3 = C18N.A0J(ht4A0O, C30781Ebs.class, -1147692044, 1377285135)) != null && (strA0t = ht4A0J3.A0t(434280568)) != null) {
                                    builder.add((Object) new NearbyPlace(dValueOf3, dValueOf, dValueOf2, strA0t3, null, strA0t, strA0t2, strA0l, null, false, true, false));
                                }
                            }
                        }
                    }
                }
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
