package p000X;

/* loaded from: classes11.dex */
public final class S52 extends C59919Tzs<AbstractC57231SjI<Object>, U7W<Object>> implements UE0 {
    public static final S52 A00;

    static {
        TW8 tw8 = TW8.A04;
        C24750yX.A0K(tw8, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        A00 = new S52(tw8, 0);
    }

    @Override // p000X.UE0
    public /* bridge */ /* synthetic */ S57 ACp() {
        S57 s57 = new S57();
        s57.A02 = this;
        s57.A04 = new C57378SmI();
        s57.A03 = this.A00;
        s57.A01 = size();
        s57.A00 = this;
        return s57;
    }

    @Override // p000X.UE0
    public S52 CkI(AbstractC57231SjI abstractC57231SjI, U7W u7w) {
        C57123Ses c57123SesA0D = this.A00.A0D(abstractC57231SjI, u7w, abstractC57231SjI.hashCode(), 0);
        return c57123SesA0D == null ? this : new S52(c57123SesA0D.A01, size() + c57123SesA0D.A00);
    }

    @Override // p000X.C59919Tzs, p000X.AbstractC21040qy, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC57231SjI) {
            return super.containsKey(obj);
        }
        return false;
    }

    @Override // p000X.AbstractC21040qy, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof U7W) {
            return super.containsValue(obj);
        }
        return false;
    }

    @Override // p000X.C59919Tzs, p000X.AbstractC21040qy, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof AbstractC57231SjI) {
            return super.get(obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC57231SjI) ? obj2 : super.getOrDefault(obj, obj2);
    }
}
