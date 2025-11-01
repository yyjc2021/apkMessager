package p000X;

import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Aac, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21801Aac extends C0RQ implements Function1 {
    public static final C21801Aac A00 = new C21801Aac();

    public C21801Aac() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        C80023nd c80023nd = (C80023nd) obj;
        C24750yX.A0G(c80023nd, 0);
        Object objA00 = c80023nd.A00(State.class);
        if (objA00 == null) {
            throw AnonymousClass001.A0O();
        }
        int i = ((State) objA00).callState;
        if (i != 4) {
            z = i == 0;
        }
        return Boolean.valueOf(z);
    }
}
