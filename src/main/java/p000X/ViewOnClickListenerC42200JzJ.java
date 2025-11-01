package p000X;

import android.view.View;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;

/* renamed from: X.JzJ */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42200JzJ implements View.OnClickListener {
    public final /* synthetic */ C37757Hwx A00;

    public ViewOnClickListenerC42200JzJ(C37757Hwx c37757Hwx) {
        this.A00 = c37757Hwx;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(349809854);
        JML jml = this.A00.A01;
        if (jml != null) {
            MediaViewFragment.A0F(jml.A00);
        }
        C0DX.A0B(426427861, iA05);
    }
}
