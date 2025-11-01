package p000X;

import android.os.Bundle;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Cun */
/* loaded from: classes6.dex */
public final class C27421Cun {
    public final MusicPickerBottomSheetFragment A00(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, Integer num, Function0 function0, Function3 function3, long j) {
        C24750yX.A0G(num, 4);
        MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = new MusicPickerBottomSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putLong("arg_snippet_duration_ms", j);
        bundleA0G.putSerializable("arg_original_entrypoint", enumC131656Hr);
        bundleA0G.putSerializable("arg_action_context_button_entrypoint", enumC81693qi);
        bundleA0G.putInt("arg_product", num.intValue());
        musicPickerBottomSheetFragment.setArguments(bundleA0G);
        musicPickerBottomSheetFragment.A0B = function3;
        musicPickerBottomSheetFragment.A0A = function0;
        return musicPickerBottomSheetFragment;
    }
}
