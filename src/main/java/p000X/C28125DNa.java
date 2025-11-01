package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DNa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28125DNa implements InterfaceC30155EAp {
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ B4O A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public C28125DNa(Uri uri, B4O b4o, String str, String str2, String str3, boolean z) {
        this.A01 = b4o;
        this.A03 = str;
        this.A00 = uri;
        this.A02 = str2;
        this.A04 = str3;
        this.A05 = z;
    }

    @Override // p000X.InterfaceC30155EAp
    public void ByR(View view, String str) {
        B4O b4o = this.A01;
        B4O.A01(b4o, "copy_link");
        if (str != null) {
            GSl.A03(b4o.requireContext(), view, AbstractC165627oS.A0o(b4o.A05), str);
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CNY(String str) {
        if (str != null) {
            E9N e9nA0Z = AbstractC22359AkK.A0Z();
            B4O b4o = this.A01;
            ThreadKey threadKey = b4o.A04;
            if (threadKey == null) {
                AbstractC22352AkD.A13();
                throw C0RU.createAndThrow();
            }
            LiveData liveDataAU7 = e9nA0Z.AU7(threadKey);
            liveDataAU7.observe(b4o.getViewLifecycleOwner(), new DGG(liveDataAU7, b4o, this.A02, str, this.A05));
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CPw() throws Resources.NotFoundException {
        B4O b4o = this.A01;
        B4O.A01(b4o, "reset_link_button");
        String str = this.A02;
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        Object objA0l = AbstractC165617oR.A0l(b4o, 66203);
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(b4o, c93784aGA0l);
        AbstractC22355AkG.A14(AbstractC93744aC.A05(b4o), c23061AwOA0V, 2132020407);
        AbstractC22354AkF.A13(AbstractC93744aC.A05(b4o), c23061AwOA0V, 2132020404);
        c23061AwOA0V.A04();
        c23061AwOA0V.A0G(new DBV(str, b4o, 1), AbstractC93744aC.A05(b4o).getString(2132020405));
        DDF.A00(c23061AwOA0V, AbstractC93744aC.A05(b4o).getString(2132020406), b4o, 41);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0V.A0L();
        dialogInterfaceC37358HogA0L.setOnShowListener(new DDM(1, objA0l, dialogInterfaceC37358HogA0L, b4o));
        dialogInterfaceC37358HogA0L.show();
    }

    @Override // p000X.InterfaceC30155EAp
    public void CTL(String str) {
        B4O b4o = this.A01;
        B4O.A01(b4o, "invite_button");
        if (str != null) {
            FbUserSession fbUserSession = b4o.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            Context contextRequireContext = b4o.requireContext();
            FLX flx = FLX.A03;
            String str2 = this.A03;
            GSl.A01(contextRequireContext, this.A00, fbUserSession, flx, null, C18O.A0Z(), str, str2, "messenger", "community_invite_link_screen", this.A02, this.A04, null, false, false);
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CUB(String str) {
        B4O b4o = this.A01;
        B4O.A01(b4o, "share_link_button");
        if (str != null) {
            if (b4o.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            GSl.A04(b4o.requireContext(), str);
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CaJ(boolean z) {
    }
}
