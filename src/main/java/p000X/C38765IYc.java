package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.IYc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38765IYc extends AbstractC42536KBi {
    public FbUserSession A00;
    public AbstractC90674Kz A01;
    public C273418w A02;
    public C37512Hs7 A03;
    public J54 A04;
    public InterfaceC161457h9 A05;
    public MigColorScheme A06;

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB2(ParcelableSecondaryData parcelableSecondaryData) {
        Context context;
        ReqContext reqContextA04 = C03H.A04("MoreDrawerKeyboard", 0);
        try {
            AbstractC29061Hl.A06(this.A00, 115344);
            View view = super.A00;
            if (view != null && (context = view.getContext()) != null) {
                C95N.A01(C72M.A0A, null, AbstractC22358AkJ.A04(context), Integer.MIN_VALUE);
            }
            C37512Hs7 c37512Hs7 = this.A03;
            c37512Hs7.A09 = AbstractC40546JIn.A00;
            c37512Hs7.A07();
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }
}
