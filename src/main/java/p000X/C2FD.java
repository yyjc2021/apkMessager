package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2FD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2FD implements InterfaceC90054Ia {
    public final List A00;

    public C2FD(Set set) {
        this.A00 = new ArrayList(set.size());
        for (Object obj : set) {
            if (obj != null) {
                this.A00.add(obj);
            }
        }
    }

    @Override // p000X.InterfaceC876145y
    public void CMZ(String str, String str2, String str3) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC876145y) list.get(i)).CMZ(str, str2, str3);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onIntermediateChunkStart", e);
            }
        }
    }

    @Override // p000X.InterfaceC876145y
    public void CMb(String str, String str2, Map map) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC876145y) list.get(i)).CMb(str, str2, map);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    @Override // p000X.InterfaceC876145y
    public void CMd(String str, String str2, Throwable th, Map map) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC876145y) list.get(i)).CMd(str, str2, th, map);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // p000X.InterfaceC876145y
    public void CMf(String str, String str2, Map map) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC876145y) list.get(i)).CMf(str, str2, map);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // p000X.InterfaceC876145y
    public void CMh(String str, String str2) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC876145y) list.get(i)).CMh(str, str2);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onProducerStart", e);
            }
        }
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPX(String str) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC90054Ia) list.get(i)).CPX(str);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onRequestCancellation", e);
            }
        }
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPj(C2CD c2cd, String str, Throwable th, boolean z) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC90054Ia) list.get(i)).CPj(c2cd, str, th, z);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onRequestFailure", e);
            }
        }
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPq(C2CD c2cd, Object obj, String str, boolean z) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC90054Ia) list.get(i)).CPq(c2cd, obj, str, z);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onRequestStart", e);
            }
        }
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPs(C2CD c2cd, String str, boolean z) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC90054Ia) list.get(i)).CPs(c2cd, str, z);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onRequestSuccess", e);
            }
        }
    }

    @Override // p000X.InterfaceC876145y
    public void Cbt(String str, String str2, boolean z) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC876145y) list.get(i)).Cbt(str, str2, z);
            } catch (Exception e) {
                AbstractC17300kB.A08("ForwardingRequestListener", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // p000X.InterfaceC876145y
    public boolean Cri(String str) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((InterfaceC876145y) list.get(i)).Cri(str)) {
                return true;
            }
        }
        return false;
    }

    public C2FD(InterfaceC90054Ia... interfaceC90054IaArr) {
        this.A00 = new ArrayList(interfaceC90054IaArr.length);
        for (InterfaceC90054Ia interfaceC90054Ia : interfaceC90054IaArr) {
            if (interfaceC90054Ia != null) {
                this.A00.add(interfaceC90054Ia);
            }
        }
    }
}
