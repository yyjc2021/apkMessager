package p000X;

import android.text.TextUtils;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Predicate;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2yC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65662yC implements Predicate {

    /* renamed from: $t */
    public final int f288$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C65662yC(Object obj, Object obj2, int i) {
        this.f288$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        if (this.f288$t != 0) {
            return !this.A01.equals(obj);
        }
        C28051Cd c28051Cd = AbstractC56222fA.A0K;
        C19F c19f = (C19F) ((FbSharedPreferences) obj);
        C24750yX.A0G(c28051Cd, 1);
        String strA3Y = c19f.A3Y(c28051Cd, "");
        C28051Cd c28051Cd2 = AbstractC56222fA.A0J;
        C24750yX.A0G(c28051Cd2, 1);
        String strA3Y2 = c19f.A3Y(c28051Cd2, "");
        if (TextUtils.isEmpty(strA3Y) || TextUtils.isEmpty(strA3Y2)) {
            return false;
        }
        C28051Cd c28051Cd3 = AbstractC56222fA.A0L;
        C24750yX.A0G(c28051Cd3, 1);
        ((C1F2) this.A01).A00(strA3Y, strA3Y2, c19f.BGH(c28051Cd3));
        return true;
    }
}
