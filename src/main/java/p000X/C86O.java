package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.86O, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C86O implements InterfaceC22071Af7 {
    public final boolean A00;

    public C86O(boolean z) {
        this.A00 = z;
    }

    @Override // p000X.InterfaceC22071Af7
    public /* bridge */ /* synthetic */ Object AJF(Object obj, List list, Function1 function1) {
        C86F c86f = (C86F) obj;
        C24750yX.A0G(c86f, 0);
        return new C86Z(c86f, this.A00);
    }

    public C86O() {
        this(false);
    }
}
