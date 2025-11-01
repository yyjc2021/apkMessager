package p000X;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.7d9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159147d9 implements InterfaceC162767jK {
    public String A00 = "invalidContent";
    public Set A01;

    @NeverInline
    public C159147d9(Set set) {
        this.A01 = set;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC162767jK
    public ImmutableMap ACb() {
        ImmutableMap immutableMapM424of;
        Set set = this.A01;
        if (set.isEmpty()) {
            immutableMapM424of = RegularImmutableMap.A03;
        } else {
            immutableMapM424of = ImmutableMap.m424of((Object) this.A00, (Object) C18O.A0j(", ", set, null));
        }
        C24750yX.A0C(immutableMapM424of);
        return immutableMapM424of;
    }
}
