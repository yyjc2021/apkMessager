package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1IE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1IE implements C4EG {
    public final C1IC A00;
    public final List A01;
    public final Function0 A02;
    public final Function0 A03;

    public C1IE(C1IC c1ic, List list, Function0 function0, Function0 function02) {
        C24750yX.A0G(list, 2);
        this.A00 = c1ic;
        this.A01 = list;
        this.A02 = function0;
        this.A03 = function02;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1IE(C1IC c1ic, List list, Function0 function0) {
        this(c1ic, list, C1IF.A00, function0);
        C24750yX.A0G(list, 2);
    }
}
