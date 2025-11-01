package p000X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import java.util.Collection;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public class C59919Tzs<K, V> extends AbstractC21040qy<K, V> implements PersistentMap<K, V>, C0SI {
    public static final C59919Tzs A02 = new C59919Tzs(TW8.A04, 0);
    public final TW8 A00;
    public final int A01;

    public C59919Tzs(TW8 tw8, int i) {
        this.A00 = tw8;
        this.A01 = i;
    }

    @Override // p000X.AbstractC21040qy
    public int A00() {
        return this.A01;
    }

    @Override // p000X.AbstractC21040qy
    public /* bridge */ /* synthetic */ Collection A01() {
        C59912Tzl c59912Tzl = new C59912Tzl();
        c59912Tzl.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59912Tzl;
    }

    @Override // p000X.AbstractC21040qy
    public final Set A02() {
        U0A u0a = new U0A();
        u0a.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u0a;
    }

    @Override // p000X.AbstractC21040qy
    public /* bridge */ /* synthetic */ Set A03() {
        U0B u0b = new U0B();
        u0b.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u0b;
    }

    public C59919Tzs A04(Object obj, Object obj2) {
        C57123Ses c57123SesA0D = this.A00.A0D(obj, obj2, AnonymousClass001.A03(obj), 0);
        return c57123SesA0D == null ? this : new C59919Tzs(c57123SesA0D.A01, size() + c57123SesA0D.A00);
    }

    @Override // p000X.AbstractC21040qy, java.util.Map
    public boolean containsKey(Object obj) {
        return this.A00.A0L(obj, AnonymousClass001.A03(obj), 0);
    }

    @Override // p000X.AbstractC21040qy, java.util.Map
    public Object get(Object obj) {
        return this.A00.A0K(AnonymousClass001.A03(obj), 0, obj);
    }
}
