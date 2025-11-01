package p000X;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.LayerDrawable;
import com.facebook.orca.R;
import com.google.android.material.button.MaterialButton;

/* renamed from: X.JrC */
/* loaded from: classes8.dex */
public final class C41891JrC {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public ColorStateList A07;
    public ColorStateList A08;
    public ColorStateList A09;
    public PorterDuff.Mode A0A;
    public Drawable A0B;
    public LayerDrawable A0C;
    public MaterialButton A0D;
    public C5Z5 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public static C125895wF A00(C41891JrC c41891JrC, boolean z) {
        LayerDrawable layerDrawable = c41891JrC.A0C;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C125895wF) ((LayerDrawable) ((DrawableWrapper) c41891JrC.A0C.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    private InterfaceC44364KvS A01() {
        LayerDrawable layerDrawable = this.A0C;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        int numberOfLayers = this.A0C.getNumberOfLayers();
        LayerDrawable layerDrawable2 = this.A0C;
        return (InterfaceC44364KvS) (numberOfLayers > 2 ? layerDrawable2.getDrawable(2) : layerDrawable2.getDrawable(1));
    }

    public static void A02(C41891JrC c41891JrC) {
        C125895wF c125895wFA00 = A00(c41891JrC, false);
        C125895wF c125895wFA002 = A00(c41891JrC, true);
        if (c125895wFA00 != null) {
            float f = c41891JrC.A06;
            ColorStateList colorStateList = c41891JrC.A09;
            c125895wFA00.A00.A04 = f;
            c125895wFA00.invalidateSelf();
            c125895wFA00.A0B(colorStateList);
            if (c125895wFA002 != null) {
                float f2 = c41891JrC.A06;
                int iA01 = c41891JrC.A0I ? AbstractC41120JcV.A01(c41891JrC.A0D, R.attr._name_removed__res_0x7f04024f) : 0;
                c125895wFA002.A00.A04 = f2;
                c125895wFA002.invalidateSelf();
                c125895wFA002.A0B(ColorStateList.valueOf(iA01));
            }
        }
    }

    public void A03(C5Z5 c5z5) {
        this.A0E = c5z5;
        if (A00(this, false) != null) {
            A00(this, false).D4a(c5z5);
        }
        if (A00(this, true) != null) {
            A00(this, true).D4a(c5z5);
        }
        if (A01() != null) {
            A01().D4a(c5z5);
        }
    }
}
