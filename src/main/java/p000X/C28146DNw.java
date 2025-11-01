package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.messaging.msys.thread.customization.theme.creation.CustomThemeCreationFragment;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.threadview.iconpicker.ThreadIconPickerActivity;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.DNw */
/* loaded from: classes6.dex */
public final class C28146DNw implements HQ3 {

    /* renamed from: $t */
    public final int f1260$t;
    public final Object A00;

    public C28146DNw(Object obj, int i) {
        this.f1260$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HQ3
    public void BtK() {
        switch (this.f1260$t) {
            case 2:
                C09Z c09z = (C09Z) this.A00;
                if (c09z.isAdded()) {
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    c09z.A10();
                    break;
                }
                break;
            case 6:
                ((FbFragmentActivity) this.A00).finish();
                break;
        }
    }

    @Override // p000X.HQ3
    public void CJw(List list) {
        C4H6 c4h6;
        switch (this.f1260$t) {
            case 0:
                C24750yX.A0G(list, 0);
                MediaResource mediaResource = (MediaResource) AbstractC12100Xa.A0V(list);
                if (mediaResource != null) {
                    C23339B4j.A02((C23339B4j) this.A00, mediaResource);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(list, 0);
                MediaResource mediaResource2 = (MediaResource) AbstractC12100Xa.A0V(list);
                if (mediaResource2 != null) {
                    C23334B4e.A03((C23334B4e) this.A00, mediaResource2);
                    break;
                }
                break;
            case 2:
                CustomThemeCreationFragment customThemeCreationFragment = (CustomThemeCreationFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                MediaResource mediaResource3 = list != null ? (MediaResource) AbstractC12100Xa.A0V(list) : null;
                if (customThemeCreationFragment.isAdded() && mediaResource3 != null) {
                    if (!C18N.A1X(((C147606uW) C273418w.A0D(customThemeCreationFragment.A05)).A01, 72342281651757618L)) {
                        LithoView lithoViewA1d = customThemeCreationFragment.A1d();
                        C22382Aki c22382Aki = new C22382Aki(customThemeCreationFragment, 37);
                        C24898BnD c24898BnD = new C24898BnD();
                        c24898BnD.A00 = mediaResource3;
                        c24898BnD.A01 = c22382Aki;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoViewA1d.A11(c24898BnD);
                    }
                    Context contextRequireContext = customThemeCreationFragment.requireContext();
                    FbUserSession fbUserSession = customThemeCreationFragment.fbUserSession;
                    SettableFuture settableFutureA0f = C18N.A0f();
                    C27236CrA c27236CrA = (C27236CrA) C273418w.A0D(customThemeCreationFragment.A01);
                    if (mediaResource3.A0R != C5VO.A0G) {
                        Throwable thA0L = AnonymousClass001.A0L("Only photo type is supported");
                        C4H6 fj2 = new FJ2();
                        fj2.setException(thA0L);
                        c4h6 = fj2;
                    } else {
                        C104054tn c104054tn = ((C104034tl) C273418w.A0D(c27236CrA.A00)).A00;
                        C24750yX.A0C(c104054tn);
                        SettableFuture settableFutureA0f2 = C18N.A0f();
                        C273418w.A0E(c27236CrA.A02).execute(new RunnableC50150OEk(c104054tn, c27236CrA, mediaResource3, settableFutureA0f2));
                        c4h6 = settableFutureA0f2;
                    }
                    C28524DcE c28524DcE = new C28524DcE(3, contextRequireContext, fbUserSession, customThemeCreationFragment, settableFutureA0f);
                    C0M4 c0m4 = customThemeCreationFragment.A03.A00;
                    C1E6.A0E(c28524DcE, c4h6, (Executor) c0m4.get());
                    C1E6.A0E(C28534DcO.A00(customThemeCreationFragment, 56), settableFutureA0f, (Executor) c0m4.get());
                    break;
                }
                break;
            case 3:
                if (!list.isEmpty()) {
                    SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) this.A00;
                    swipeableSavedRepliesTrayCreationView.A0A = (MediaResource) C18N.A0p(list);
                    SwipeableSavedRepliesTrayCreationView.A01(AbstractC22358AkJ.A0N(swipeableSavedRepliesTrayCreationView.getContext()), swipeableSavedRepliesTrayCreationView);
                    break;
                }
                break;
            case 4:
                C24750yX.A0G(list, 0);
                MediaResource mediaResource4 = (MediaResource) AbstractC12100Xa.A0V(list);
                if (mediaResource4 != null) {
                    C27854DAh c27854DAh = (C27854DAh) this.A00;
                    c27854DAh.A0F = mediaResource4;
                    C27854DAh.A02(c27854DAh);
                    break;
                }
                break;
            case 5:
                if (!list.isEmpty()) {
                    NuxFragment nuxFragment = (NuxFragment) this.A00;
                    Uri uri = ((MediaResource) C18N.A0p(list)).A0G;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("picture_uri", uri);
                    bundleA0G.putSerializable("back_action", CIY.CAMERA);
                    nuxFragment.A1d(bundleA0G, AbstractC44809L6o.A00(95), "nux_profile_pic_choose_from_gallery");
                    break;
                }
                break;
            default:
                C24750yX.A0G(list, 0);
                ThreadIconPickerActivity.A1A((ThreadIconPickerActivity) this.A00, (MediaResource) list.get(0));
                break;
        }
    }

    @Override // p000X.HQ3
    public void onError() {
        C133746Pz c133746Pz;
        int i;
        switch (this.f1260$t) {
            case 2:
                CustomThemeCreationFragment customThemeCreationFragment = (CustomThemeCreationFragment) this.A00;
                if (customThemeCreationFragment.isAdded()) {
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    C27309CsP c27309CsP = customThemeCreationFragment.A00;
                    if (c27309CsP != null) {
                        ((EEN) C273418w.A0D(c27309CsP.A04.A00)).A00(c27309CsP.A00, 2132021250);
                    }
                    customThemeCreationFragment.A10();
                    return;
                }
                return;
            case 3:
                c133746Pz = (C133746Pz) ((SwipeableSavedRepliesTrayCreationView) this.A00).A06.get();
                i = 2132023214;
                break;
            case 4:
                c133746Pz = (C133746Pz) AbstractC22356AkH.A0m(((C27854DAh) this.A00).A0B, 49494);
                i = 2132023213;
                break;
            case 5:
            default:
                return;
            case 6:
                ((FbFragmentActivity) this.A00).finish();
                return;
        }
        c133746Pz.A02(new C152387Av(i));
    }
}
