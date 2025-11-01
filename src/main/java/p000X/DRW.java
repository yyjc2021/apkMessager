package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.magicwords.creation.longclick.MagicWordsLongClickBottomSheet;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* loaded from: classes6.dex */
public final class DRW implements InterfaceC22004Ae1 {

    /* renamed from: $t */
    public final int f1295$t;
    public final Object A00;
    public final Object A01;

    public DRW(Object obj, Object obj2, int i) {
        this.f1295$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC22004Ae1
    public void CDU(View view) {
        if (this.f1295$t == 0) {
            ((E9W) this.A00).CDV((C28565Dct) this.A01);
            return;
        }
        C26916Clf c26916Clf = (C26916Clf) this.A00;
        MagicWord magicWord = (MagicWord) this.A01;
        CHG chg = MigBottomSheetDialogFragment.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("selected_magic_word", magicWord);
        MagicWordsLongClickBottomSheet magicWordsLongClickBottomSheet = new MagicWordsLongClickBottomSheet();
        magicWordsLongClickBottomSheet.setArguments(bundleA0G);
        magicWordsLongClickBottomSheet.A0x(c26916Clf.A00.getChildFragmentManager(), "magic_words_long_press_fragment_tag");
    }
}
