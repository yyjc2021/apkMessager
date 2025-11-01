package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* renamed from: X.11n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C255111n extends C0RQ implements Function1 {
    public final /* synthetic */ C11D this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C255111n(C11D c11d) {
        super(1);
        this.this$0 = c11d;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C260413o c260413o = (C260413o) obj;
        C24750yX.A0G(c260413o, 0);
        Context context = this.this$0.A01.getContext();
        if (context != null) {
            return C0H5.A00(context, c260413o.A00);
        }
        throw AnonymousClass001.A0P("Null context");
    }
}
