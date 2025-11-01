package p000X;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Rhd */
/* loaded from: classes10.dex */
public final class C55423Rhd extends C46n {
    public final SerialDescriptor A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55423Rhd(C47R c47r) {
        super(c47r);
        C24750yX.A0G(c47r, 1);
        SerialDescriptor descriptor = c47r.getDescriptor();
        C24750yX.A0G(descriptor, 1);
        this.A00 = new C55428Rhi(descriptor);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        Collection collection = (Collection) obj;
        C24750yX.A0G(collection, 0);
        return collection instanceof LinkedHashSet ? collection : new LinkedHashSet(collection);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A04(Object obj) {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        return abstractCollection.size();
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A05() {
        return AbstractC165607oQ.A1B();
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj;
    }

    @Override // p000X.C4F7
    public /* bridge */ /* synthetic */ void A08(Object obj, int i, Object obj2) {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        abstractCollection.add(obj2);
    }

    @Override // p000X.C4F7, p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return this.A00;
    }
}
