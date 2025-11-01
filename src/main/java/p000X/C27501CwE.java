package p000X;

import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.p055ui.music.fragment.MusicStickerViewerPopupBottomSheetFragment;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.lang.ref.WeakReference;

/* renamed from: X.CwE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27501CwE {
    public final WeakReference A00;
    public final /* synthetic */ MontageViewerFragment A01;

    public C27501CwE(MontageViewerFragment montageViewerFragment) {
        this.A01 = montageViewerFragment;
        this.A00 = AbstractC93734aB.A1C(montageViewerFragment);
    }

    public void A00(MontageMusicSticker montageMusicSticker, boolean z) {
        MontageViewerFragment montageViewerFragment = this.A01;
        MessengerStoryViewerLoggerData messengerStoryViewerLoggerDataA0A = MontageViewerFragment.A0A(montageMusicSticker, montageViewerFragment);
        if (messengerStoryViewerLoggerDataA0A != null && montageViewerFragment.A06 != null) {
            ((C34351GJl) C273418w.A0D(((FwR) montageViewerFragment.A1S.get()).A00)).A01(z ? EnumC81693qi.A0F : null, C2KN.A05, C2KO.A04, C2KS.A0V, messengerStoryViewerLoggerDataA0A);
        }
        EGJ egjA0B = MontageViewerFragment.A0B(montageViewerFragment);
        if (egjA0B != null) {
            egjA0B.A1b();
        }
        MessengerStoryViewerLoggerData messengerStoryViewerLoggerDataA0A2 = MontageViewerFragment.A0A(null, montageViewerFragment);
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        C24750yX.A0G(montageMusicSticker, 0);
        MusicStickerViewerPopupBottomSheetFragment musicStickerViewerPopupBottomSheetFragment = new MusicStickerViewerPopupBottomSheetFragment();
        AbstractC22362AkN.A1A(musicStickerViewerPopupBottomSheetFragment, "viewer_logger_data", messengerStoryViewerLoggerDataA0A2, C18N.A17("montage_music_sticker_key", montageMusicSticker));
        montageViewerFragment.A0G = musicStickerViewerPopupBottomSheetFragment;
        AbstractC26430CdL.A00(montageViewerFragment.A0G, montageViewerFragment.getChildFragmentManager());
    }
}
