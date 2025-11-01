package p000X;

import android.text.TextUtils;
import android.view.View;
import com.facebook.fbui.widget.glyph.GlyphButton;

/* loaded from: classes8.dex */
public final class I06 extends GlyphButton {
    public View.OnClickListener A00;
    public C37290Hmc A01;
    public C47743MnS A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03() {
        boolean z;
        C47743MnS c47743MnS = this.A02;
        if (c47743MnS != null) {
            z = TextUtils.isEmpty(c47743MnS.A00.trim());
        }
        setVisibility((this.A03 || z) ? 4 : 0);
    }
}
