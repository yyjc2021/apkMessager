package p000X;

import android.view.View;
import com.facebook.xapp.messaging.video.plugins.statebutton.VideoStateButton;

/* renamed from: X.IhT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39153IhT extends AbstractC36482HUz {
    public int A00;
    public View.OnClickListener A01;
    public C188728ux A02;
    public VideoStateButton A03;

    public static final void A00(C39153IhT c39153IhT) {
        C6IX c6ixB6L;
        L6Q l6q = ((AbstractC36482HUz) c39153IhT).A08;
        if (l6q == null || !(c39153IhT.A00 == 8 || (c6ixB6L = l6q.B6L()) == C6IX.A08 || c6ixB6L == C6IX.A03)) {
            c39153IhT.A03.setVisibility(0);
        } else {
            c39153IhT.A03.setVisibility(8);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.A00 = i;
        AbstractC36439HSu.A19(this);
        A00(this);
    }
}
