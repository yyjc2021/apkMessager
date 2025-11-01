package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Map;

/* renamed from: X.1ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38641ll implements InterfaceC76043eP, Serializable {
    public static final long serialVersionUID = 1;
    public Map _localMixIns;
    public final InterfaceC76043eP _overrides = null;

    @NeverInline
    public boolean A00() {
        if (this._localMixIns != null) {
            return true;
        }
        InterfaceC76043eP interfaceC76043eP = this._overrides;
        if (interfaceC76043eP == null) {
            return false;
        }
        if (interfaceC76043eP instanceof C38641ll) {
            return ((C38641ll) interfaceC76043eP).A00();
        }
        return true;
    }

    @Override // p000X.InterfaceC76043eP
    public Class AUU(Class cls) {
        Class clsAUU;
        InterfaceC76043eP interfaceC76043eP = this._overrides;
        if (interfaceC76043eP == null) {
            clsAUU = null;
        } else {
            clsAUU = interfaceC76043eP.AUU(cls);
            if (clsAUU != null) {
                return clsAUU;
            }
        }
        Map map = this._localMixIns;
        return map != null ? (Class) map.get(new RKO(cls)) : clsAUU;
    }
}
