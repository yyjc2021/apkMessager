package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonArray;

/* renamed from: X.RiG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55460RiG extends AbstractC55432Rhm {
    public int A00;
    public int A01;
    public JsonArray A02;

    @Override // p000X.InterfaceC56098Rvo
    public int AMp(SerialDescriptor serialDescriptor) {
        int i = this.A00;
        if (i >= this.A01 - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.A00 = i2;
        return i2;
    }
}
