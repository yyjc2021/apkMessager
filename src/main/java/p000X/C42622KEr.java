package p000X;

import android.os.Looper;
import com.facebook.navigation.tabbar.glyph.BadgableGlyphView;

/* renamed from: X.KEr */
/* loaded from: classes8.dex */
public final class C42622KEr implements InterfaceC44314KuZ {
    public final /* synthetic */ BadgableGlyphView A00;

    public C42622KEr(BadgableGlyphView badgableGlyphView) {
        this.A00 = badgableGlyphView;
    }

    @Override // p000X.InterfaceC44314KuZ
    public final void CVY() {
        BadgableGlyphView badgableGlyphView = this.A00;
        if (C24750yX.areEqual(badgableGlyphView.A01, Looper.myLooper())) {
            badgableGlyphView.invalidate();
        } else {
            badgableGlyphView.postInvalidate();
        }
    }
}
