package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E29 extends C0RQ implements Function1 {
    public static final E29 A00 = new E29();

    public E29() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        C80023nd c80023nd = (C80023nd) obj;
        C24750yX.A0G(c80023nd, 0);
        CallModel callModel = (CallModel) c80023nd.A00(CallModel.class);
        if (callModel != null) {
            int i = callModel.inCallState;
            if (Integer.valueOf(i) != null) {
                z = i == 7;
            }
        }
        return Boolean.valueOf(z);
    }
}
