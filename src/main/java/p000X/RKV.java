package p000X;

import java.util.Iterator;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes10.dex */
public final class RKV implements Iterable, C0SI {
    public final /* synthetic */ SerialDescriptor A00;

    public RKV(SerialDescriptor serialDescriptor) {
        this.A00 = serialDescriptor;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new RXU(this.A00);
    }
}
