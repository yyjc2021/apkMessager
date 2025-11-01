package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.LDy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44953LDy {
    @NeverInline
    public static final FbUserSession A00(C36624HaZ c36624HaZ) {
        C24750yX.A0G(c36624HaZ, 0);
        return (FbUserSession) A02(c36624HaZ).A00(R.id._name_removed__res_0x7f0b026b);
    }

    @NeverInline
    public static final AbstractC36523HXa A01(C36624HaZ c36624HaZ) {
        C24750yX.A0G(c36624HaZ, 0);
        C118825ig c118825igA02 = c36624HaZ.A03;
        if (c118825igA02 == null) {
            c118825igA02 = A02(c36624HaZ);
        }
        return (AbstractC36523HXa) c118825igA02.A02;
    }

    @NeverInline
    public static final C118825ig A02(C36624HaZ c36624HaZ) {
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig != null) {
            return c118825ig;
        }
        throw AnonymousClass001.A0O();
    }
}
