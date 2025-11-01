package p000X;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.2WP */
/* loaded from: classes2.dex */
public final class C2WP extends C46n {
    public final SerialDescriptor A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2WP(C47R c47r) {
        super(c47r);
        C24750yX.A0G(c47r, 1);
        SerialDescriptor descriptor = c47r.getDescriptor();
        C24750yX.A0G(descriptor, 1);
        this.A00 = new C2WQ(descriptor);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        Collection collection = (Collection) obj;
        C24750yX.A0G(collection, 0);
        return collection instanceof ArrayList ? collection : AnonymousClass001.A0v(collection);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A04(Object obj) {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        return abstractCollection.size();
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A05() {
        return new ArrayList();
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj;
    }

    @Override // p000X.C4F7
    public /* bridge */ /* synthetic */ void A08(Object obj, int i, Object obj2) {
        AbstractList abstractList = (AbstractList) obj;
        C24750yX.A0G(abstractList, 0);
        abstractList.add(i, obj2);
    }

    @Override // p000X.C4F7, p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return this.A00;
    }
}
