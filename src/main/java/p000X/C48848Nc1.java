package p000X;

import android.widget.SearchView;
import com.facebook.stickers.store.StickerStoreFragment;

/* renamed from: X.Nc1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48848Nc1 implements SearchView.OnQueryTextListener {
    public final /* synthetic */ StickerStoreFragment A00;

    public C48848Nc1(StickerStoreFragment stickerStoreFragment) {
        this.A00 = stickerStoreFragment;
    }

    @Override // android.widget.SearchView.OnQueryTextListener
    public boolean onQueryTextChange(String str) {
        this.A00.A09.A00(str);
        return true;
    }

    @Override // android.widget.SearchView.OnQueryTextListener
    public boolean onQueryTextSubmit(String str) {
        this.A00.A00.clearFocus();
        return true;
    }
}
