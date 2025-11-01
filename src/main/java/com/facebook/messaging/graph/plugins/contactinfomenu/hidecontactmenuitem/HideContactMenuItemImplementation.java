package com.facebook.messaging.graph.plugins.contactinfomenu.hidecontactmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import p000X.AbstractC22352AkD;
import p000X.AbstractC26413Cd4;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C123755sA;
import p000X.C125025uX;
import p000X.C18N;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27755D2q;
import p000X.C27791Ba;
import p000X.C2QP;
import p000X.C2w4;
import p000X.C48U;
import p000X.C78453ki;
import p000X.D0Y;
import p000X.ECE;
import p000X.GBI;
import p000X.N15;

/* loaded from: classes6.dex */
public final class HideContactMenuItemImplementation {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public C2w4 A03;
    public FbUserSession A04;
    public C273418w A05;
    public C48U A06;
    public MontageBucketPreview A07;
    public GBI A08;
    public Note A09;
    public User A0A;
    public String A0B;

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00() throws NumberFormatException {
        String strA00;
        String str;
        C2w4 c2w4;
        String str2;
        MontageBucketPreview montageBucketPreview = this.A07;
        C125025uX c125025uX = montageBucketPreview != null ? new C125025uX(montageBucketPreview) : null;
        Note note = this.A09;
        C123755sA c123755sA = note != null ? new C123755sA(note.A05) : null;
        C48U c48u = this.A06;
        if (c48u != null) {
            long j = 0;
            boolean z = c48u instanceof C78453ki;
            C2QP c2qp = (C2QP) C272118f.A01(67500);
            FbUserSession fbUserSession = this.A04;
            if (z) {
                C78453ki c78453ki = (C78453ki) c48u;
                User userA04 = c78453ki.A04();
                if (userA04 != null && (str2 = userA04.A17) != null) {
                    j = Long.parseLong(str2);
                }
                C2QP.A06(fbUserSession, c78453ki.A02, c123755sA, c125025uX, c2qp, this.A00, j, c78453ki.A09, c78453ki.A0A);
            } else {
                C2QP.A06(fbUserSession, null, c123755sA, c125025uX, c2qp, this.A00, c48u.AxD().A04, false, false);
            }
        }
        C273418w.A0G(this.A05);
        Context context = this.A01;
        User user = this.A0A;
        FbUserSession fbUserSession2 = this.A04;
        C18Q.A0W(context, user, fbUserSession2);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 83291);
        C271918d c271918dA0J2 = AbstractC22352AkD.A0J(context, 147797);
        C27791Ba.A00(context, 83309);
        String str3 = this.A0B;
        switch (str3.hashCode()) {
            case -1573191092:
                strA00 = ECE.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT);
                if (str3.equals(strA00)) {
                    return;
                }
                str = "people_tab";
                C0X0 c0x0 = this.A02;
                int i = this.A00;
                c2w4 = this.A03;
                if (c2w4 != null) {
                    throw C18N.A0j();
                }
                C24750yX.A0G(c0x0, 0);
                c271918dA0J2.get();
                N15 n15 = new N15(context, fbUserSession2, user, 0);
                if (!C273418w.A0B(((C27755D2q) C273318u.A05(context, 83283)).A00).Ac7(C27755D2q.A01, true)) {
                    c271918dA0J.get();
                    D0Y.A00(context, c2w4, fbUserSession2, null, n15, user, str, i);
                    return;
                } else {
                    HideContactNuxFragment hideContactNuxFragmentA00 = AbstractC26413Cd4.A00(c2w4, user, str, i);
                    hideContactNuxFragmentA00.A04 = n15;
                    hideContactNuxFragmentA00.A03 = null;
                    hideContactNuxFragmentA00.A0x(c0x0, "hide_contact_confirmation_nux_fragment");
                    return;
                }
            case -1329370001:
                if (!str3.equals(ECE.A00(169))) {
                    return;
                }
                str = "inbox_tray";
                C0X0 c0x02 = this.A02;
                int i2 = this.A00;
                c2w4 = this.A03;
                if (c2w4 != null) {
                }
                break;
            case 379114192:
                strA00 = ECE.A00(677);
                if (str3.equals(strA00)) {
                }
                break;
            case 468594311:
                if (!str3.equals(ECE.A00(723))) {
                    return;
                }
                GBI gbi = this.A08;
                if (gbi != null) {
                    gbi.A00(C0RG.A0C);
                }
                str = "universal_search";
                C0X0 c0x022 = this.A02;
                int i22 = this.A00;
                c2w4 = this.A03;
                if (c2w4 != null) {
                }
                break;
            case 1852541173:
                if (!str3.equals(ECE.A00(168))) {
                    return;
                }
                str = "inbox_tray";
                C0X0 c0x0222 = this.A02;
                int i222 = this.A00;
                c2w4 = this.A03;
                if (c2w4 != null) {
                }
                break;
            default:
                return;
        }
    }
}
