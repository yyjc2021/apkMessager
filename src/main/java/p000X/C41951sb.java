package p000X;

import com.facebook.messaging.analytics.ttrc.surface.msys.event.SyncGroupStatusUpdate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41951sb extends C0RQ implements Function0 {
    public static final C41951sb A00 = new C41951sb();

    public C41951sb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        List list = C41941sa.A06;
        int iA00 = C03S.A00(AnonymousClass177.A1Q(list, 10));
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        for (Object obj : list) {
            linkedHashMap.put(obj, new SyncGroupStatusUpdate(((Number) obj).intValue(), 0, 0L, 0L));
        }
        return new ConcurrentHashMap(linkedHashMap);
    }
}
