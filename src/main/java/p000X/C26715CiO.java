package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26715CiO {
    public final InterfaceC36327HOc A00;

    /* JADX WARN: Multi-variable type inference failed */
    public C26715CiO(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C41681s6 c41681s6, C26140CTq c26140CTq, EBN ebn, MigColorScheme migColorScheme, User user, String str) {
        C27997DHt c27997DHt;
        if (str.equals("CommunityMemberActions")) {
            C27997DHt c27997DHt2 = new C27997DHt();
            c27997DHt2.A05 = C1Y9.A02;
            c27997DHt2.A00 = -1;
            c27997DHt2.A09 = C1YE.A01;
            c27997DHt2.A01 = context;
            c27997DHt2.A08 = c26140CTq;
            c27997DHt2.A0B = migColorScheme;
            c27997DHt2.A07 = c41681s6;
            c27997DHt2.A0A = ebn;
            c27997DHt2.A0C = user;
            c27997DHt2.A02 = c0x0;
            c27997DHt2.A03 = lifecycleOwner;
            c27997DHt2.A06 = interfaceC875145m;
            c27997DHt2.A04 = fbUserSession;
            c27997DHt = c27997DHt2;
        } else {
            if (!str.equals("ProfileMoreActions")) {
                throw C18P.A0h(str);
            }
            C27996DHs c27996DHs = new C27996DHs();
            c27996DHs.A05 = C1Y9.A02;
            c27996DHs.A00 = -1;
            c27996DHs.A09 = C1YE.A01;
            c27996DHs.A01 = context;
            c27996DHs.A08 = c26140CTq;
            c27996DHs.A0B = migColorScheme;
            c27996DHs.A07 = c41681s6;
            c27996DHs.A0A = ebn;
            c27996DHs.A0C = user;
            c27996DHs.A02 = c0x0;
            c27996DHs.A03 = lifecycleOwner;
            c27996DHs.A06 = interfaceC875145m;
            c27996DHs.A04 = fbUserSession;
            c27997DHt = c27996DHs;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c27997DHt;
    }
}
