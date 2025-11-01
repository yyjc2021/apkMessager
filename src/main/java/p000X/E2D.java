package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E2D extends C0RQ implements Function1 {
    public static final E2D A00 = new E2D();

    public E2D() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C80023nd c80023nd = (C80023nd) obj;
        C24750yX.A0G(c80023nd, 0);
        CallModel callModel = (CallModel) c80023nd.A00(CallModel.class);
        boolean z = false;
        if (callModel != null && callModel.inCallState >= 5) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
