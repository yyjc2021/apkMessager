package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.Nr5, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49590Nr5 implements HP5 {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ boolean A03;

    public C49590Nr5(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, boolean z) {
        this.A00 = c36624HaZ;
        this.A03 = z;
        this.A02 = interfaceC44543KyP;
        this.A01 = interfaceC44543KyP2;
    }

    @Override // p000X.HP5
    public void C4R() {
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        AbstractC36680HbT.A00(this.A00, AbstractC44812L6r.A0v(), interfaceC44543KyP);
    }

    @Override // p000X.HP5
    public void CZp(ImmutableList immutableList) {
        C36624HaZ c36624HaZ = this.A00;
        String str = ((FbUserSessionImpl) AbstractC44953LDy.A00(c36624HaZ)).A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            User user = (User) c4ggA0e.next();
            if (this.A03) {
                String str2 = user.A17;
                C24750yX.A0C(str2);
                if (str2.contentEquals(str)) {
                }
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("id", user.A17);
            mapA0w.put("name", user.A0a.A00());
            String strA06 = user.A06();
            if (strA06 == null) {
                strA06 = "";
            }
            mapA0w.put("profile_pic_url", strA06);
            arrayListA0t.add(mapA0w);
        }
        AbstractC44813L6s.A17(c36624HaZ, this.A02, arrayListA0t);
    }
}
