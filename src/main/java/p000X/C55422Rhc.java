package p000X;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Rhc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55422Rhc extends C46n {
    public SerialDescriptor A00;

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        Collection collection = (Collection) obj;
        C24750yX.A0G(collection, 0);
        return collection instanceof HashSet ? collection : C18N.A0y(collection);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A04(Object obj) {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        return abstractCollection.size();
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A05() {
        return AnonymousClass001.A0x();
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
