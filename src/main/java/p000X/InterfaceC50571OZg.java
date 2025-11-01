package p000X;

import android.view.View;
import com.facebook.stickers.store.StickerStoreFragment;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.OZg */
/* loaded from: classes9.dex */
public interface InterfaceC50571OZg {
    static void A00(StickerStoreFragment stickerStoreFragment, Object[] objArr) {
        stickerStoreFragment.A0C.Cwm(Arrays.asList(objArr));
    }

    static void A01(InterfaceC50571OZg interfaceC50571OZg, JUQ juq) {
        interfaceC50571OZg.Cwm(ImmutableList.m411of((Object) new TitleBarButtonSpec(juq)));
    }

    static void A02(InterfaceC50571OZg interfaceC50571OZg, Object obj, int i) {
        interfaceC50571OZg.D2D(new C46463M2v(obj, i));
    }

    void CwY(View.OnClickListener onClickListener);

    void Cwm(List list);

    void Czd(boolean z);

    void D1u(OV0 ov0);

    void D2D(AbstractC40249J6m abstractC40249J6m);

    void D5Y(int i);

    void D5Z(CharSequence charSequence);

    void D5d(View.OnClickListener onClickListener);
}
