package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* renamed from: X.O0z, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49847O0z implements InterfaceC44354KvH {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NxS A01;
    public final /* synthetic */ NxS A02;
    public final /* synthetic */ HashMap A03;

    public C49847O0z(FbUserSession fbUserSession, NxS nxS, NxS nxS2, HashMap map) {
        this.A01 = nxS;
        this.A03 = map;
        this.A00 = fbUserSession;
        this.A02 = nxS2;
    }

    @Override // p000X.InterfaceC44354KvH
    public void C38(C58462jc c58462jc) {
        NxS nxS = this.A01;
        C6UO c6uo = nxS.A0B;
        C7BY c7by = c6uo.A00;
        String str = c7by == null ? null : c7by.A04;
        String strA0o = c58462jc.A0o();
        if (strA0o != null) {
            HashMap map = this.A03;
            if (map.get(strA0o) != null && str != null) {
                C10230Ou c10230Ou = (C10230Ou) map.get(strA0o);
                c10230Ou.getClass();
                N3I n3i = new N3I((String) c10230Ou.A00);
                C10230Ou c10230Ou2 = (C10230Ou) map.get(strA0o);
                c10230Ou2.getClass();
                n3i.A02("transaction_id", (String) c10230Ou2.A01);
                n3i.A02("logging_session_id", str);
                ((C44827L7j) nxS.A08.get()).A0B(nxS.A05, n3i.A00());
                MZp mZpA00 = NEc.A00(nxS.A03, "support_action_click");
                mZpA00.A02(ML3.SUPPORT_ACTION);
                c6uo.A06(mZpA00);
                return;
            }
        }
        this.A02.C38(c58462jc);
    }
}
