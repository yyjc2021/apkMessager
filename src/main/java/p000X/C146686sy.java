package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6sy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146686sy {
    @NeverInline
    public static final void A00(Fragment fragment) {
        MusicPickerBottomSheetFragment musicPickerBottomSheetFragmentA00 = MusicPickerBottomSheetFragment.A0K.A00(null, null, C0RG.A0C, C160457fX.A00, C30006E4v.A00, LocationComponentOptions.STALE_STATE_DELAY_MS);
        C0X0 childFragmentManager = fragment.getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        musicPickerBottomSheetFragmentA00.A1c(childFragmentManager);
    }
}
