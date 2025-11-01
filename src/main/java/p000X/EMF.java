package p000X;

import com.facebook.messaging.analytics.search.universal.qpllatency.QPLSearchLatencyLoggingJni;
import com.facebook.messaging.analytics.search.universal.qplnullstatelatency.QPLSearchNullStateLatencyLoggingJni;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import kotlin.enums.EnumEntries;

/* loaded from: classes7.dex */
public final class EMF implements HPO {

    /* renamed from: $t */
    public final int f1686$t;
    public final Object A00;
    public final Object A01;

    public EMF(C30229EEa c30229EEa, FN5 fn5, int i) {
        this.f1686$t = i;
        this.A01 = c30229EEa;
        this.A00 = fn5;
    }

    @Override // p000X.HPO
    public boolean BV1() {
        return this.f1686$t != 0 || this.A00 == ((C30229EEa) this.A01).A1Y();
    }

    @Override // p000X.HPO
    public void Cq2(G65 g65, ImmutableList immutableList, ImmutableList immutableList2) {
        Object obj;
        C30230EEb c30230EEb;
        Integer num;
        C5TV c5tv;
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni;
        C5TV c5tv2;
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni2;
        String str;
        C30233EEf c30233EEf;
        Integer num2;
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni;
        int i = this.f1686$t;
        C30229EEa c30229EEa = (C30229EEa) this.A01;
        if (i != 0) {
            c30229EEa.A0c = immutableList2;
            if (g65 == null || g65.A00 == c30229EEa.A1X()) {
                if (c30229EEa.A0S != null && c30229EEa.A1Y() == FN5.A0Q) {
                    if (immutableList2 != null) {
                        C4GG c4ggA0e = C18N.A0e(immutableList2);
                        while (c4ggA0e.hasNext()) {
                            Object next = c4ggA0e.next();
                            if (next instanceof C31768EsK) {
                                C5TV c5tv3 = c30229EEa.A0A;
                                if (c5tv3 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                ECF.A0d(c5tv3.A0B).A01((C31768EsK) next, "render started");
                            }
                        }
                    }
                    C30230EEb c30230EEb2 = c30229EEa.A0S;
                    if (c30230EEb2 != null) {
                        c30230EEb2.A0K = c30229EEa.A0j;
                        c30230EEb2.A1Z(null, immutableList, null);
                    }
                    int size = immutableList.size();
                    if (immutableList2 != null) {
                        C4GG c4ggA0e2 = C18N.A0e(immutableList2);
                        while (c4ggA0e2.hasNext()) {
                            Object next2 = c4ggA0e2.next();
                            if (next2 instanceof C31768EsK) {
                                C5TV c5tv4 = c30229EEa.A0A;
                                if (c5tv4 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                c5tv4.A0M(next2, size);
                            }
                        }
                    }
                }
                if (this.A00 != c30229EEa.A1Y() || g65 == null || (num2 = g65.A02) == null) {
                    return;
                }
                int iIntValue = num2.intValue();
                String str2 = c30229EEa.A0f;
                if (str2 == null || str2.length() == 0) {
                    int size2 = immutableList.size();
                    C5TV c5tv5 = c30229EEa.A0A;
                    if (c5tv5 == null || (qPLSearchNullStateLatencyLoggingJni = c5tv5.A02) == null) {
                        return;
                    }
                    qPLSearchNullStateLatencyLoggingJni.cacheQueryRender(iIntValue, size2);
                    return;
                }
                return;
            }
            return;
        }
        String str3 = c30229EEa.A0f;
        if (str3 == null || str3.length() == 0 || (obj = this.A00) != c30229EEa.A1Y()) {
            return;
        }
        if ((g65 == null || g65.A00 == c30229EEa.A1X()) && (c30230EEb = (C30230EEb) c30229EEa.A0v.get(obj)) != null) {
            C5TV c5tv6 = c30229EEa.A0A;
            if (c5tv6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c30230EEb.A08 = c5tv6;
            c30230EEb.A0M = c30229EEa.A0l;
            boolean z = false;
            if (immutableList2 != null) {
                C4GG c4ggA0e3 = C18N.A0e(immutableList2);
                boolean z2 = false;
                while (c4ggA0e3.hasNext()) {
                    Object next3 = c4ggA0e3.next();
                    if (next3 instanceof C32731FaG) {
                        c30230EEb.A06 = (C32731FaG) next3;
                        z2 = true;
                    } else if (next3 instanceof C31768EsK) {
                        C5TV c5tv7 = c30229EEa.A0A;
                        if (c5tv7 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ECF.A0d(c5tv7.A0B).A01((C31768EsK) next3, "render started");
                    } else {
                        continue;
                    }
                }
                if (!z2) {
                    c30230EEb.A06 = null;
                }
            }
            if (g65 != null && (str = g65.A05) != null && (c30233EEf = c30229EEa.A08) != null) {
                int size3 = immutableList.size();
                boolean z3 = g65.A0A;
                if (c30233EEf.A09 != str.hashCode()) {
                    C30233EEf.A02(c30233EEf);
                } else if (size3 >= 10 || z3) {
                    C273418w.A0C(c30233EEf.A02).markerPoint(C30233EEf.A00(c30233EEf), c30233EEf.A09, AbstractC44809L6o.A00(533));
                }
            }
            c30230EEb.A1Z(g65, immutableList, immutableList2);
            if (immutableList2 == null || obj != c30229EEa.A1Y()) {
                return;
            }
            C4GG c4ggA0e4 = C18N.A0e(immutableList2);
            while (c4ggA0e4.hasNext()) {
                Object next4 = c4ggA0e4.next();
                if (next4 instanceof C32731FaG) {
                    c30230EEb.A06 = (C32731FaG) next4;
                    z = true;
                } else if (next4 instanceof C31768EsK) {
                    if (g65 != null && (num = g65.A02) != null) {
                        int iIntValue2 = num.intValue();
                        DataSourceIdentifier dataSourceIdentifier = ((C31768EsK) next4).A04;
                        int size4 = immutableList.size();
                        EnumEntries enumEntries = ClientDataSourceIdentifier.A01;
                        if (AbstractC34257GFb.A00(dataSourceIdentifier) && (c5tv2 = c30229EEa.A0A) != null && (qPLSearchLatencyLoggingJni2 = c5tv2.A01) != null) {
                            qPLSearchLatencyLoggingJni2.cacheQueryRender(iIntValue2, size4);
                        }
                        if (dataSourceIdentifier == ClientDataSourceIdentifier.A07 && (c5tv = c30229EEa.A0A) != null && (qPLSearchLatencyLoggingJni = c5tv.A01) != null) {
                            qPLSearchLatencyLoggingJni.networkQueryRenderWithDataSource(iIntValue2, size4, dataSourceIdentifier.AxF());
                        }
                    }
                    if (C18N.A1X(C41321rL.A01(ECH.A0R(c30229EEa.A16)), 36324393848296985L)) {
                        continue;
                    } else {
                        C5TV c5tv8 = c30229EEa.A0A;
                        if (c5tv8 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c5tv8.A0M(next4, immutableList.size());
                    }
                } else {
                    continue;
                }
            }
            if (z) {
                return;
            }
            c30230EEb.A06 = null;
        }
    }
}
