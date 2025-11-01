package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import java.util.EnumSet;

/* renamed from: X.1h2 */
/* loaded from: classes2.dex */
public final class C36021h2 {
    public static final C36051h5 A00() {
        EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A0F, EnumC36031h3.A0C);
        C24750yX.A0F(enumSetOf);
        C36041h4 c36041h4 = new C36041h4(enumSetOf, 60);
        C36051h5 c36051h5 = (C36051h5) C18N.A0n(C18N.A0D(), 99343);
        c36051h5.A02 = c36041h4;
        return c36051h5;
    }

    public static final C36051h5 A01(int i) {
        EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A0D);
        C24750yX.A0F(enumSetOf);
        C36041h4 c36041h4 = new C36041h4(enumSetOf, i);
        C36051h5 c36051h5 = (C36051h5) C18N.A0n(C18N.A0D(), 99343);
        c36051h5.A02 = c36041h4;
        return c36051h5;
    }

    public static final C36051h5 A02(EnumSet enumSet, int i, boolean z) {
        C36041h4 c36041h4 = new C36041h4(enumSet, i, z);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C36051h5 c36051h5 = (C36051h5) AbstractC272018e.A08(contextA00, null, 99343);
        c36051h5.A02 = c36041h4;
        return c36051h5;
    }

    public final C36051h5 A03(FbUserSession fbUserSession, ImmutableList immutableList, int i) {
        C24750yX.A0G(fbUserSession, 0);
        EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A0B);
        if (enumSetOf == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        C36041h4 c36041h4 = new C36041h4(enumSetOf, i);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C36051h5 c36051h5 = (C36051h5) AbstractC272018e.A08(contextA00, null, 99343);
        c36051h5.A02 = c36041h4;
        ((C57082h2) c36051h5.A0K.A00.get()).A00 = immutableList;
        return c36051h5;
    }

    public final C36051h5 A04(ImmutableList immutableList, int i) {
        EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A0B);
        if (enumSetOf == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        C36041h4 c36041h4 = new C36041h4(enumSetOf, i);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C36051h5 c36051h5 = (C36051h5) AbstractC272018e.A08(contextA00, null, 99343);
        c36051h5.A02 = c36041h4;
        c36051h5.A0C(immutableList);
        return c36051h5;
    }
}
