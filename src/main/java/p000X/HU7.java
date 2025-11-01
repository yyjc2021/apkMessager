package p000X;

import android.content.res.Resources;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class HU7 extends ViewOutlineProvider {

    /* renamed from: $t */
    public final int f2118$t;

    public HU7(int i) {
        this.f2118$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) throws Resources.NotFoundException {
        int width;
        int height;
        int iA0M;
        int i;
        float f;
        int i2;
        switch (this.f2118$t) {
            case 0:
                if (view instanceof S3X) {
                    ViewOutlineProvider viewOutlineProvider = S3X.A0A;
                    Outline outline2 = ((S3X) view).A00;
                    if (outline2 != null) {
                        outline.set(outline2);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                C24750yX.A0K(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                Function2 function2 = AbstractC37240HlW.A01;
                throw AnonymousClass001.A0R("outlineResolver");
            case 2:
                outline.setRect(-10, C24750yX.A0U(view, outline) ? 1 : 0, view.getWidth() + 10, view.getHeight());
                return;
            case 3:
                boolean zA0U = C24750yX.A0U(view, outline);
                width = view.getWidth();
                height = view.getHeight();
                f = 44.0f;
                i2 = zA0U;
                outline.setRoundRect(i2, i2, width, height, f);
                return;
            case 4:
                boolean zA0U2 = C24750yX.A0U(view, outline);
                outline.setRect(zA0U2 ? 1 : 0, zA0U2 ? 1 : 0, view.getWidth(), view.getHeight());
                return;
            case 5:
                boolean zA0U3 = C24750yX.A0U(view, outline);
                width = view.getWidth();
                height = view.getHeight();
                f = 16.0f;
                i2 = zA0U3;
                outline.setRoundRect(i2, i2, width, height, f);
                return;
            case 6:
                boolean zA0U4 = C24750yX.A0U(view, outline);
                width = view.getWidth();
                height = view.getHeight();
                f = 20.0f;
                i2 = zA0U4;
                outline.setRoundRect(i2, i2, width, height, f);
                return;
            case 7:
                boolean zA0U5 = C24750yX.A0U(view, outline);
                width = view.getWidth();
                height = view.getHeight();
                iA0M = view.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
                i = zA0U5;
                f = iA0M;
                i2 = i;
                outline.setRoundRect(i2, i2, width, height, f);
                return;
            case 8:
                boolean zA0U6 = C24750yX.A0U(view, outline);
                width = view.getWidth();
                height = view.getHeight();
                iA0M = C0CS.A00(AbstractC93734aB.A0B(view), 12.0f);
                i = zA0U6;
                f = iA0M;
                i2 = i;
                outline.setRoundRect(i2, i2, width, height, f);
                return;
            case 9:
                boolean zA0U7 = C24750yX.A0U(view, outline);
                outline.setRect(zA0U7 ? 1 : 0, zA0U7 ? 1 : 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 10:
            case 11:
                boolean zA0U8 = C24750yX.A0U(view, outline);
                width = view.getWidth();
                height = view.getHeight();
                iA0M = AbstractC36435HSq.A0M(view);
                i = zA0U8;
                f = iA0M;
                i2 = i;
                outline.setRoundRect(i2, i2, width, height, f);
                return;
            default:
                super.getOutline(view, outline);
                return;
        }
    }
}
