package p000X;

import java.util.Map;

/* renamed from: X.Pt1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52766Pt1 {
    public Map A00;
    public boolean A01;
    public InterfaceC55936Rsn[] A02;

    public InterfaceC55995Rtw A00(AbstractC52332Pkn abstractC52332Pkn) {
        InterfaceC55995Rtw interfaceC55995Rtw = (InterfaceC55995Rtw) this.A00.get(abstractC52332Pkn);
        if (interfaceC55995Rtw != null) {
            return interfaceC55995Rtw;
        }
        throw AnonymousClass001.A0L("Component not available. Did you add specify the dependency or the plugin configuration?");
    }
}
