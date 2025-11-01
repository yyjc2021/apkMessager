package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.PinSetupViewData$fragmentResult$1;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0O {
    /* JADX WARN: Removed duplicated region for block: B:15:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C27856DAm A00(Context context, FbUserSession fbUserSession, C27535Cwr c27535Cwr) {
        boolean z;
        C18P.A1J(fbUserSession, c27535Cwr);
        C27856DAm c27856DAm = new C27856DAm();
        c27856DAm.A02 = fbUserSession;
        c27856DAm.A00 = context;
        c27856DAm.A0C = c27535Cwr;
        c27856DAm.A01 = CL3.A05;
        c27856DAm.A0A = AbstractC22354AkF.A0M();
        c27856DAm.A09 = AbstractC22354AkF.A0F();
        c27856DAm.A0B = AbstractC29061Hl.A00(context, fbUserSession, 163995);
        c27856DAm.A07 = AbstractC29061Hl.A00(context, fbUserSession, 82320);
        c27856DAm.A06 = AbstractC29061Hl.A00(context, fbUserSession, 82163);
        c27856DAm.A08 = AbstractC22363AkO.A0G(fbUserSession);
        c27856DAm.A04 = AbstractC22352AkD.A0D(ViewState.NoError.A00);
        c27856DAm.A05 = AbstractC22352AkD.A0D(false);
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        c27856DAm.A0J = c0vwA00;
        c27856DAm.A03 = AbstractC22352AkD.A0D(0);
        C0VW c0vwA10 = AbstractC22352AkD.A10(0);
        c27856DAm.A0K = c0vwA10;
        c27856DAm.A0D = (C27130CpM) C272118f.A01(82197);
        c27856DAm.A0E = AbstractC22359AkK.A0a();
        c27856DAm.A0H = "";
        c27856DAm.A0G = "";
        C21y c21y = (C21y) C273418w.A0D(c27856DAm.A06);
        C21y.A04(c21y);
        if (c21y.A02.getValue() == EnumC463221z.A02) {
            z = c27535Cwr.A03 ? false : true;
        }
        c27535Cwr.A00 = z;
        c27856DAm.A0I = C0BB.A01(new PinSetupViewData$fragmentResult$1(null), c0vwA00, c0vwA10);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27856DAm;
    }
}
