package p000X;

import android.view.inputmethod.InputMethodManager;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes6.dex */
public final class DQA implements InterfaceC82773sf {

    /* renamed from: $t */
    public final int f1269$t;
    public final Object A00;

    public DQA(Object obj, int i) {
        this.f1269$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC82773sf
    public final void C6U(boolean z) {
        String str;
        switch (this.f1269$t) {
            case 0:
                if (z) {
                    DHY dhy = (DHY) this.A00;
                    CallerContext callerContext = DHY.A0e;
                    BottomSheetBehavior bottomSheetBehavior = dhy.A0S;
                    if (bottomSheetBehavior != null) {
                        bottomSheetBehavior.A0B(3);
                    }
                    if (dhy.A0Y) {
                        return;
                    }
                    dhy.A0Y = true;
                    dhy.A0N.A00(dhy.A0H, null, dhy.A0V, dhy.A0I == CJ3.A03 ? "overreact_search" : "custom_react_search", "emoji_search_tap", null, null, DHY.A01(dhy), null);
                    return;
                }
                return;
            case 1:
                ((C25049Bpe) this.A00).A01.A01(z);
                return;
            default:
                if (z) {
                    return;
                }
                MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = (MusicPickerBottomSheetFragment) this.A00;
                C27421Cun c27421Cun = MusicPickerBottomSheetFragment.A0K;
                InputMethodManager inputMethodManager = musicPickerBottomSheetFragment.A01;
                if (inputMethodManager == null) {
                    str = "inputMethodManager";
                } else {
                    LithoView lithoView = musicPickerBottomSheetFragment.A04;
                    if (lithoView != null) {
                        AbstractC22359AkK.A1A(lithoView, inputMethodManager);
                        return;
                    }
                    str = "lithoView";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
