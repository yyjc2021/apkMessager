package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameShareMedia;

/* loaded from: classes9.dex */
public final class Nz1 implements InterfaceC50528OWz {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Nz9 A01;
    public final /* synthetic */ LT8 A02;
    public final /* synthetic */ InstantGameShareMedia A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public Nz1(Context context, Nz9 nz9, LT8 lt8, InstantGameShareMedia instantGameShareMedia, String str, String str2) {
        this.A02 = lt8;
        this.A01 = nz9;
        this.A03 = instantGameShareMedia;
        this.A00 = context;
        this.A04 = str;
        this.A05 = str2;
    }

    @Override // p000X.InterfaceC50528OWz
    public void CXy(C45884Llo c45884Llo) {
        String strA0m;
        if (c45884Llo.A0w() == null) {
            Throwable thA1I = ECF.A1I("Empty share link graphql response");
            NP2 np2 = this.A02.A08;
            if (np2 != null) {
                np2.A0L("share_link_data_fetch_error", "Error fetching shareable link", thA1I);
            }
            this.A01.A01(null, this.A04, this.A05);
            return;
        }
        C45725Lj6 c45725Lj6A0w = c45884Llo.A0w();
        Nz9 nz9 = this.A01;
        String strA0t = c45725Lj6A0w != null ? c45725Lj6A0w.A0t(1500913996) : null;
        InstantGameShareMedia instantGameShareMedia = this.A03;
        nz9.A01(strA0t, this.A04, this.A05);
        if (c45725Lj6A0w == null || (strA0m = c45725Lj6A0w.A0m()) == null) {
            Throwable thA1I2 = ECF.A1I("A required value was empty");
            NP2 np22 = this.A02.A08;
            if (np22 != null) {
                np22.A0L("share_link_data_fetch_error", "Error updating the share link image after creation", thA1I2);
                return;
            }
            return;
        }
        if (this.A02.A0K != null) {
            FbUserSession fbUserSession = nz9.A00;
            C24750yX.A0K(instantGameShareMedia, "null cannot be cast to non-null type com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia");
            C41721JmR.A01(fbUserSession, strA0m, ((InstantGameImageShareMedia) instantGameShareMedia).A00);
        }
    }

    @Override // p000X.InterfaceC50528OWz
    public void onFailure(Throwable th) {
        NP2 np2 = this.A02.A08;
        if (np2 != null) {
            np2.A0L("share_link_data_fetch_error", "Error fetching share link data from graphql", th);
        }
        this.A01.A01(null, this.A04, this.A05);
    }
}
