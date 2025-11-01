package p000X;

import android.widget.ImageView;

/* renamed from: X.ArQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22773ArQ {
    public static final C7n7 A00(ImageView imageView) {
        Object drawable = imageView.getDrawable();
        if (drawable != null) {
            return (C7n7) drawable;
        }
        throw AnonymousClass001.A0P("imageView.drawable is null");
    }
}
