package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.0iw */
/* loaded from: classes.dex */
public final class C16750iw {
    public String A00;

    private C82663sU A00(C0HF c0hf) {
        C16680ip c16680ip = new C16680ip();
        boolean z = c0hf.A02 == C0HB.MB_MLOCK2;
        String str = this.A00;
        String str2 = c0hf.A04;
        C16700ir c16700ir = new C16700ir(new C0HD(0), new C0HE(100));
        c16700ir.A01 = str;
        Map map = C16700ir.A02;
        int iOrdinal = 0;
        String[] strArrSplit = str2.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        for (String str3 : strArrSplit) {
            String strTrim = str3.trim();
            C0HH c0hh = (C0HH) map.get(strTrim);
            if (c0hh != null) {
                iOrdinal = (1 << c0hh.ordinal()) | iOrdinal;
                AbstractC16560id.A03("MobileBoostOptimization", AbstractC10760Rg.A0Z(strTrim, " is enabled"), new Object[0]);
            }
        }
        int i = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING << 0;
        if (!z) {
            i = 0;
        }
        C24460xo c24460xo = new C24460xo();
        c24460xo.A00 = iOrdinal | i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c16700ir.A00 = c24460xo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C82663sU(c16680ip, c16700ir);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C82663sU A01(C0HF c0hf) {
        InterfaceC16580if interfaceC16580if;
        Object obj;
        Object[] objArr;
        String str;
        final List listAsList = Arrays.asList(c0hf.A04.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
        C0HC c0hc = c0hf.A03;
        int iOrdinal = c0hc.ordinal();
        final boolean z = true;
        final boolean z2 = false;
        if (iOrdinal == 0) {
            interfaceC16580if = new InterfaceC16580if(listAsList) { // from class: X.0HI
                public final String A00;
                public final List A01;

                @Override // p000X.InterfaceC16580if
                public String BSt() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC16580if
                public boolean Biv(String str2) {
                    Iterator it = this.A01.iterator();
                    while (it.hasNext()) {
                        if (str2.contains((String) it.next())) {
                            return true;
                        }
                    }
                    return false;
                }

                {
                    this.A01 = listAsList;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = listAsList.iterator();
                    if (it.hasNext()) {
                        while (true) {
                            sb.append((CharSequence) it.next());
                            if (!it.hasNext()) {
                                break;
                            } else {
                                sb.append((CharSequence) "|");
                            }
                        }
                    }
                    this.A00 = sb.toString();
                }
            };
        } else {
            if (iOrdinal != 1) {
                AbstractC16560id.A03("OptimizationFactory", "Unsupported matcher type: %s", c0hc);
                interfaceC16580if = null;
                if (interfaceC16580if == null) {
                    C0HB c0hb = c0hf.A02;
                    int iOrdinal2 = c0hb.ordinal();
                    if (iOrdinal2 == 0) {
                        InterfaceC16630ik interfaceC16630ik = c0hf.A01;
                        InterfaceC16630ik interfaceC16630ik2 = c0hf.A00;
                        boolean z3 = c0hf.A08;
                        C16720it c16720it = new C16720it(interfaceC16630ik, interfaceC16630ik2);
                        c16720it.A00 = z3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj = c16720it;
                    } else if (iOrdinal2 == 1) {
                        final InterfaceC16630ik interfaceC16630ik3 = c0hf.A01;
                        final InterfaceC16630ik interfaceC16630ik4 = c0hf.A00;
                        final boolean z4 = c0hf.A07;
                        final boolean z5 = c0hf.A0B;
                        obj = new AbstractC16590ig(interfaceC16630ik3, interfaceC16630ik4, z4, z2, z5) { // from class: X.0HL
                            public final boolean A00;
                            public final boolean A01;
                            public final boolean A02;

                            @Override // p000X.AbstractC16590ig
                            public AbstractC16610ii A01(List list, int i) {
                                C16690iq c16690iq = new C16690iq();
                                ((AbstractC16610ii) c16690iq).A00 = i;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c16690iq.A00 = AnonymousClass001.A0v(list);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c16690iq;
                            }

                            @Override // p000X.AbstractC16590ig
                            public C16790j0 A02(C0HO c0ho, int i, long j) {
                                String str2;
                                if ((this.A01 && (c0ho.A00 & 4) == 0) || (this.A02 && (c0ho.A00 & 4) != 0)) {
                                    return null;
                                }
                                long j2 = c0ho.A01 + j;
                                if (this.A00) {
                                    int iMlock2 = DalvikInternals.mlock2(j2, i);
                                    Long lValueOf = Long.valueOf(j2);
                                    Integer numValueOf = Integer.valueOf(i);
                                    str2 = c0ho.A04;
                                    if (iMlock2 < 0) {
                                        AbstractC16560id.A03("MlockOptimization", "mlock2 0x%x %d failed for %s, falling back to mlock", lValueOf, numValueOf, str2);
                                    }
                                    String str3 = c0ho.A05;
                                    C16790j0 c16790j0 = new C16790j0();
                                    c16790j0.A01 = j2;
                                    c16790j0.A00 = i;
                                    c16790j0.A05 = str3;
                                    c16790j0.A02 = j;
                                    c16790j0.A04 = null;
                                    c16790j0.A03 = null;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return c16790j0;
                                }
                                str2 = c0ho.A04;
                                int iMlock = DalvikInternals.mlock(j2, i);
                                Object[] objArr2 = {Long.valueOf(j2), Integer.valueOf(i), str2};
                                if (iMlock < 0) {
                                    AbstractC16560id.A02("MlockOptimization", "mlock 0x%x %d failed for %s", objArr2);
                                    return null;
                                }
                                String str32 = c0ho.A05;
                                C16790j0 c16790j02 = new C16790j0();
                                c16790j02.A01 = j2;
                                c16790j02.A00 = i;
                                c16790j02.A05 = str32;
                                c16790j02.A02 = j;
                                c16790j02.A04 = null;
                                c16790j02.A03 = null;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c16790j02;
                            }

                            {
                                this.A00 = z2;
                                this.A01 = z4;
                                this.A02 = z5;
                            }
                        };
                    } else if (iOrdinal2 != 2) {
                        objArr = new Object[]{c0hb};
                        str = "Unsupported new optimization OP: %s";
                    } else {
                        final InterfaceC16630ik interfaceC16630ik5 = c0hf.A01;
                        final InterfaceC16630ik interfaceC16630ik6 = c0hf.A00;
                        final boolean z6 = c0hf.A07;
                        final boolean z7 = c0hf.A0B;
                        obj = new AbstractC16590ig(interfaceC16630ik5, interfaceC16630ik6, z6, z, z7) { // from class: X.0HL
                            public final boolean A00;
                            public final boolean A01;
                            public final boolean A02;

                            @Override // p000X.AbstractC16590ig
                            public AbstractC16610ii A01(List list, int i) {
                                C16690iq c16690iq = new C16690iq();
                                ((AbstractC16610ii) c16690iq).A00 = i;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c16690iq.A00 = AnonymousClass001.A0v(list);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c16690iq;
                            }

                            @Override // p000X.AbstractC16590ig
                            public C16790j0 A02(C0HO c0ho, int i, long j) {
                                String str2;
                                if ((this.A01 && (c0ho.A00 & 4) == 0) || (this.A02 && (c0ho.A00 & 4) != 0)) {
                                    return null;
                                }
                                long j2 = c0ho.A01 + j;
                                if (this.A00) {
                                    int iMlock2 = DalvikInternals.mlock2(j2, i);
                                    Long lValueOf = Long.valueOf(j2);
                                    Integer numValueOf = Integer.valueOf(i);
                                    str2 = c0ho.A04;
                                    if (iMlock2 < 0) {
                                        AbstractC16560id.A03("MlockOptimization", "mlock2 0x%x %d failed for %s, falling back to mlock", lValueOf, numValueOf, str2);
                                    }
                                    String str32 = c0ho.A05;
                                    C16790j0 c16790j02 = new C16790j0();
                                    c16790j02.A01 = j2;
                                    c16790j02.A00 = i;
                                    c16790j02.A05 = str32;
                                    c16790j02.A02 = j;
                                    c16790j02.A04 = null;
                                    c16790j02.A03 = null;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return c16790j02;
                                }
                                str2 = c0ho.A04;
                                int iMlock = DalvikInternals.mlock(j2, i);
                                Object[] objArr2 = {Long.valueOf(j2), Integer.valueOf(i), str2};
                                if (iMlock < 0) {
                                    AbstractC16560id.A02("MlockOptimization", "mlock 0x%x %d failed for %s", objArr2);
                                    return null;
                                }
                                String str322 = c0ho.A05;
                                C16790j0 c16790j022 = new C16790j0();
                                c16790j022.A01 = j2;
                                c16790j022.A00 = i;
                                c16790j022.A05 = str322;
                                c16790j022.A02 = j;
                                c16790j022.A04 = null;
                                c16790j022.A03 = null;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c16790j022;
                            }

                            {
                                this.A00 = z;
                                this.A01 = z6;
                                this.A02 = z7;
                            }
                        };
                    }
                    return new C82663sU(interfaceC16580if, obj);
                }
                str = "Failed to create matcher for new optimization";
                objArr = new Object[0];
                AbstractC16560id.A03("OptimizationFactory", str, objArr);
                return null;
            }
            interfaceC16580if = new InterfaceC16580if(listAsList) { // from class: X.0HJ
                public final String A00;
                public final List A01;

                @Override // p000X.InterfaceC16580if
                public String BSt() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC16580if
                public boolean Biv(String str2) {
                    Iterator it = this.A01.iterator();
                    while (it.hasNext()) {
                        if (!str2.contains((String) it.next())) {
                            return false;
                        }
                    }
                    return true;
                }

                {
                    this.A01 = listAsList;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = listAsList.iterator();
                    if (it.hasNext()) {
                        while (true) {
                            sb.append((CharSequence) it.next());
                            if (!it.hasNext()) {
                                break;
                            } else {
                                sb.append((CharSequence) "&");
                            }
                        }
                    }
                    this.A00 = sb.toString();
                }
            };
        }
        if (c0hf.A09) {
            final List listAsList2 = Arrays.asList(c0hf.A05);
            final List listAsList3 = Arrays.asList(interfaceC16580if, new InterfaceC16580if(listAsList2) { // from class: X.0HJ
                public final String A00;
                public final List A01;

                @Override // p000X.InterfaceC16580if
                public String BSt() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC16580if
                public boolean Biv(String str2) {
                    Iterator it = this.A01.iterator();
                    while (it.hasNext()) {
                        if (!str2.contains((String) it.next())) {
                            return false;
                        }
                    }
                    return true;
                }

                {
                    this.A01 = listAsList2;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = listAsList2.iterator();
                    if (it.hasNext()) {
                        while (true) {
                            sb.append((CharSequence) it.next());
                            if (!it.hasNext()) {
                                break;
                            } else {
                                sb.append((CharSequence) "&");
                            }
                        }
                    }
                    this.A00 = sb.toString();
                }
            });
            interfaceC16580if = new InterfaceC16580if(listAsList3) { // from class: X.0HK
                public final String A00;
                public final List A01;

                @Override // p000X.InterfaceC16580if
                public String BSt() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC16580if
                public boolean Biv(String str2) {
                    Iterator it = this.A01.iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC16580if) it.next()).Biv(str2)) {
                            return false;
                        }
                    }
                    return true;
                }

                {
                    this.A01 = listAsList3;
                    Iterator it = listAsList3.iterator();
                    String strA0k = "";
                    while (it.hasNext()) {
                        strA0k = AbstractC10760Rg.A0k(strA0k, "&", ((InterfaceC16580if) it.next()).BSt());
                    }
                    this.A00 = strA0k;
                }
            };
        }
        if (interfaceC16580if == null) {
        }
        AbstractC16560id.A03("OptimizationFactory", str, objArr);
        return null;
    }

    private C82663sU A02(C0HF c0hf) {
        C0HB c0hb = c0hf.A02;
        switch (c0hb) {
            case MPROTECT:
            case MLOCK:
            case MLOCK2:
                return A01(c0hf);
            case MB_MLOCK:
            case MB_MLOCK2:
                return A00(c0hf);
            case OLD_MPROTECT:
                return A03(c0hf);
            default:
                AbstractC16560id.A03("OptimizationFactory", "Unknown optimization operation: %s", c0hb);
                return null;
        }
    }

    public static C82663sU A03(C0HF c0hf) {
        List listAsList = Arrays.asList(c0hf.A04.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
        if (listAsList.isEmpty()) {
            AbstractC16560id.A03("OptimizationFactory", "No file types specified for dalvik optimization", new Object[0]);
            return null;
        }
        C16680ip c16680ip = new C16680ip();
        final String[] strArr = (String[]) listAsList.toArray(new String[0]);
        return new C82663sU(c16680ip, new AbstractC16590ig(strArr) { // from class: X.0ih
            public final String[] A00;

            {
                super(new C0HD(0), new C0HE(100));
                this.A00 = (String[]) strArr.clone();
            }

            @Override // p000X.AbstractC16590ig
            public AbstractC16610ii A00(C0HN c0hn) {
                final String[] strArr2 = this.A00;
                DalvikInternals.mprotectExecAll(strArr2);
                return new AbstractC16610ii(strArr2) { // from class: X.0ij
                    public final String[] A00;

                    {
                        super.A00 = 1;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A00 = (String[]) strArr2.clone();
                    }

                    @Override // p000X.AbstractC16610ii
                    public boolean A00() {
                        Arrays.toString(this.A00);
                        return true;
                    }
                };
            }

            @Override // p000X.AbstractC16590ig
            public AbstractC16610ii A01(List list, int i) {
                throw AnonymousClass001.A0q("DalvikOptimization overrides run() directly");
            }

            @Override // p000X.AbstractC16590ig
            public C16790j0 A02(C0HO c0ho, int i, long j) {
                return null;
            }
        });
    }

    public ArrayList A04(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C82663sU c82663sUA02 = A02((C0HF) it.next());
            if (c82663sUA02 == null) {
                AbstractC16560id.A03("OptimizationFactory", "Failed to create optimization for config", new Object[0]);
            } else {
                arrayListA0t.add(c82663sUA02);
            }
        }
        return arrayListA0t;
    }
}
