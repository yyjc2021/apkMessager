package p000X;

import com.google.common.base.Function;

/* loaded from: classes9.dex */
public final class O4B implements Function {
    public static final O4B A00 = new O4B();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Object objBAr;
        InterfaceC50818Oem interfaceC50818OemAaD;
        InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
        if (interfaceC50532OXf == null || (objBAr = interfaceC50532OXf.BAr()) == null) {
            throw new NullPointerException();
        }
        InterfaceC50709Od1 interfaceC50709Od1AoD = ((InterfaceC50605ObL) objBAr).A9g().AoD();
        if (interfaceC50709Od1AoD == null || (interfaceC50818OemAaD = interfaceC50709Od1AoD.AaD()) == null) {
            throw AnonymousClass001.A0L("The authentication information is null.");
        }
        return interfaceC50818OemAaD;
    }
}
