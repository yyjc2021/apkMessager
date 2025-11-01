package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.platform.common.action.PlatformAppCall;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.share.model.OpenGraphShareItemData;
import com.facebook.share.model.ShareItem;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F2t extends AbstractC46385LzD {
    public FbUserSession A00;
    public C34058G2j A01;
    public FAV A02;

    @Override // p000X.AbstractC46385LzD
    public Intent A00(Intent intent, FbUserSession fbUserSession) {
        String str;
        String str2;
        FAV fav = this.A02;
        PlatformAppCall platformAppCall = ((AbstractC48668NFv) fav).A01;
        if (platformAppCall != null) {
            str = platformAppCall.A01;
            str2 = platformAppCall.A04;
        } else {
            str = null;
            str2 = null;
        }
        ComposerAppAttribution composerAppAttribution = new ComposerAppAttribution(null, str, this.A06, null, str2);
        C34058G2j c34058G2j = this.A01;
        C54035Qmg c54035Qmg = (C54035Qmg) C273418w.A0D(c34058G2j.A01);
        Context context = c34058G2j.A00;
        C2L6 c2l6 = fav.A01;
        if (c2l6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str3 = fav.A02;
        if (str3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str4 = fav.A03;
        if (str4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GS5 gs5 = new GS5(context, c54035Qmg, c2l6, str3, str4);
        try {
            gs5.A04();
            String str5 = composerAppAttribution.A04;
            String str6 = str5 != null ? str5 : null;
            if (!gs5.A01) {
                throw AnonymousClass001.A0P("OpenGraphRequest::validate was not called.");
            }
            Uri uri = gs5.A00;
            String string = uri != null ? uri.toString() : null;
            C2L6 c2l62 = fav.A01;
            Preconditions.checkNotNull(c2l62);
            c2l62._children.remove("place");
            String string2 = c2l62.toString();
            String str7 = fav.A02;
            String str8 = fav.A03;
            OpenGraphShareItemData openGraphShareItemData = new OpenGraphShareItemData();
            openGraphShareItemData.A02 = string2;
            openGraphShareItemData.A00 = str7;
            openGraphShareItemData.A01 = str8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            intent.putExtra("ShareType", "ShareType.openGraph");
            intent.putExtra("attribution", composerAppAttribution);
            ShareItem shareItem = new ShareItem();
            shareItem.A08 = null;
            shareItem.A06 = str6;
            shareItem.A07 = null;
            shareItem.A03 = string;
            shareItem.A02 = null;
            shareItem.A05 = null;
            shareItem.A04 = null;
            shareItem.A09 = false;
            shareItem.A00 = composerAppAttribution;
            shareItem.A01 = openGraphShareItemData;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            intent.putExtra("share", shareItem);
            return intent;
        } catch (FQB e) {
            PlatformAppCall platformAppCall2 = ((AbstractC48668NFv) fav).A01;
            C24750yX.A0G(platformAppCall2, 0);
            Throwable cause = e.getCause();
            if (cause != null) {
                A03(N6I.A01(platformAppCall2, e.getMessage(), cause));
                return null;
            }
            A03(N6I.A00(((AbstractC48668NFv) fav).A01, "ApplicationError", e.getMessage()));
            return null;
        }
    }

    @Override // p000X.AbstractC46385LzD
    public String A01() {
        return "ogshare";
    }

    @Override // p000X.AbstractC46385LzD
    public String A02() {
        return "messenger_og_dialog";
    }
}
