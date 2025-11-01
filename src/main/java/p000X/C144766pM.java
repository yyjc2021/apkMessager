package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.6pM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144766pM extends C0RQ implements Function1 {
    public static final C144766pM A00 = new C144766pM();

    public C144766pM() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) obj;
        C24750yX.A0G(interfaceC164647mX, 0);
        String str2 = ((AbstractC187088rA) interfaceC164647mX).A08;
        C130816Dl c130816Dl = (C130816Dl) interfaceC164647mX.B09(C1297669b.A00);
        if (c130816Dl == null || (str = c130816Dl.A01) == null) {
            str = "reply_source_less";
        }
        return AbstractC10760Rg.A0b(str2, str, ':');
    }
}
