package p000X;

import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GIR {
    public final C273418w A02 = AbstractC165607oQ.A0L();
    public int A00 = 1;
    public HashMap A01 = AnonymousClass001.A0w();

    public static final void A00(GIR gir, String str, String str2, short s) {
        HashMap map = gir.A01;
        Number number = (Number) map.get(str);
        if (number != null) {
            int iIntValue = number.intValue();
            C0M4 c0m4 = gir.A02.A00;
            C18N.A0W(c0m4).markerAnnotate(136984601, iIntValue, "end_status", str2);
            C18N.A0W(c0m4).markerEnd(136984601, iIntValue, s);
            C07260Aa.A02(map).remove(str);
        }
    }
}
