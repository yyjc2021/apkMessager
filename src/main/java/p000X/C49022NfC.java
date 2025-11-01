package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.stickers.model.StickerPack;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.NfC */
/* loaded from: classes9.dex */
public final class C49022NfC implements C4H3, CallerContextable {
    public static final CallerContext A07 = CallerContext.A08(C49022NfC.class, "sticker_download_manager");
    public static final String __redex_internal_original_name = "StickerDownloadManager";
    public final HashMap A05;
    public final HashMap A06;
    public final C273418w A04 = C273318u.A00(65947);
    public final C273418w A02 = ECF.A0Y();
    public final C49Y A00 = (C49Y) C28231Dh.A01(C18N.A0D(), 65619);
    public final C273418w A03 = C18N.A0L();
    public final C273418w A01 = C273318u.A00(131323);

    public C49022NfC() {
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
        this.A05 = AnonymousClass001.A0w();
        this.A06 = AnonymousClass001.A0w();
    }

    public static final void A00(FbUserSession fbUserSession, C49022NfC c49022NfC, StickerPack stickerPack, boolean z) {
        Intent intentA08;
        AbstractC22359AkK.A1Q(C273418w.A0A(c49022NfC.A03), AbstractC106674zi.A02);
        String str = stickerPack.A0B;
        c49022NfC.A05.remove(str);
        c49022NfC.A06.remove(str);
        if (z) {
            intentA08 = AnonymousClass001.A08("com.facebook.orca.stickers.DOWNLOAD_SUCCESS");
            if (C18P.A1O()) {
                C47848MpJ c47848MpJ = (C47848MpJ) C273418w.A0D(c49022NfC.A01);
                EnumC142416lP enumC142416lP = EnumC142416lP.A04;
                C139266fc c139266fc = (C139266fc) C1C7.A04(fbUserSession, 66663);
                if (c139266fc.A0E(enumC142416lP)) {
                    c139266fc.A09(stickerPack, enumC142416lP);
                }
                EnumC142416lP enumC142416lP2 = EnumC142416lP.A03;
                C139266fc c139266fc2 = (C139266fc) C1C7.A04(fbUserSession, 66663);
                if (c139266fc2.A0E(enumC142416lP2)) {
                    c139266fc2.A09(stickerPack, enumC142416lP2);
                }
                ((C143366n0) c47848MpJ.A00.get()).A00();
            }
        } else {
            intentA08 = AnonymousClass001.A08("com.facebook.orca.stickers.DOWNLOAD_FAILURE");
        }
        intentA08.putExtra("stickerPack", stickerPack);
        c49022NfC.A00.Cur(intentA08);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FbUserSession fbUserSession, StickerPack stickerPack) {
        FbUserSession fbUserSessionA06;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(stickerPack, 1);
        if (A02(stickerPack)) {
            C18960nH.A03(C49022NfC.class, "Can't start download--download for this pack is already in progress.");
            return;
        }
        AbstractC272018e.A05(434);
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.stickers.DOWNLOAD_QUEUED");
        intentA08.putExtra("stickerPack", stickerPack);
        this.A00.Cur(intentA08);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("stickerPack", stickerPack);
        if (C18P.A1O()) {
            ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
            bundleA0G.putParcelable("overridden_viewer_context", viewerContext);
            fbUserSessionA06 = viewerContext != null ? AbstractC165627oS.A0L().A06(viewerContext) : fbUserSession;
        }
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSessionA06, A07, ECH.A0A(this.A04), C18M.A00(918), 1140348154), true);
        C24750yX.A0C(c1ezA00);
        C45190LWk c45190LWk = new C45190LWk(9, stickerPack, this, fbUserSession);
        C273418w.A0J(this.A02, c45190LWk, c1ezA00);
        this.A05.put(stickerPack.A0B, new C475727j(c45190LWk, c1ezA00));
    }

    public final boolean A02(StickerPack stickerPack) {
        C24750yX.A0G(stickerPack, 0);
        return this.A05.get(stickerPack.A0B) != null;
    }

    @Override // p000X.C4H3
    public void AG0() {
        HashMap map = this.A05;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((C475727j) C18N.A0o(it)).A00(true);
        }
        map.clear();
        this.A06.clear();
    }
}
