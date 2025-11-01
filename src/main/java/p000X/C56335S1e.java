package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;

/* renamed from: X.S1e, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56335S1e extends AbstractC56627SMd implements U88 {
    public ImageView A00;
    public TextView A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public ExecutorService A05;
    public ExecutorService A06;
    public boolean A07;

    public void A0X() {
        TextView textView = this.A01;
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            textView.setText("");
            Drawable background = textView.getBackground();
            C0CO.A02(background);
            ((GradientDrawable) background.mutate()).setColor(-16743169);
        }
    }

    @Override // p000X.U88
    public void Cwl(boolean z) {
        this.A00.setSelected(z);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(822854049);
        super.onAttachedToWindow();
        C2KC.A01(this, C0RG.A01);
        Context context = getContext();
        setContentDescription(context.getString(2132019982));
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        this.A03.get();
        if (!C18N.A1X(C1CO.A05(fbUserSessionA0N), 72343677514623107L)) {
            C1E6.A0E(new S1W(this, 6), (ListenableFuture) this.A05.submit(new L7R(fbUserSessionA0N, this, 18)), this.A06);
        }
        C0DX.A0C(-1250897012, iA06);
    }
}
