package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.QAz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53298QAz {
    public static final InterfaceC09800Mt A00(SerialDescriptor serialDescriptor) {
        C24750yX.A0G(serialDescriptor, 0);
        if (serialDescriptor instanceof C55095RaC) {
            return ((C55095RaC) serialDescriptor).A01;
        }
        if (serialDescriptor instanceof C55098RaF) {
            return A00(((C55098RaF) serialDescriptor).A02);
        }
        return null;
    }
}
