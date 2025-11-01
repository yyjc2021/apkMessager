package p000X;

import androidx.media3.common.DrmInitData;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qjw */
/* loaded from: classes10.dex */
public abstract class AbstractC53960Qjw {
    public static final Set A00 = Collections.emptySet();

    public static C54266QzL A00(InterfaceC55516Rjh interfaceC55516Rjh) {
        InterfaceC55600RlN interfaceC55600RlN;
        boolean zA02 = AbstractC116625dy.A02(EnumC116615dx.A1t);
        HashMap mapA0w = AnonymousClass001.A0w();
        UUID uuid = AbstractC51151Ol2.A04;
        InterfaceC55600RlN interfaceC55600RlN2 = C54270QzQ.A03;
        C132986Mz c132986Mz = new C132986Mz(-1);
        int[] iArr = new int[0];
        String str = "";
        if (zA02) {
            QzN qzN = new QzN();
            qzN.A00 = "L3";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC116205dI.A01(uuid);
            interfaceC55600RlN = qzN;
        } else {
            AbstractC116205dI.A01(uuid);
            AbstractC116205dI.A01(interfaceC55600RlN2);
            str = "L3";
            interfaceC55600RlN = interfaceC55600RlN2;
        }
        C54266QzL c54266QzL = new C54266QzL();
        AbstractC116205dI.A01(uuid);
        AbstractC116205dI.A07(!AbstractC51151Ol2.A01.equals(uuid), "Use C.CLEARKEY_UUID instead");
        c54266QzL.A0H = uuid;
        c54266QzL.A08 = interfaceC55600RlN;
        c54266QzL.A0A = interfaceC55516Rjh;
        c54266QzL.A0D = mapA0w;
        c54266QzL.A0I = iArr;
        c54266QzL.A0B = c132986Mz;
        c54266QzL.A0C = str;
        c54266QzL.A06 = new C54262QzG(c54266QzL);
        c54266QzL.A07 = new QzH(c54266QzL);
        c54266QzL.A0E = AnonymousClass001.A0t();
        c54266QzL.A0G = Collections.newSetFromMap(new IdentityHashMap());
        c54266QzL.A0F = Collections.newSetFromMap(new IdentityHashMap());
        c54266QzL.A01 = 300000L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54266QzL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.AbstractCollection, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Set] */
    public static C54266QzL A01(C115855cd c115855cd, C6NL c6nl, String str, boolean z, boolean z2, boolean z3) throws C52304PkI {
        ?? A0x;
        List listA00 = QXX.A00(c6nl);
        if (listA00.isEmpty()) {
            A0x = A00;
        } else {
            A0x = AnonymousClass001.A0x();
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                DrmInitData drmInitData = AbstractC54000QlN.A00(listA00, i).A0T;
                if (drmInitData != null) {
                    for (int i2 = 0; i2 < drmInitData.A00; i2++) {
                        DrmInitData.SchemeData schemeData = drmInitData.A02[i2];
                        if (schemeData.A02 != null && schemeData.A03 != null) {
                            A0x.add(schemeData.A02);
                        }
                    }
                }
            }
        }
        Iterator it = A0x.iterator();
        while (it.hasNext()) {
            AbstractC103564sq.A02("DrmSessionManagerHelper", "DRM scheme %s for vid=%s", it.next().toString(), str);
        }
        if (A0x.isEmpty()) {
            AbstractC103564sq.A02("DrmSessionManagerHelper", "Not a protected video for vid=%s", str);
            return null;
        }
        if (!A0x.contains(AbstractC51151Ol2.A04)) {
            C52304PkI c52304PkI = new C52304PkI();
            c52304PkI.reason = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw c52304PkI;
        }
        C54271QzR c54271QzR = new C54271QzR();
        c54271QzR.A01 = str;
        c54271QzR.A00 = c115855cd;
        c54271QzR.A03 = z;
        c54271QzR.A02 = z2;
        c54271QzR.A04 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A00(c54271QzR);
    }

    public static C54266QzL A02(C115855cd c115855cd, String str, boolean z, boolean z2, boolean z3) {
        C54271QzR c54271QzR = new C54271QzR();
        c54271QzR.A01 = str;
        c54271QzR.A00 = c115855cd;
        c54271QzR.A03 = z;
        c54271QzR.A02 = z2;
        c54271QzR.A04 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A00(c54271QzR);
    }
}
