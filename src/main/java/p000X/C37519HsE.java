package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsE */
/* loaded from: classes8.dex */
public final class C37519HsE extends C4K7 {
    public C42604KDy A00;
    public JQJ A01;
    public String A03;
    public final Map A04 = AnonymousClass001.A0w();
    public ImmutableList A02 = ImmutableList.m410of();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        E e = this.A02.get(i);
        C42604KDy c42604KDy = this.A00;
        EmojiSet emojiSet = (EmojiSet) this.A02.get(i);
        String string = c42604KDy.A00.getString(emojiSet.A00);
        if (c44c instanceof C37575Ht9) {
            ImageView imageView = ((C37575Ht9) c44c).A00;
            imageView.setContentDescription(string);
            imageView.setImageResource(emojiSet.A01);
            if (!(!emojiSet.A00())) {
                MigColorScheme migColorScheme = c42604KDy.A07;
                imageView.setColorFilter(migColorScheme == null ? -16777216 : migColorScheme.B7P(), PorterDuff.Mode.SRC_IN);
            }
        }
        View view = c44c.A0I;
        K08.A00(view, c44c, e, this, 13);
        view.setSelected(Objects.equal(this.A03, String.valueOf(((EmojiSet) this.A02.get(i)).A01)));
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        Context context = this.A00.A00;
        ImageView imageView = new ImageView(context);
        imageView.setBackground(C0DE.A05(context, R.attr._name_removed__res_0x7f04034b, C01903.orca_neue_item_background));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        C37575Ht9 c37575Ht9 = new C37575Ht9(imageView);
        c37575Ht9.A00 = imageView;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int width = viewGroup.getWidth() / this.A02.size();
        View view = c37575Ht9.A0I;
        view.setMinimumWidth(width);
        view.setMinimumHeight(viewGroup.getHeight());
        return c37575Ht9;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A02.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public long getItemId(int i) {
        if (this.A00 == null) {
            return -1L;
        }
        return String.valueOf(((EmojiSet) this.A02.get(i)).A01).hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        if (this.A00 != null) {
            return !((EmojiSet) this.A02.get(i)).A00() ? 1 : 0;
        }
        return 0;
    }
}
