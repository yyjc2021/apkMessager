package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Cr7 */
/* loaded from: classes6.dex */
public final class C27233Cr7 {
    public ConcurrentHashMap A00;
    public C0K4 A01;
    public C4D0 A02;

    public static final C07290Ad A00(EnumC28011By enumC28011By, ThreadKey threadKey, C27233Cr7 c27233Cr7) {
        ConcurrentHashMap concurrentHashMap = c27233Cr7.A00;
        final C22608AoS c22608AoS = new C22608AoS(19, threadKey, c27233Cr7, enumC28011By);
        C27338Csx c27338Csx = (C27338Csx) concurrentHashMap.compute(threadKey, new BiFunction() { // from class: X.Dis
            @Override // java.util.function.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return c22608AoS.invoke(obj, obj2);
            }
        });
        if (c27338Csx == null) {
            throw AnonymousClass001.A0O();
        }
        return AbstractC07350Aj.A02(null, c27338Csx.A05, C29056DmN.A00(c27338Csx, new AnonymousClass189((Function2) new C22494AmY(c27338Csx, null, 40), (InterfaceC17500kW) c27338Csx.A06, 1), 10), new C07410As(0L));
    }
}
