package p000X;

import com.facebook.auth.protocol.GetLoggedInUserGraphQLResult;
import com.facebook.common.util.TriState;
import com.facebook.user.model.User;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.Npu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49521Npu implements C4ZB {
    public final /* synthetic */ C45144LQk A00;

    public C49521Npu(C45144LQk c45144LQk) {
        this.A00 = c45144LQk;
    }

    @Override // p000X.C4ZB
    public Iterable B3O() {
        return Collections.singletonList(new C43S(TriState.UNSET, AbstractC44810L6p.A0F(this.A00.A00), null, null, "getLoggedInUser"));
    }

    @Override // p000X.C4ZB
    public void CIa(Map map) {
        try {
            GetLoggedInUserGraphQLResult getLoggedInUserGraphQLResult = (GetLoggedInUserGraphQLResult) map.get("getLoggedInUser");
            C1CP c1cp = new C1CP();
            c1cp.A02(getLoggedInUserGraphQLResult.A00);
            C45144LQk c45144LQk = this.A00;
            ((C65652yB) c45144LQk.A02.get()).A00();
            ((AnonymousClass497) c45144LQk.A01.get()).Ctk(new User(c1cp));
        } catch (Exception e) {
            C65652yB c65652yB = (C65652yB) this.A00.A02.get();
            e.getCause();
            c65652yB.A00();
        }
    }
}
