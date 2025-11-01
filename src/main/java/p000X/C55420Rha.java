package p000X;

import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Rha, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55420Rha extends C4F7 {
    public final InterfaceC09800Mt A00;
    public final SerialDescriptor A01;

    public C55420Rha(InterfaceC09800Mt interfaceC09800Mt, C47R c47r) {
        super(c47r);
        this.A00 = interfaceC09800Mt;
        SerialDescriptor descriptor = c47r.getDescriptor();
        C24750yX.A0G(descriptor, 1);
        this.A01 = new C55426Rhg(descriptor);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        Object[] objArr = (Object[]) obj;
        C24750yX.A0G(objArr, 0);
        return objArr.length;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        Object[] objArr = (Object[]) obj;
        C24750yX.A0G(objArr, 0);
        List listAsList = Arrays.asList(objArr);
        C24750yX.A0C(listAsList);
        return AnonymousClass001.A0v(listAsList);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A04(Object obj) {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        return abstractCollection.size();
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A05() {
        return AnonymousClass001.A0t();
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A06(Object obj) throws NegativeArraySizeException {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        InterfaceC09800Mt interfaceC09800Mt = this.A00;
        C24750yX.A0G(interfaceC09800Mt, 1);
        Object objNewInstance = Array.newInstance((Class<?>) AbstractC069308o.A00(interfaceC09800Mt), abstractCollection.size());
        C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = abstractCollection.toArray((Object[]) objNewInstance);
        C24750yX.A0C(array);
        return array;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Iterator A07(Object obj) {
        Object[] objArr = (Object[]) obj;
        C24750yX.A0G(objArr, 0);
        return new C09U(objArr);
    }

    @Override // p000X.C4F7
    public /* bridge */ /* synthetic */ void A08(Object obj, int i, Object obj2) {
        AbstractList abstractList = (AbstractList) obj;
        C24750yX.A0G(abstractList, 0);
        abstractList.add(i, obj2);
    }

    @Override // p000X.C4F7, p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return this.A01;
    }
}
