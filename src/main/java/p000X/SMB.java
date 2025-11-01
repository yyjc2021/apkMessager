package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import java.util.HashSet;

/* loaded from: classes11.dex */
public final class SMB extends SMD {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(3);
    public final GradientDrawable A00;

    public SMB(GradientDrawable gradientDrawable, View view, NMM nmm) {
        super(view, nmm, gradientDrawable);
        this.A00 = gradientDrawable;
        A03();
        A04();
    }

    public HashSet A01() {
        GradientDrawable gradientDrawable = this.A00;
        if (gradientDrawable.getAlpha() == 0) {
            return null;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ColorStateList color = gradientDrawable.getColor();
        if (color != null) {
            AnonymousClass001.A1J(hashSetA0x, color.getColorForState(((NMM) this).A00.getDrawableState(), color.getDefaultColor()));
            return hashSetA0x;
        }
        int[] colors = gradientDrawable.getColors();
        if (colors == null) {
            return hashSetA0x;
        }
        for (int i : colors) {
            AnonymousClass001.A1J(hashSetA0x, i);
        }
        return hashSetA0x;
    }

    private void A03() {
        NFD nfd = this.A04;
        CallableC59793Txl.A02(nfd, SX7.A09, this, 8);
        CallableC59793Txl.A02(nfd, SX7.A0F, this, 7);
    }

    private void A04() {
        this.A06.add(SUN.BACKGROUND);
    }

    public /* synthetic */ SMB(GradientDrawable gradientDrawable, View view, C59241Tkk c59241Tkk, NMM nmm) {
        this(gradientDrawable, view, nmm);
    }
}
