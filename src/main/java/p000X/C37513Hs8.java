package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.redrawable.ReDrawableDebugActivity;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hs8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37513Hs8 extends C4K7 {
    public final /* synthetic */ ReDrawableDebugActivity A00;

    public C37513Hs8(ReDrawableDebugActivity reDrawableDebugActivity) {
        this.A00 = reDrawableDebugActivity;
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C39261Ikj c39261Ikj = (C39261Ikj) c44c;
        List list = C44C.A0J;
        ImageViewWithAspectRatio imageViewWithAspectRatio = c39261Ikj.A01;
        Context context = imageViewWithAspectRatio.getContext();
        if (i == 0) {
            AbstractC1286864n.A05(imageViewWithAspectRatio, HTG.A01(InterfaceC84623wX.A02, AbstractC165607oQ.A0E()), new C5M2(this.A00.A05.A06(context, EnumC40079Izt.SIZE_24, EnumC40081Izv.OUTLINE, "app-componentkit")), CallerContext.A0B("ReDrawableDebugActivity"));
            return;
        }
        ReDrawableDebugActivity reDrawableDebugActivity = this.A00;
        C40162J3b c40162J3b = (C40162J3b) reDrawableDebugActivity.A07.get(i - 1);
        if (reDrawableDebugActivity.A01) {
            AbstractC1286864n.A01(C0CP.A00(c40162J3b.A00), imageViewWithAspectRatio, HTG.A01(InterfaceC84623wX.A02, AbstractC165607oQ.A0E()), CallerContext.A0B("ReDrawableDebugActivity"));
        } else {
            Drawable drawableA01 = AbstractC125515vV.A01(context.getDrawable(c40162J3b.A00));
            if (drawableA01 instanceof AbstractC57882iW) {
                ((AbstractC57882iW) drawableA01).A0B(new C42476K9a(this));
            }
            AbstractC1286864n.A05(imageViewWithAspectRatio, HTG.A01(InterfaceC84623wX.A02, AbstractC165607oQ.A0E()), drawableA01 != null ? new C5M2(drawableA01) : C5LL.A02, CallerContext.A0B("ReDrawableDebugActivity"));
        }
        c39261Ikj.A00.setText(c40162J3b.A01);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        View viewA0C = ECF.A0C(this.A00.A00, viewGroup, C01932._name_removed__res_0x7f1e06c2);
        C39261Ikj c39261Ikj = new C39261Ikj(viewA0C);
        ImageViewWithAspectRatio imageViewWithAspectRatio = (ImageViewWithAspectRatio) viewA0C.requireViewById(R.id._name_removed__res_0x7f0b12cc);
        c39261Ikj.A01 = imageViewWithAspectRatio;
        imageViewWithAspectRatio.A00(1.0f);
        imageViewWithAspectRatio.setClickable(true);
        c39261Ikj.A00 = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b12cb);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39261Ikj;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.A07.size() + 1;
    }
}
