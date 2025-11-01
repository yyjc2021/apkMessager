package p000X;

import java.util.Iterator;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes10.dex */
public final class RXU implements Iterator, C0SI {
    public int A00;
    public final /* synthetic */ SerialDescriptor A01;

    public RXU(SerialDescriptor serialDescriptor) {
        this.A01 = serialDescriptor;
        this.A00 = serialDescriptor.AlP();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 > 0;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        SerialDescriptor serialDescriptor = this.A01;
        int iAlP = serialDescriptor.AlP();
        int i = this.A00;
        this.A00 = i - 1;
        return serialDescriptor.AlO(iAlP - i);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
