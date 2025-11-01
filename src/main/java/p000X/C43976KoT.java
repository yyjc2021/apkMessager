package p000X;

import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KoT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43976KoT extends C0RQ implements Function1 {
    public static final C43976KoT A00 = new C43976KoT();

    public C43976KoT() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC44567Kyn interfaceC44567Kyn = (InterfaceC44567Kyn) obj;
        C24750yX.A0G(interfaceC44567Kyn, 0);
        UUID uuidFromString = UUID.fromString("0000FD5F-0000-1000-8000-00805F9B34FB");
        C24750yX.A0C(uuidFromString);
        interfaceC44567Kyn.write(QTK.A01(uuidFromString));
        return C0Es.A00;
    }
}
