package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.art.circularpicker.IconEmptyView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.K0q, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewStubOnInflateListenerC42259K0q implements ViewStub.OnInflateListener {
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ C39199Iix A01;

    public ViewStubOnInflateListenerC42259K0q(Drawable drawable, C39199Iix c39199Iix) {
        this.A01 = c39199Iix;
        this.A00 = drawable;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        C39199Iix c39199Iix = this.A01;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.circularpicker.IconEmptyView");
        IconEmptyView iconEmptyView = (IconEmptyView) view;
        CallerContext callerContext = C39199Iix.A08;
        c39199Iix.A00 = iconEmptyView;
        if (iconEmptyView != null) {
            Drawable drawable = this.A00;
            iconEmptyView.A0T(C01932._name_removed__res_0x7f1e01cc);
            ImageView imageViewA0P = AbstractC36436HSr.A0P(iconEmptyView, R.id._name_removed__res_0x7f0b0a0b);
            iconEmptyView.A00 = imageViewA0P;
            if (imageViewA0P != null) {
                imageViewA0P.setImageDrawable(drawable);
            }
            AbstractC165607oQ.A1E(c39199Iix.getContext(), iconEmptyView, 2132032803);
        }
    }
}
