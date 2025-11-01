package p000X;

import com.facebook.messaging.communitymessaging.threadfull.model.ThreadFullnessState;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2N3 */
/* loaded from: classes2.dex */
public final class C2N3 extends C0RQ implements Function0 {
    public static final C2N3 A00 = new C2N3();

    public C2N3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ThreadFullnessState[] threadFullnessStateArrValues = ThreadFullnessState.values();
        int iA00 = C03S.A00(threadFullnessStateArrValues.length);
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        for (ThreadFullnessState threadFullnessState : threadFullnessStateArrValues) {
            linkedHashMap.put(Integer.valueOf(threadFullnessState.value), threadFullnessState);
        }
        return linkedHashMap;
    }
}
