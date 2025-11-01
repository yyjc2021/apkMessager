package p000X;

import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8Bi */
/* loaded from: classes5.dex */
public final class C174178Bi extends C0RQ implements Function1 {
    public static final C174178Bi A00 = new C174178Bi();

    public C174178Bi() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        boolean z = false;
        State stateA0j = AbstractC165637oT.A0j(AbstractC79973nY.A02(str));
        if (stateA0j != null) {
            int i = stateA0j.callState;
            if (Integer.valueOf(i) != null && (i == 1 || i == 2 || i == 3)) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
