package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cid, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26730Cid {
    public final InterfaceC30158EAs A00;

    /* JADX WARN: Multi-variable type inference failed */
    public C26730Cid(Context context, View view, C0X0 c0x0, AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, C41681s6 c41681s6, ThreadKey threadKey, C27465CvZ c27465CvZ, CKB ckb, CZT czt, User user, String str, List list) {
        C28001DHy c28001DHy;
        if (str.equals("Advanced_Crypto_One_To_One")) {
            C28001DHy c28001DHy2 = new C28001DHy();
            c28001DHy2.A05 = C1Y9.A02;
            c28001DHy2.A08 = C1YE.A01;
            c28001DHy2.A00 = context;
            c28001DHy2.A06 = c41681s6;
            c28001DHy2.A0C = list;
            c28001DHy2.A09 = c27465CvZ;
            c28001DHy2.A07 = threadKey;
            c28001DHy2.A0B = user;
            c28001DHy2.A03 = abstractC89334Eq;
            c28001DHy2.A02 = c0x0;
            c28001DHy2.A0A = czt;
            c28001DHy2.A04 = fbUserSession;
            c28001DHy2.A01 = view;
            c28001DHy = c28001DHy2;
        } else {
            if (!AbstractC22352AkD.A1Z(str)) {
                throw C18P.A0h(str);
            }
            C28002DHz c28002DHz = new C28002DHz();
            c28002DHz.A05 = C1Y9.A02;
            c28002DHz.A08 = C1YE.A01;
            c28002DHz.A00 = context;
            c28002DHz.A06 = c41681s6;
            c28002DHz.A0D = list;
            c28002DHz.A09 = c27465CvZ;
            c28002DHz.A07 = threadKey;
            c28002DHz.A0C = user;
            c28002DHz.A03 = abstractC89334Eq;
            c28002DHz.A02 = c0x0;
            c28002DHz.A0B = czt;
            c28002DHz.A0A = ckb;
            c28002DHz.A04 = fbUserSession;
            c28002DHz.A01 = view;
            c28001DHy = c28002DHz;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c28001DHy;
    }
}
