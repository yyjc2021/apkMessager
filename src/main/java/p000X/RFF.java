package p000X;

import com.google.protobuf.UnsafeUtil;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RFF implements InterfaceC55836Rqb {
    public static final RFF A00 = new RFF();

    @Override // p000X.InterfaceC55836Rqb
    public boolean Bba(Class messageType) {
        return AbstractC51992PRh.class.isAssignableFrom(messageType);
    }

    @Override // p000X.InterfaceC55836Rqb
    public C52614PqL BkA(Class messageType) {
        if (!AbstractC51992PRh.class.isAssignableFrom(messageType)) {
            throw AbstractC10760Rg.A04("Unsupported message type: ", messageType.getName());
        }
        try {
            Class clsAsSubclass = messageType.asSubclass(AbstractC51992PRh.class);
            Map map = AbstractC51992PRh.A02;
            AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) map.get(clsAsSubclass);
            if (abstractC51992PRh == null) {
                try {
                    AbstractC50865Og0.A1S(clsAsSubclass);
                    abstractC51992PRh = (AbstractC51992PRh) map.get(clsAsSubclass);
                    if (abstractC51992PRh == null) {
                        abstractC51992PRh = (AbstractC51992PRh) ((AbstractC51992PRh) UnsafeUtil.A01(clsAsSubclass)).A0A(C0RG.A0j);
                        if (abstractC51992PRh == null) {
                            throw AbstractC50863Ofy.A0g();
                        }
                        map.put(clsAsSubclass, abstractC51992PRh);
                    }
                } catch (ClassNotFoundException e) {
                    throw AbstractC50863Ofy.A0h("Class initialization cannot fail.", e);
                }
            }
            return (C52614PqL) abstractC51992PRh.A0A(C0RG.A0C);
        } catch (Exception e2) {
            throw C18N.A0r(AbstractC50864Ofz.A14(messageType, "Unable to get message info for "), e2);
        }
    }
}
