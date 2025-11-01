package p000X;

import com.facebook.errorreporting.field.ReportFieldBase;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0pG */
/* loaded from: classes.dex */
public final class C20100pG implements InterfaceC13230bV {
    public static C20100pG A04;
    public static final Map A05 = Collections.synchronizedMap(AnonymousClass001.A0w());
    public C22540tY A00;
    public final Object A01 = AnonymousClass001.A0S();
    public final Map A03 = AnonymousClass001.A0w();
    public final Map A02 = AnonymousClass001.A0w();

    public static synchronized C20100pG A00() {
        C20100pG c20100pG;
        c20100pG = A04;
        if (c20100pG == null) {
            c20100pG = new C20100pG();
            A04 = c20100pG;
        }
        return c20100pG;
    }

    public static void A01(ReportFieldBase reportFieldBase) {
        A05.put(reportFieldBase.name, reportFieldBase);
    }

    public void A02(String str) {
        synchronized (this.A01) {
            this.A03.remove(str);
            C22540tY c22540tY = this.A00;
            if (c22540tY != null) {
                c22540tY.A00();
            }
        }
    }

    public void A03(String str, String str2) {
        synchronized (this.A01) {
            if (A05.containsKey(str)) {
                this.A03.put(str, str2);
                C22540tY c22540tY = this.A00;
                if (c22540tY != null) {
                    c22540tY.A00();
                }
            }
        }
    }

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A06;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        HashMap map;
        HashMap map2;
        final Throwable th = c19700oY.A02;
        if (th != null) {
            synchronized (this.A01) {
                map2 = new HashMap(this.A02);
            }
            Iterator itA10 = AnonymousClass001.A10(map2);
            while (itA10.hasNext()) {
                final Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                final String strA0j = AnonymousClass001.A0j(entryA13);
                try {
                    String str = (String) C20570q8.A01().submit(new Callable() { // from class: X.0pE
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Map.Entry entry = entryA13;
                            String str2 = strA0j;
                            try {
                                return ((InterfaceC14010cr) entry.getValue()).AiE();
                            } catch (Throwable th2) {
                                C18960nH.A0L("lacrima", "Failed to apply lazy supplier: %s", th2, str2);
                                AbstractC23000uN.A00().C3q("FbCustomReportDataSupplier", th2, null);
                                return "";
                            }
                        }
                    }).get(750L, TimeUnit.MILLISECONDS);
                    if (str == null) {
                        A02(strA0j);
                    } else {
                        A03(strA0j, str);
                    }
                } catch (Exception e) {
                    AbstractC23000uN.A00().C3q("CustomPropLazySupplier", e, null);
                    A03(AbstractC10760Rg.A0Z(strA0j, "_error"), "timeout");
                }
            }
        }
        synchronized (this.A01) {
            map = new HashMap(this.A03);
        }
        Iterator itA102 = AnonymousClass001.A10(map);
        while (itA102.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA102);
            c19700oY.A0C(AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132));
        }
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
