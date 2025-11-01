package p000X;

import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.Gq3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35321Gq3 implements InterfaceC36393HQs {
    public final AbstractC33891Fxg A00;
    public final ImmutableList A01;
    public final String A02;

    public C35321Gq3(AbstractC33891Fxg abstractC33891Fxg, ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 1);
        this.A00 = abstractC33891Fxg;
        this.A01 = immutableList;
        StringBuilder sb = new StringBuilder("SynchronousDataSourceResultAccumulator(");
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            sb.append(((HQE) immutableList.get(i)).getFriendlyName());
            if (i != ECF.A06(immutableList)) {
                sb.append(',');
            }
        }
        this.A02 = C18P.A0o(sb);
    }

    public final ImmutableList A00(G65 g65, Object obj) throws Throwable {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(this.A01);
        while (c4ggA0e.hasNext()) {
            HQE hqe = (HQE) c4ggA0e.next();
            try {
                AbstractC33891Fxg abstractC33891Fxg = this.A00;
                if (abstractC33891Fxg != null && obj != null) {
                    DataSourceIdentifier dataSourceIdentifierAie = hqe.Aie();
                    String str = (String) obj;
                    C5TV c5tv = abstractC33891Fxg.A00;
                    if (c5tv != null && dataSourceIdentifierAie != null) {
                        C1070951h c1070951h = c5tv.A0G.A08;
                        synchronized (c1070951h) {
                            try {
                                c1070951h.DBV(dataSourceIdentifierAie, null, str);
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    }
                }
                builder.addAll(hqe.BAs(g65, obj));
                if (abstractC33891Fxg != null && obj != null) {
                    DataSourceIdentifier dataSourceIdentifierAie2 = hqe.Aie();
                    String str2 = (String) obj;
                    C5TV c5tv2 = abstractC33891Fxg.A00;
                    if (c5tv2 != null && dataSourceIdentifierAie2 != null) {
                        C1070951h c1070951h2 = c5tv2.A0G.A08;
                        synchronized (c1070951h2) {
                            try {
                                Map map = c1070951h2.A05;
                                String str3 = str2;
                                if (str2 == null) {
                                    str3 = "";
                                }
                                Long l = (Long) map.remove(AbstractC10760Rg.A0b(str3, dataSourceIdentifierAie2.AxF(), ':'));
                                long jA00 = C273418w.A00(c1070951h2.A02);
                                if (l != null) {
                                    long jLongValue = l.longValue();
                                    if (jA00 >= jLongValue) {
                                        c1070951h2.A03.A00(c1070951h2.A01, jA00 - jLongValue < C1070951h.A06 ? EnumC32530FOg.A04 : EnumC32530FOg.A03, dataSourceIdentifierAie2, c1070951h2.A04, c1070951h2.A00, str2, null, 0, jLongValue, jA00, false);
                                        C1070951h.A00(c1070951h2);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                C18960nH.A0N("SynchronousDataSourceResultAccumulator", "Failure on fetching data from %s: %s", hqe.getFriendlyName(), e);
            }
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
    }

    @Override // p000X.InterfaceC36393HQs
    public EMV D02(G65 g65, Object obj) {
        return ECG.A0Z(A00(g65, obj));
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return this.A02;
    }
}
