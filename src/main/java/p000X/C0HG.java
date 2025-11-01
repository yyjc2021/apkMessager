package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.0HG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HG {
    public final List A02;
    public volatile List A03 = null;
    public final Map A00 = new ConcurrentHashMap();
    public final Map A01 = new ConcurrentHashMap();

    private synchronized ArrayList A00() {
        ArrayList arrayListA0v;
        List list = this.A03;
        if (list == null) {
            List list2 = this.A02;
            list2.size();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (!list2.isEmpty()) {
                C16750iw c16750iw = new C16750iw();
                c16750iw.A00 = "com.facebook.orca";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ArrayList arrayListA04 = c16750iw.A04(list2);
                if (arrayListA04.isEmpty()) {
                    AbstractC16560id.A01("OptimizationRunner", "No valid optimizations created");
                } else {
                    arrayListA04.size();
                    ArrayList arrayListA02 = A02(arrayListA04);
                    ArrayList arrayListA022 = C0HM.A00.A02(arrayListA02);
                    if (arrayListA022.size() != arrayListA02.size()) {
                        AbstractC16560id.A01("OptimizationRunner", "Mismatch in number of matchers and file groups");
                    } else {
                        for (int i = 0; i < arrayListA022.size(); i++) {
                            try {
                                C82663sU c82663sU = (C82663sU) arrayListA022.get(i);
                                AbstractC16590ig abstractC16590ig = (AbstractC16590ig) ((C82663sU) arrayListA04.get(i)).A01;
                                C0HF c0hf = (C0HF) list2.get(i);
                                InterfaceC16580if interfaceC16580if = (InterfaceC16580if) c82663sU.A00;
                                C0HN c0hn = (C0HN) c82663sU.A01;
                                C16770iy c16770iy = new C16770iy();
                                c16770iy.A03 = interfaceC16580if;
                                c16770iy.A00 = c0hn;
                                c16770iy.A01 = abstractC16590ig;
                                c16770iy.A02 = c0hf;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c16770iy);
                            } catch (Exception e) {
                                AbstractC16560id.A02("OptimizationRunner", "Error creating optimization plan: %s", e.getMessage());
                            }
                        }
                        this.A03 = arrayListA0t;
                        arrayListA0t.size();
                        arrayListA0v = AnonymousClass001.A0v(arrayListA0t);
                    }
                }
            }
            this.A03 = arrayListA0t;
            return arrayListA0t;
        }
        AbstractC16560id.A03("OptimizationRunner", "Using cached optimization plans for %d configurations", Integer.valueOf(this.A02.size()));
        arrayListA0v = AnonymousClass001.A0v(list);
        return arrayListA0v;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:5|(3:7|(4:17|(3:23|(0)|(1:57)(1:49))|24|(0)(0))(4:11|(3:13|(0)|(0)(0))|24|(0)(0))|56)(1:48)|25|45|26|(3:52|28|(4:50|30|31|60)(1:61))(4:43|32|55|(3:53|36|(4:54|38|31|60)(3:51|39|59))(1:58))|56|3) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00af, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b0, code lost:
    
        p000X.AbstractC16560id.A02("OptimizationRunner", "Error executing optimization plan: %s", r0.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x000a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ArrayList A03(List list, boolean z) {
        C82663sU c82663sU;
        AbstractC16610ii abstractC16610iiA00;
        Object obj;
        EnumC16780iz enumC16780iz;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C16770iy c16770iy = (C16770iy) it.next();
            if (z) {
                C0HF c0hf = c16770iy.A02;
                boolean z2 = true;
                if (c0hf.A06 && c0hf.A0C) {
                    if (!this.A00.containsKey(c16770iy)) {
                        obj = this.A01.get(c16770iy);
                        enumC16780iz = EnumC16780iz.ENTER_BACKGROUND;
                        if (obj != enumC16780iz) {
                        }
                        if (z2) {
                        }
                    }
                    z2 = false;
                    if (z2) {
                    }
                } else {
                    if (c0hf.A0A && c0hf.A0D && !this.A00.containsKey(c16770iy)) {
                        obj = this.A01.get(c16770iy);
                        enumC16780iz = EnumC16780iz.LOW_MEMORY;
                        if (obj != enumC16780iz) {
                        }
                        if (z2) {
                        }
                    }
                    z2 = false;
                    if (z2) {
                    }
                }
            }
            Map map = this.A00;
            if (!map.containsKey(c16770iy)) {
                try {
                    abstractC16610iiA00 = c16770iy.A01.A00(c16770iy.A00);
                } catch (Exception e) {
                    AbstractC16560id.A02("OptimizationRunner", "Error running optimization: %s", e.getMessage());
                    abstractC16610iiA00 = null;
                }
                if (abstractC16610iiA00 != null) {
                    map.put(c16770iy, abstractC16610iiA00);
                    this.A01.remove(c16770iy);
                    if (abstractC16610iiA00.A00 > 0) {
                        c82663sU = new C82663sU(c16770iy.A02, false);
                        arrayListA0t.add(c82663sU);
                    } else {
                        AbstractC16560id.A01("OptimizationRunner", "Optimization plan executed but processed 0 bytes");
                    }
                }
            } else if (((AbstractC16610ii) map.get(c16770iy)).A00 > 0) {
                c82663sU = new C82663sU(c16770iy.A02, true);
                arrayListA0t.add(c82663sU);
            }
        }
        return arrayListA0t;
    }

    public ArrayList A04(EnumC16780iz enumC16780iz) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA12 = AnonymousClass001.A12(this.A00);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C16770iy c16770iy = (C16770iy) entryA13.getKey();
            C0HF c0hf = c16770iy.A02;
            if (enumC16780iz.ordinal() != 0 ? c0hf.A06 : c0hf.A0A) {
                try {
                    if (((AbstractC16610ii) entryA13.getValue()).A00()) {
                        itA12.remove();
                        arrayListA0t.add(c0hf);
                        this.A01.put(c16770iy, enumC16780iz);
                    } else {
                        AbstractC16560id.A03("OptimizationRunner", "Failed to undo optimization for config: %s", c0hf.A02);
                    }
                } catch (Exception e) {
                    AbstractC16560id.A02("OptimizationRunner", "Error undoing optimization for config %s: %s", c0hf.A02, e.getMessage());
                }
            }
        }
        arrayListA0t.size();
        return arrayListA0t;
    }

    @NeverInline
    public C0HG(List list) {
        this.A02 = AnonymousClass001.A0v(list);
    }

    public static ArrayList A01(C0HG c0hg, boolean z) {
        String str;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = c0hg.A02;
        if (list.isEmpty()) {
            str = "No optimizations found";
        } else {
            list.size();
            ArrayList arrayListA00 = c0hg.A00();
            if (!arrayListA00.isEmpty()) {
                arrayListA00.size();
                arrayListA0t.addAll(c0hg.A03(arrayListA00, z));
                return arrayListA0t;
            }
            str = "No valid optimization plans created";
        }
        AbstractC16560id.A01("OptimizationRunner", str);
        return arrayListA0t;
    }

    public static ArrayList A02(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((C82663sU) it.next()).A00);
        }
        return arrayListA0t;
    }
}
