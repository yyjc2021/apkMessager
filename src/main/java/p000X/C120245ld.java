package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.EnumSet;

/* renamed from: X.5ld */
/* loaded from: classes4.dex */
public final class C120245ld {
    public final Context A00;
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C36051h5 A03;
    public final C120215la A04;

    public C120245ld(FbUserSession fbUserSession, Context context) {
        C36041h4 c36041h4;
        int i;
        C120215la c120215la = (C120215la) C272118f.A01(49304);
        this.A04 = c120215la;
        C271818c c271818c = new C271818c(68201);
        this.A02 = c271818c;
        this.A00 = context;
        this.A01 = fbUserSession;
        C272118f.A01(99344);
        boolean zA07 = ((C31351Sk) c271818c.get()).A07(fbUserSession);
        c271818c.get();
        if (zA07) {
            C24750yX.A0G(fbUserSession, 0);
            if (C31351Sk.A05(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322169055234672L))) {
                int iA01 = c120215la.A01(fbUserSession);
                EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A04);
                C24750yX.A0F(enumSetOf);
                c36041h4 = new C36041h4(enumSetOf, iA01);
                i = 99343;
            }
            C24750yX.A0C(contextA00);
            C36051h5 c36051h5 = (C36051h5) AbstractC272018e.A07(contextA00, i);
            c36051h5.A02 = c36041h4;
            this.A03 = c36051h5;
        }
        C24750yX.A0G(fbUserSession, 0);
        boolean zA072 = ((C31351Sk) c271818c.get()).A07(fbUserSession);
        c271818c.get();
        if (zA072) {
            ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322169055169135L);
        }
        int iA012 = c120215la.A01(fbUserSession);
        EnumSet enumSetOf2 = EnumSet.of(EnumC36031h3.A0A);
        if (enumSetOf2 == null) {
            C24750yX.A0F(enumSetOf2);
        }
        c36041h4 = new C36041h4(enumSetOf2, iA012);
        i = 99343;
        Context contextA00 = FbInjector.A02 != null ? FbInjector.A02 : FbInjector.A00();
        C24750yX.A0C(contextA00);
        C36051h5 c36051h52 = (C36051h5) AbstractC272018e.A07(contextA00, i);
        c36051h52.A02 = c36041h4;
        this.A03 = c36051h52;
    }
}
