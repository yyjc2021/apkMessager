package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import p000X.AbstractC36437HSs;
import p000X.AnonymousClass523;
import p000X.AnonymousClass524;
import p000X.C40873JVz;
import p000X.C40877JWf;
import p000X.HVC;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class AppCompatCheckBox extends CheckBox {
    public C40873JVz A00;
    public final C40877JWf A01;
    public final AnonymousClass524 A02;
    public final HVC A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getResources();
        context.getResources();
        AnonymousClass523.A03(getContext(), this);
        C40877JWf c40877JWf = new C40877JWf();
        c40877JWf.A00 = null;
        c40877JWf.A02 = false;
        c40877JWf.A01 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c40877JWf;
        c40877JWf.A01(attributeSet, i);
        AnonymousClass524 anonymousClass524 = new AnonymousClass524(this);
        this.A02 = anonymousClass524;
        anonymousClass524.A03(attributeSet, i);
        HVC hvc = new HVC(this);
        this.A03 = hvc;
        hvc.A07(attributeSet, i);
        C40873JVz c40873JVz = this.A00;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A00 = c40873JVz;
        }
        c40873JVz.A00(attributeSet, i);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AnonymousClass524 anonymousClass524 = this.A02;
        if (anonymousClass524 != null) {
            anonymousClass524.A00();
        }
        HVC hvc = this.A03;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        C40873JVz c40873JVz = this.A00;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A00 = c40873JVz;
        }
        c40873JVz.A00.A00.A01(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AnonymousClass524 anonymousClass524 = this.A02;
        if (anonymousClass524 != null) {
            anonymousClass524.A01();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AnonymousClass524 anonymousClass524 = this.A02;
        if (anonymousClass524 != null) {
            anonymousClass524.A02(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C40877JWf c40877JWf = this.A01;
        if (c40877JWf != null) {
            if (c40877JWf.A03) {
                c40877JWf.A03 = false;
            } else {
                c40877JWf.A03 = true;
                C40877JWf.A00(c40877JWf);
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A03;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A03;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        C40873JVz c40873JVz = this.A00;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A00 = c40873JVz;
        }
        super.setFilters(c40873JVz.A00.A00.A03(inputFilterArr));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AbstractC36437HSs.A0U(getContext(), i));
    }
}
