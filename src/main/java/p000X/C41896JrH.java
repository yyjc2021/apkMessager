package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.JrH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41896JrH {
    public final ArtItem A00;
    public final Emoji A01;
    public final Integer A02;
    public final /* synthetic */ C37528HsN A03;

    public C41896JrH(C37528HsN c37528HsN, ArtItem artItem) {
        Integer num;
        this.A03 = c37528HsN;
        if (artItem.A02 != null) {
            num = C0RG.A01;
        } else {
            EnumC39878IwN enumC39878IwN = artItem.A03;
            num = enumC39878IwN != null ? enumC39878IwN == EnumC39878IwN.LOCATION ? C0RG.A0j : C0RG.A0C : artItem.A01 != null ? C0RG.A0Y : C0RG.A0N;
        }
        this.A02 = num;
        this.A00 = artItem;
        this.A01 = null;
    }

    public static void A00(Context context, C37627Hu0 c37627Hu0, Emoji emoji) {
        C37528HsN c37528HsN = (C37528HsN) C28231Dh.A01(context, 114802);
        FbUserSession fbUserSession = c37627Hu0.A05;
        C24750yX.A0G(fbUserSession, 0);
        C37528HsN.A01(fbUserSession, new C41896JrH(c37528HsN, emoji), c37528HsN);
    }

    public boolean equals(Object obj) {
        boolean zAreEqual;
        if (!(obj instanceof C41896JrH)) {
            return false;
        }
        ArtItem artItem = this.A00;
        if (artItem != null) {
            ArtItem artItem2 = ((C41896JrH) obj).A00;
            zAreEqual = artItem2 != null ? C24750yX.areEqual(artItem.A09, artItem2.A09) : false;
        } else {
            zAreEqual = true;
        }
        Emoji emoji = this.A01;
        if (emoji == null) {
            return zAreEqual;
        }
        Emoji emoji2 = ((C41896JrH) obj).A01;
        if (emoji2 != null) {
            return emoji.equals(emoji2);
        }
        return false;
    }

    public int hashCode() {
        return C0CV.A00(this.A00, this.A01);
    }

    public C41896JrH(C37528HsN c37528HsN, Emoji emoji) {
        this.A03 = c37528HsN;
        this.A02 = C0RG.A00;
        this.A01 = emoji;
        this.A00 = null;
    }
}
