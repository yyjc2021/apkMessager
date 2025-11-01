package p000X;

import java.util.List;

/* renamed from: X.2Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51072Ns {
    public static final C51062Nr A00(C51072Ns c51072Ns, C2HB c2hb) {
        InterfaceC44614KzY interfaceC44614KzY;
        if (c2hb != null && (interfaceC44614KzY = c2hb.A02) != null && !(interfaceC44614KzY instanceof C2H8)) {
            if (!(interfaceC44614KzY instanceof C2H3)) {
                throw AnonymousClass001.A0P("Expected root to be a LithoLayoutResult");
            }
            C2H3 c2h3 = (C2H3) interfaceC44614KzY;
            int size = c2h3.A03().A0u.size() - 1;
            if (size < 0) {
                size = 0;
            }
            C51062Nr c51062NrA02 = c51072Ns.A02(c2h3, size, 0, 0, 0, 0);
            if (c51062NrA02 != null) {
                c51062NrA02.A00 = true;
                return c51062NrA02;
            }
        }
        return null;
    }

    public static final List A01(C2H3 c2h3, int i, int i2) {
        C09H c09hA1O = AbstractC16950jO.A1O();
        List list = c2h3.A03;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            C2H3 c2h32 = (C2H3) list.get(i3);
            int size2 = c2h32.A03().A0u.size() - 1;
            if (size2 < 0) {
                size2 = 0;
            }
            C51062Nr c51062NrA02 = C51062Nr.A08.A02(c2h32, size2, c2h3.BPA(i3), c2h3.BPY(i3), i, i2);
            if (c51062NrA02 != null) {
                c09hA1O.add(c51062NrA02);
            }
        }
        return AbstractC16950jO.A1P(c09hA1O);
    }

    public final synchronized C51062Nr A02(C2H3 c2h3, int i, int i2, int i3, int i4, int i5) {
        C29G c29gA03 = c2h3.A03();
        if (!(c2h3 instanceof C2H8)) {
            List list = c29gA03.A0u;
            if (i < list.size()) {
                ((AnonymousClass260) list.get(i)).A05.A0O();
                return new C51062Nr(c2h3, c2h3.A03(), i, i2, i3, i4, i5);
            }
        }
        return null;
    }
}
