package p000X;

import android.app.ActivityManager;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: X.MtR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48089MtR {
    public ActivityManager A00;
    public MYQ A01;
    public InterfaceC22251AiW A02;
    public volatile WeakHashMap A03;

    public static void A00(C48089MtR c48089MtR) {
        AbstractC93764aE.A0g();
        if (C18N.A1X(C1CO.A08(), 2342165285642980139L)) {
            Iterator itA10 = AnonymousClass001.A10(c48089MtR.A03);
            while (itA10.hasNext()) {
                ((InterfaceC55680Rmh) AnonymousClass001.A13(itA10).getKey()).Any();
            }
        }
    }
}
