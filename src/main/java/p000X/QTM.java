package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QTM {
    @NeverInline
    public static C52609PqG A00(Context context, FbUserSession fbUserSession, List list) {
        C24750yX.A0G(list, 3);
        C52609PqG c52609PqG = new C52609PqG();
        c52609PqG.A00 = context;
        c52609PqG.A01 = fbUserSession;
        c52609PqG.A03 = list;
        c52609PqG.A02 = AbstractC29061Hl.A00(context, fbUserSession, 148324);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52609PqG;
    }
}
