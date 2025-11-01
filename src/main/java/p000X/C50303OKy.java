package p000X;

import java.util.HashMap;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.OKy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50303OKy extends HashMap<String, AnonymousClass581> {
    public static final long serialVersionUID = 1;
    public Locale _locale = Locale.getDefault();

    @Deprecated
    public C50303OKy() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return super.get(((String) obj).toLowerCase(this._locale));
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return super.put(((String) obj).toLowerCase(this._locale), obj2);
    }
}
