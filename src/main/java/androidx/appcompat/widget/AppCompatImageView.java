package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass524;
import p000X.AnonymousClass527;

/* loaded from: classes8.dex */
public class AppCompatImageView extends ImageView {
    public boolean A00;
    public final AnonymousClass524 A01;
    public final AnonymousClass527 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getResources();
        context.getResources();
        this.A00 = false;
        AnonymousClass524 anonymousClass524A0Y = AbstractC36438HSt.A0Y(this);
        this.A01 = anonymousClass524A0Y;
        anonymousClass524A0Y.A03(attributeSet, i);
        AnonymousClass527 anonymousClass527 = new AnonymousClass527(this);
        this.A02 = anonymousClass527;
        anonymousClass527.A02(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AnonymousClass524 anonymousClass524 = this.A01;
        if (anonymousClass524 != null) {
            anonymousClass524.A00();
        }
        AnonymousClass527 anonymousClass527 = this.A02;
        if (anonymousClass527 != null) {
            anonymousClass527.A00();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return !(this.A02.A01.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AnonymousClass524 anonymousClass524 = this.A01;
        if (anonymousClass524 != null) {
            anonymousClass524.A01();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AnonymousClass524 anonymousClass524 = this.A01;
        if (anonymousClass524 != null) {
            anonymousClass524.A02(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        AnonymousClass527 anonymousClass527 = this.A02;
        if (anonymousClass527 != null) {
            anonymousClass527.A00();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        AnonymousClass527 anonymousClass527 = this.A02;
        if (anonymousClass527 != null && drawable != null && !this.A00) {
            anonymousClass527.A00 = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (anonymousClass527 != null) {
            anonymousClass527.A00();
            if (this.A00) {
                return;
            }
            ImageView imageView = anonymousClass527.A01;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(anonymousClass527.A00);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.A00 = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        AnonymousClass527 anonymousClass527 = this.A02;
        if (anonymousClass527 != null) {
            anonymousClass527.A01(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        AnonymousClass527 anonymousClass527 = this.A02;
        if (anonymousClass527 != null) {
            anonymousClass527.A00();
        }
    }

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
