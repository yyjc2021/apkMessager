package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.MtH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48080MtH {
    public Integer A00;
    public String A01;
    public List A02;
    public List A03;

    public static ArrayList A00(C101914pP c101914pP, List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayListA0r = C18O.A0r(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C48080MtH c48080MtH = (C48080MtH) it.next();
            arrayListA0r.add(new C5KJ(c101914pP, c48080MtH.A00, c48080MtH.A01, c48080MtH.A03, A00(c101914pP, c48080MtH.A02)));
        }
        return arrayListA0r;
    }
}
