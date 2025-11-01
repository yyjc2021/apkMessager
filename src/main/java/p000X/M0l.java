package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.contacts.interfaces.model.ContactsUploadVisibility;
import com.facebook.contacts.upload.ContactsUploadRunner;
import com.facebook.messaging.communitymessaging.communityprofile.fragment.ChangeCommunityProfilePictureBottomMenuFragment;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.base.Preconditions;
import com.google.common.collect.RegularImmutableMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class M0l extends AbstractC21295AGb {

    /* renamed from: $t */
    public final int f2779$t;
    public final Object A00;

    public M0l(Object obj, int i) {
        this.f2779$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        switch (this.f2779$t) {
            case 0:
                ((AbstractC879847y) ((ECD) this.A00)).A0U(C18N.A0g());
                break;
            case 2:
                C23358B5e c23358B5e = (C23358B5e) this.A00;
                if (c23358B5e.A1V()) {
                    C0A7 c0a7A0H = AbstractC22360AkL.A0H(c23358B5e);
                    int i = C23358B5e.A08;
                    boolean z = c23358B5e.A03;
                    F0m f0m = new F0m();
                    f0m.setArguments(AbstractC071909t.A00(AbstractC93754aD.A1b(AbstractC22351AkC.A00(10), Boolean.valueOf(z))));
                    c0a7A0H.A0O(f0m, i);
                    c0a7A0H.A06();
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        String str;
        String str2;
        NuxFragment nuxFragment;
        switch (this.f2779$t) {
            case 0:
                ((AbstractC879847y) ((ECD) this.A00)).A0U(AnonymousClass001.A0K());
                return;
            case 1:
                Function0 function0 = ((ChangeCommunityProfilePictureBottomMenuFragment) this.A00).A04;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 2:
                C23358B5e c23358B5e = (C23358B5e) this.A00;
                if (c23358B5e.A1V()) {
                    C0A7 c0a7A0H = AbstractC22360AkL.A0H(c23358B5e);
                    int i = C23358B5e.A08;
                    boolean z = c23358B5e.A03;
                    F0m f0m = new F0m();
                    f0m.setArguments(AbstractC071909t.A00(AbstractC93754aD.A1b(AbstractC22351AkC.A00(10), Boolean.valueOf(z))));
                    c0a7A0H.A0O(f0m, i);
                    c0a7A0H.A06();
                    return;
                }
                return;
            case 3:
                NeueNuxContactImportFragment neueNuxContactImportFragment = (NeueNuxContactImportFragment) this.A00;
                RequestPermissionsConfig requestPermissionsConfig = NeueNuxContactImportFragment.A0N;
                N3U n3u = neueNuxContactImportFragment.A05;
                AbstractC44811L6q.A11(neueNuxContactImportFragment, n3u);
                N3U.A00(n3u, "contact_import_sync_contacts", RegularImmutableMap.A03);
                ((NuxFragment) neueNuxContactImportFragment).A02.A04("contact_import", "contact_importer_upload_sync");
                AbstractC44811L6q.A11(neueNuxContactImportFragment, neueNuxContactImportFragment.A05);
                AbstractC44813L6s.A19(AbstractC93754aD.A0K(), "friend_finder_legal_get_started", AbstractC47219MeS.A00(neueNuxContactImportFragment.A08));
                ContactsUploadRunner contactsUploadRunner = neueNuxContactImportFragment.A02;
                if (contactsUploadRunner != null) {
                    ContactsUploadVisibility contactsUploadVisibility = ContactsUploadVisibility.SHOW;
                    int iIntValue = neueNuxContactImportFragment.A08.intValue();
                    contactsUploadRunner.A02(contactsUploadVisibility, iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? XplatRemoteAsset.UNKNOWN : "connections_tab" : "ccu_qp" : "user_setting" : "nux");
                }
                str = null;
                str2 = "nux_contact_import_turn_on";
                nuxFragment = neueNuxContactImportFragment;
                break;
            case 4:
                PartialNuxCameraFragment partialNuxCameraFragment = (PartialNuxCameraFragment) this.A00;
                AnonymousClass066.A00(partialNuxCameraFragment.A0C);
                AnonymousClass066.A00(partialNuxCameraFragment.A0E);
                partialNuxCameraFragment.A0C.A07(partialNuxCameraFragment.A0E.A03);
                NON non = partialNuxCameraFragment.A0C;
                Preconditions.checkState(non.A0D);
                FbUserSession fbUserSessionA0F = ECI.A0F(non.A04);
                NON.A03(non, C0RG.A06);
                NON.A01(fbUserSessionA0F, non, C0RG.A05);
                NON non2 = partialNuxCameraFragment.A0C;
                Preconditions.checkState(non2.A0D);
                if (non2.A0C) {
                    partialNuxCameraFragment.A08.setVisibility(4);
                    return;
                }
                return;
            case 5:
                str = "action_take_picture";
                str2 = "nux_profile_pic_take_picture";
                nuxFragment = (NuxFragment) this.A00;
                break;
            default:
                F49 f49 = (F49) this.A00;
                C34430GRj c34430GRj = f49.A01;
                if (c34430GRj != null) {
                    boolean z2 = !c34430GRj.A07();
                    C34430GRj c34430GRj2 = f49.A01;
                    if (c34430GRj2 != null) {
                        c34430GRj2.A06(z2);
                        f49.A1d();
                        return;
                    }
                }
                C24750yX.A0O("controller");
                throw C0RU.createAndThrow();
        }
        nuxFragment.A1e(str, str2);
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        switch (this.f2779$t) {
            case 0:
                ((AbstractC879847y) ((ECD) this.A00)).A0U(C18N.A0g());
                return;
            case 1:
            case 3:
            case 5:
            default:
                return;
            case 2:
                C23358B5e c23358B5e = (C23358B5e) this.A00;
                if (c23358B5e.A1V()) {
                    C0A7 c0a7A0H = AbstractC22360AkL.A0H(c23358B5e);
                    int i = C23358B5e.A08;
                    boolean z = c23358B5e.A03;
                    F0m f0m = new F0m();
                    f0m.setArguments(AbstractC071909t.A00(AbstractC93754aD.A1b(AbstractC22351AkC.A00(10), Boolean.valueOf(z))));
                    c0a7A0H.A0O(f0m, i);
                    c0a7A0H.A06();
                    return;
                }
                return;
            case 4:
                for (String str : strArr) {
                    if (str.equals("android.permission.CAMERA")) {
                        PartialNuxCameraFragment partialNuxCameraFragment = (PartialNuxCameraFragment) this.A00;
                        String strA00 = AbstractC22351AkC.A00(667);
                        C93814aK c93814aK = partialNuxCameraFragment.A0F;
                        if (c93814aK != null) {
                            c93814aK.A05(-1);
                        }
                        partialNuxCameraFragment.A1e(null, strA00);
                        return;
                    }
                }
                return;
            case 6:
                F49 f49 = (F49) this.A00;
                C34430GRj c34430GRj = f49.A01;
                if (c34430GRj == null) {
                    C24750yX.A0O("controller");
                    throw C0RU.createAndThrow();
                }
                c34430GRj.A06(false);
                f49.A1d();
                return;
        }
    }
}
