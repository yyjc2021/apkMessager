package p000X;

/* renamed from: X.Oox, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51265Oox implements InterfaceC55837Rqc {
    public static final C51265Oox A00 = new C51265Oox();

    @Override // p000X.InterfaceC55837Rqc
    public boolean Bba(Class messageType) {
        return AbstractC51181Om7.class.isAssignableFrom(messageType);
    }

    @Override // p000X.InterfaceC55837Rqc
    public C51267Ooz BkB(Class messageType) throws ClassNotFoundException {
        if (!AbstractC51181Om7.class.isAssignableFrom(messageType)) {
            throw AbstractC10760Rg.A04("Unsupported message type: ", messageType.getName());
        }
        try {
            Class clsAsSubclass = messageType.asSubclass(AbstractC51181Om7.class);
            AbstractC51181Om7 abstractC51181Om7 = (AbstractC51181Om7) AbstractC51181Om7.defaultInstanceMap.get(clsAsSubclass);
            if (abstractC51181Om7 == null) {
                try {
                    Class.forName(clsAsSubclass.getName(), true, clsAsSubclass.getClassLoader());
                    abstractC51181Om7 = (AbstractC51181Om7) AbstractC51181Om7.defaultInstanceMap.get(clsAsSubclass);
                    if (abstractC51181Om7 == null) {
                        abstractC51181Om7 = (AbstractC51181Om7) ((AbstractC51181Om7) C51188OmG.A01(clsAsSubclass)).dynamicMethod(PdU.GET_DEFAULT_INSTANCE, null, null);
                        if (abstractC51181Om7 == null) {
                            throw AbstractC50863Ofy.A0g();
                        }
                        AbstractC51181Om7.defaultInstanceMap.put(clsAsSubclass, abstractC51181Om7);
                    }
                } catch (ClassNotFoundException e) {
                    throw AbstractC50863Ofy.A0h("Class initialization cannot fail.", e);
                }
            }
            return (C51267Ooz) abstractC51181Om7.dynamicMethod(PdU.BUILD_MESSAGE_INFO, null, null);
        } catch (Exception e2) {
            throw C18N.A0r(AbstractC50864Ofz.A14(messageType, "Unable to get message info for "), e2);
        }
    }
}
