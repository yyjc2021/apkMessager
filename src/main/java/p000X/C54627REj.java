package p000X;

/* renamed from: X.REj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54627REj implements InterfaceC55835Rqa {
    public static final C54627REj A00 = new C54627REj();

    @Override // p000X.InterfaceC55835Rqa
    public boolean Bba(Class messageType) {
        return PPK.class.isAssignableFrom(messageType);
    }

    @Override // p000X.InterfaceC55835Rqa
    public C52613PqK Bk9(Class messageType) {
        if (!PPK.class.isAssignableFrom(messageType)) {
            throw AbstractC10760Rg.A04("Unsupported message type: ", messageType.getName());
        }
        try {
            Class clsAsSubclass = messageType.asSubclass(PPK.class);
            PPK ppk = (PPK) PPK.defaultInstanceMap.get(clsAsSubclass);
            if (ppk == null) {
                try {
                    AbstractC50865Og0.A1S(clsAsSubclass);
                    ppk = (PPK) PPK.defaultInstanceMap.get(clsAsSubclass);
                    if (ppk == null) {
                        ppk = (PPK) ((PPK) C54078Qo3.A01(clsAsSubclass)).A0G(C0RG.A0j);
                        if (ppk == null) {
                            throw AbstractC50863Ofy.A0g();
                        }
                        PPK.defaultInstanceMap.put(clsAsSubclass, ppk);
                    }
                } catch (ClassNotFoundException e) {
                    throw AbstractC50863Ofy.A0h("Class initialization cannot fail.", e);
                }
            }
            return (C52613PqK) ppk.A0G(C0RG.A0C);
        } catch (Exception e2) {
            throw C18N.A0r(AbstractC50864Ofz.A14(messageType, "Unable to get message info for "), e2);
        }
    }
}
