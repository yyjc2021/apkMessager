package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.H5g, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35868H5g implements InterfaceC76263er {
    public final /* synthetic */ MontageViewerFragment A00;

    public C35868H5g(MontageViewerFragment montageViewerFragment) {
        this.A00 = montageViewerFragment;
    }

    @Override // p000X.InterfaceC76263er
    public void C8L() {
        MontageBucket montageBucket;
        MontageCard montageCardA0r;
        String strA00;
        UserKey userKey;
        String str;
        UserKey userKey2;
        MontageViewerFragment montageViewerFragment = this.A00;
        montageViewerFragment.A1U.Bki(C0RG.A01);
        montageViewerFragment.A0a = Long.valueOf(C18P.A0D(montageViewerFragment.A1B));
        C30294EGz c30294EGz = montageViewerFragment.A0E;
        if (c30294EGz == null || (montageBucket = c30294EGz.A03) == null || (montageCardA0r = ECF.A0r(montageBucket)) == null) {
            C18960nH.A0E("MontageViewerFragment", "current montage card is null");
            return;
        }
        montageViewerFragment.A1C.get();
        FbUserSession fbUserSessionA0K = ECF.A0K(montageViewerFragment);
        EIG eigA0m = ((HTL) montageViewerFragment.A1K.get()).A0m(montageViewerFragment.A06, montageCardA0r);
        String str2 = ((FbUserSessionImpl) ECF.A0K(montageViewerFragment)).A02;
        Long l = montageViewerFragment.A0c;
        Long l2 = montageViewerFragment.A0b;
        Long l3 = montageViewerFragment.A0a;
        boolean z = montageViewerFragment.A0h;
        String str3 = montageViewerFragment.A0g;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(fbUserSessionA0K, 0), C18M.A00(1125));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("fb_story_card_id", montageCardA0r.A0G);
            MontageUser montageUser = montageCardA0r.A08;
            String str4 = null;
            if (montageUser != null && (userKey2 = montageUser.A01) != null) {
                str4 = userKey2.f3830id;
            }
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            ECH.A1G(c62112rgA0A, "story_owner", str4, "");
            c62112rgA0A.A7f("viewer_id", str2);
            c62112rgA0A.A6X("composer_opened_timestamp", Long.valueOf(AbstractC93754aD.A09(l)));
            c62112rgA0A.A6X("composer_closed_timestamp", Long.valueOf(AbstractC93754aD.A09(l3)));
            if (str3 == null) {
                str3 = "";
            }
            c62112rgA0A.A7f("composer_opening_interaction", str3);
            c62112rgA0A.A5N("composer_is_closed_with_content", Boolean.valueOf(z));
            ImmutableList immutableListA03 = montageCardA0r.A03();
            C24750yX.A0C(immutableListA03);
            boolean z2 = false;
            if (!(immutableListA03 instanceof Collection) || !immutableListA03.isEmpty()) {
                Iterator<E> it = immutableListA03.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((MontageFeedbackOverlay) it.next()).A08 != null) {
                        z2 = true;
                        break;
                    }
                }
            }
            c62112rgA0A.A5N("has_music_sticker", Boolean.valueOf(z2));
            c62112rgA0A.A7f(AbstractC50862Ofx.A00(47), "");
            c62112rgA0A.A7f("story_owner_type", "friend");
            if (montageUser != null && (userKey = montageUser.A01) != null && (str = userKey.f3830id) != null) {
                str5 = str;
            }
            c62112rgA0A.A7f("media_owner", str5);
            c62112rgA0A.A7f("media_id", eigA0m.A05());
            switch (EIL.A01(eigA0m).intValue()) {
                case 0:
                    strA00 = "PHOTO";
                    break;
                case 1:
                    strA00 = "VIDEO";
                    break;
                case 2:
                    strA00 = "LIVE";
                    break;
                case 3:
                    strA00 = "PLAIN_TEXT";
                    break;
                case 4:
                    strA00 = AbstractC56223RyW.A00(27);
                    break;
                case 5:
                    strA00 = "ASSET3D";
                    break;
                case 6:
                    strA00 = "LINK";
                    break;
                default:
                    strA00 = "ANIMATED_PHOTO";
                    break;
            }
            c62112rgA0A.A7f("media_type", strA00);
            c62112rgA0A.A6X("composer_interacted_timestamp", Long.valueOf(l2 != null ? l2.longValue() : -1L));
            c62112rgA0A.Beo();
        }
        montageViewerFragment.A0c = null;
        montageViewerFragment.A0b = null;
        montageViewerFragment.A0a = null;
        montageViewerFragment.A0h = false;
        montageViewerFragment.A0g = "";
    }

    @Override // p000X.InterfaceC76263er
    public void CUX() {
        MontageViewerFragment montageViewerFragment = this.A00;
        montageViewerFragment.A1U.Bki(C0RG.A00);
        montageViewerFragment.A0c = Long.valueOf(C18P.A0D(montageViewerFragment.A1B));
        montageViewerFragment.A0b = null;
    }
}
