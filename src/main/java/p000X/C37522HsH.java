package p000X;

import android.R;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsH */
/* loaded from: classes8.dex */
public final class C37522HsH extends C4K7 {
    public static final J0K A0A;
    public static final int[] A0B;
    public static final int[] A0C;
    public static final int[] A0D;
    public int A00;
    public int A01;
    public C40614JLf A03;
    public Emoji A04;
    public C133596Pk A05;
    public final Resources A06;
    public final InterfaceC44270Ktr A07 = (InterfaceC44270Ktr) C272118f.A01(100729);
    public final InterfaceC77103i2 A09 = (InterfaceC77103i2) C272118f.A01(66287);
    public final List A08 = AnonymousClass001.A0t();
    public J0K A02 = A0A;

    static {
        J0K j0k = new J0K();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0A = j0k;
        A0C = new int[]{R.attr.state_enabled, -16842919, -16842913};
        A0B = new int[]{R.attr.state_pressed};
        A0D = new int[]{R.attr.state_selected};
    }

    public C37522HsH() throws Resources.NotFoundException {
        Resources resources = FbInjector.A00().getResources();
        this.A06 = resources;
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
        this.A01 = dimensionPixelSize;
        this.A00 = dimensionPixelSize;
        A00(this, C0DG.A00(-16089857, 0.3f));
        A0D(true);
    }

    public static void A00(C37522HsH c37522HsH, int i) throws Resources.NotFoundException {
        C133596Pk c133596Pk = new C133596Pk();
        c37522HsH.A05 = c133596Pk;
        int[] iArr = A0C;
        Resources resources = c37522HsH.A06;
        Drawable drawable = resources.getDrawable(C01903.msgr_emoji_background_drawable);
        ((GradientDrawable) drawable.mutate()).setColor(0);
        c133596Pk.addState(iArr, drawable);
        C133596Pk c133596Pk2 = c37522HsH.A05;
        int[] iArr2 = A0B;
        Drawable drawable2 = resources.getDrawable(C01903.msgr_emoji_background_drawable_pressed_or_selected);
        ((GradientDrawable) drawable2.mutate()).setColor(-16089857);
        c133596Pk2.addState(iArr2, drawable2);
        C133596Pk c133596Pk3 = c37522HsH.A05;
        int[] iArr3 = A0D;
        Drawable drawable3 = resources.getDrawable(C01903.msgr_emoji_background_drawable_pressed_or_selected);
        ((GradientDrawable) drawable3.mutate()).setColor(i);
        c133596Pk3.addState(iArr3, drawable3);
        c37522HsH.A07();
    }

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        boolean z = false;
        Emoji emoji = (Emoji) this.A08.get(i);
        AbstractC37596HtV abstractC37596HtV = (AbstractC37596HtV) c44c;
        abstractC37596HtV.A0A(emoji);
        Emoji emoji2 = this.A04;
        if (emoji2 != null && emoji2.A00().equals(emoji.A00())) {
            z = true;
        }
        abstractC37596HtV.A0I.setSelected(z);
        C133596Pk c133596Pk = this.A05;
        if (c133596Pk != null) {
            View view = c44c.A0I;
            Drawable.ConstantState constantState = c133596Pk.getConstantState();
            C06D.A02(constantState);
            view.setBackground(constantState.newDrawable());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x002b  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C44C Byn(ViewGroup viewGroup, int i) {
        GlyphButton glyphButton;
        int i2;
        C44C c37597HtW;
        ViewGroup.LayoutParams layoutParams;
        if (i == 0) {
            glyphButton = (GlyphButton) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0473);
            i2 = 53;
        } else {
            if (i == 1) {
                c37597HtW = this.A07.Byo(viewGroup);
                K0A.A02(c37597HtW.A0I, c37597HtW, this, 27);
                AbstractC882949k abstractC882949k = ((RecyclerView) viewGroup).A0K;
                View view = c37597HtW.A0I;
                layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = abstractC882949k.A1M();
                    view.setLayoutParams(layoutParams);
                }
                layoutParams.width = this.A01;
                layoutParams.height = this.A00;
                return c37597HtW;
            }
            if (i != 2) {
                throw AnonymousClass001.A0P("EmojilikePickerView onCreateViewHolder with unknown view type");
            }
            glyphButton = (GlyphButton) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0474);
            i2 = 54;
        }
        K09.A01(glyphButton, this, i2);
        c37597HtW = new C37597HtW(glyphButton, this);
        AbstractC882949k abstractC882949k2 = ((RecyclerView) viewGroup).A0K;
        View view2 = c37597HtW.A0I;
        layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
        }
        layoutParams.width = this.A01;
        layoutParams.height = this.A00;
        return c37597HtW;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A08.size();
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        return i;
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return 1;
    }
}
