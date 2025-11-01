package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.Aog */
/* loaded from: classes6.dex */
public final class C22620Aog {
    public static final ImmutableMap A02;
    public static final ImmutableMap A03;
    public static final int[] A04 = {-65536, -16776961, -256};
    public final C273418w A00 = C273518x.A00(98518);
    public final C273418w A01 = C273518x.A00(101113);

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put("love", "\u2764\ufe0f");
        builder.put("haha", "\u1f606");
        builder.put("like", "\u1f44d");
        builder.put("wow", "\u1f62e");
        builder.put("sad", "\u1f622");
        builder.put("angry", "\u1f621");
        A02 = builder.build();
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
        builder2.put(new String[]{"\u1f44d", "\u2764\ufe0f", "\u1f606", "\u1f62e", "\u1f622", "\u1f621", "\u1f497"}[6], Integer.valueOf(C01914.solid_small));
        A03 = builder2.build();
    }

    public final int A00(String str) {
        int iIndexOf = A01().indexOf(str);
        if (iIndexOf < 0) {
            return -256;
        }
        return A04[iIndexOf % 3];
    }

    public final ImmutableList A01() {
        Object objA0L;
        long j;
        List listA0t;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A01);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (C18N.A1X(C1CO.A03(), 72342410499269377L)) {
            c0m4A0I.get();
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
            objA0L = C1CO.A03();
            j = 72905360452616648L;
        } else {
            objA0L = AbstractC93744aC.A0L(((C30331EIn) C273418w.A0D(this.A00)).A00);
            j = 36878904190895009L;
        }
        List listA04 = AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(C18O.A0k(objA0L, j), 0);
        if (listA04.isEmpty()) {
            listA0t = C17700kr.A00;
        } else {
            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
            while (listIteratorA0z.hasPrevious()) {
                if (((String) listIteratorA0z.previous()).length() != 0) {
                    listA0t = C18P.A0t(listA04, listIteratorA0z);
                    break;
                }
            }
            listA0t = C17700kr.A00;
        }
        String[] strArrA1b = C18N.A1b(listA0t, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        for (String str : strArrA1b) {
            Object obj = A02.get(str);
            if (obj != null) {
                builderA0x.add(obj);
            }
        }
        return C1C4.A01(builderA0x);
    }
}
