package p000X;

import android.util.Pair;
import java.util.Comparator;

/* renamed from: X.1HJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1HJ implements Comparator {
    public static final C1HJ A00 = new C1HJ();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int iCgI = ((InterfaceC89724Gl) ((Pair) obj).second).CgI();
        int iCgI2 = ((InterfaceC89724Gl) ((Pair) obj2).second).CgI();
        if (iCgI != iCgI2) {
            return iCgI - iCgI2;
        }
        throw AnonymousClass001.A0P("Two plugins with the same ordering provided");
    }
}
