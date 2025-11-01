package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3rS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82103rS extends C0RQ implements Function1 {
    public final /* synthetic */ int $currentThreadPriority;
    public final /* synthetic */ int $originalThreadPriority;
    public final /* synthetic */ int $raisedThreadPriority;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C82103rS(int i, int i2, int i3) {
        super(1);
        this.$originalThreadPriority = i;
        this.$raisedThreadPriority = i2;
        this.$currentThreadPriority = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map map = (Map) obj;
        C24750yX.A0G(map, 0);
        map.put("event", "ResettingAfterExternalModification");
        map.put("originalThreadPriority", String.valueOf(this.$originalThreadPriority));
        map.put("raisedThreadPriority", String.valueOf(this.$raisedThreadPriority));
        map.put("currentThreadPriority", String.valueOf(this.$currentThreadPriority));
        return C0Es.A00;
    }
}
