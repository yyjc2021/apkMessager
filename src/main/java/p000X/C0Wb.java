package p000X;

import android.view.View;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Wb, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Wb extends C0RQ implements Function1 {
    public final /* synthetic */ Collection $names;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Wb(Collection collection) {
        super(1);
        this.$names = collection;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        return Boolean.valueOf(AbstractC12100Xa.A15(this.$names, ((View) entry.getValue()).getTransitionName()));
    }
}
