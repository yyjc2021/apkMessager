package p000X;

import android.util.Pair;
import java.util.List;

/* renamed from: X.2aY */
/* loaded from: classes2.dex */
public final class C53842aY {
    public static final /* synthetic */ C53842aY A00 = new C53842aY();

    public static final void A00(C4D3 c4d3, C4D3 c4d32) {
        List<Pair> listAmr;
        if (c4d32 == null || c4d3 == null || (listAmr = c4d3.Amr()) == null) {
            return;
        }
        for (Pair pair : listAmr) {
            Object obj = pair.first;
            C24750yX.A0B(obj);
            Object obj2 = pair.second;
            C24750yX.A0B(obj2);
            c4d32.ClP((C89744Gn) obj2, (String) obj);
        }
    }
}
