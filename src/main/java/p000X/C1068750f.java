package p000X;

import java.util.HashMap;

/* renamed from: X.50f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1068750f implements U8X {
    @Override // p000X.U8X
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        String str;
        TLR tlr = ((C58412TDu) obj).A02;
        if (tlr == null || (str = tlr.A0I) == null) {
            return null;
        }
        return new HashMap(tlr.A08.A00).get(str);
    }
}
