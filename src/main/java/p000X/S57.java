package p000X;

import androidx.compose.runtime.PersistentCompositionLocalMap;

/* loaded from: classes11.dex */
public final class S57 extends U00<AbstractC57231SjI<Object>, U7W<Object>> implements PersistentCompositionLocalMap.Builder, InterfaceC21290rP {
    public S52 A00;

    public /* bridge */ /* synthetic */ S52 A05() {
        TW8 tw8 = this.A03;
        S52 s52 = this.A00;
        if (tw8 != s52.A00) {
            this.A04 = new C57378SmI();
            s52 = new S52(tw8, size());
        }
        this.A00 = s52;
        return s52;
    }

    @Override // p000X.U00, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC57231SjI) {
            return super.containsKey(obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof U7W) {
            return super.containsValue(obj);
        }
        return false;
    }

    @Override // p000X.U00, java.util.AbstractMap, java.util.Map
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

    @Override // p000X.U00, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (obj instanceof AbstractC57231SjI) {
            return super.remove(obj);
        }
        return null;
    }
}
