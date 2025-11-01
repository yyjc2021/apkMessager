package p000X;

import android.content.res.Resources;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Hlu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37253Hlu extends ViewOutlineProvider {
    public final /* synthetic */ boolean A00;

    public C37253Hlu(boolean z) {
        this.A00 = z;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        boolean zA0U = C24750yX.A0U(view, outline);
        int width = view.getWidth();
        int height = view.getHeight();
        Resources resources = view.getResources();
        boolean z = this.A00;
        int i = C01882._name_removed__res_0x7f190014;
        if (z) {
            i = 2132344911;
        }
        outline.setRoundRect(zA0U ? 1 : 0, zA0U ? 1 : 0, width, height, resources.getDimensionPixelSize(i));
    }
}
