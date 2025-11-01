package p000X;

import androidx.activity.ComponentActivity;
import kotlin.jvm.functions.Function0;

/* renamed from: X.07C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C07C extends C0RQ implements Function0 {
    public final /* synthetic */ ComponentActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07C(ComponentActivity componentActivity) {
        super(0);
        this.this$0 = componentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlin.jvm.functions.Function0
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C53586QPu invoke() {
        ComponentActivity componentActivity = this.this$0;
        return new C53586QPu(componentActivity.reportFullyDrawnExecutor, new C0RR(componentActivity));
    }
}
