package p000X;

import com.facebook.common.util.TriState;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.Ghl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34932Ghl implements C4ZB {
    public final /* synthetic */ EXv A00;

    public C34932Ghl(EXv eXv) {
        this.A00 = eXv;
    }

    @Override // p000X.C4ZB
    public Iterable B3O() {
        return ImmutableList.m411of((Object) new C43S(TriState.UNSET, this.A00.A01, null, null, "fetchFacebookEmployeeStatus"));
    }

    @Override // p000X.C4ZB
    public void CIa(Map map) {
        AnonymousClass497 anonymousClass497;
        User userAwz;
        Boolean bool = (Boolean) map.get("fetchFacebookEmployeeStatus");
        if (bool == null || (userAwz = (anonymousClass497 = this.A00.A00).Awz()) == null) {
            return;
        }
        C1CP c1cpA0j = ECH.A0j(userAwz);
        c1cpA0j.A1c = bool.booleanValue();
        anonymousClass497.Ctk(ECF.A11(c1cpA0j));
    }
}
