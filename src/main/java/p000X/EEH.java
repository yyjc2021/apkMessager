package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes7.dex */
public final class EEH {
    public final C56662gH A00 = (C56662gH) C272118f.A01(16824);

    @NeverInline
    public EEH() {
    }

    public C84793wt A00(FbUserSession fbUserSession, CallerContext callerContext, List list) {
        C64352vo c64352voA00 = C64352vo.A00(45);
        c64352voA00.A05(list, "user_fbids");
        A01(c64352voA00);
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        c84793wtA00.A00 = C1CL.A02(fbUserSession);
        c84793wtA00.A01 = callerContext;
        return c84793wtA00;
    }

    public void A01(C84783ws c84783ws) {
        C56662gH c56662gH = this.A00;
        int iA02 = c56662gH.A02(320);
        int iA00 = c56662gH.A00();
        int iA01 = c56662gH.A01();
        ECG.A1F(c84783ws, "profile_pic_large_size", iA02);
        ECG.A1F(c84783ws, "profile_pic_medium_size", iA00);
        ECG.A1F(c84783ws, "profile_pic_small_size", iA01);
    }
}
