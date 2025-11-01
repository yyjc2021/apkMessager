package p000X;

import android.widget.EditText;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;

/* renamed from: X.KHx */
/* loaded from: classes8.dex */
public final class C42703KHx implements InterfaceC22043Aef {
    public final /* synthetic */ GeneratedStickerSearchFragment A00;

    public C42703KHx(GeneratedStickerSearchFragment generatedStickerSearchFragment) {
        this.A00 = generatedStickerSearchFragment;
    }

    @Override // p000X.InterfaceC22043Aef
    public void BvY(String str) {
        C24750yX.A0G(str, 0);
        GeneratedStickerSearchFragment generatedStickerSearchFragment = this.A00;
        ((C27541Cwy) generatedStickerSearchFragment.A0a.getValue()).A00(str);
        EditText editText = generatedStickerSearchFragment.A00;
        if (editText != null) {
            editText.setText(str);
        }
    }
}
