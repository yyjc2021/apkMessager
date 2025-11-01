package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.inboxads.mediaviewer.InboxAdsMediaViewerGalleryFragment;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;

/* renamed from: X.HkS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37210HkS extends GestureDetector.SimpleOnGestureListener {
    public final FbUserSession A00;
    public final /* synthetic */ C39241IkE A01;

    public C37210HkS(FbUserSession fbUserSession, C39241IkE c39241IkE) {
        this.A01 = c39241IkE;
        this.A00 = fbUserSession;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        int i;
        C40719JPm c40719JPm;
        View view;
        C39241IkE c39241IkE = this.A01;
        CallerContext callerContext = C39241IkE.A08;
        if (c39241IkE.A04.getAlpha() == 0.6f) {
            c39241IkE.A04.setAlpha(1.0f);
        }
        View viewA02 = AbstractC07540Bh.A02(c39241IkE, R.id._name_removed__res_0x7f0b1735);
        if (c39241IkE.A07 == C0RG.A0C) {
            C39241IkE.A00(c39241IkE.A00, c39241IkE, c39241IkE.A06, c39241IkE.A03.A0G);
            return true;
        }
        if (viewA02.getVisibility() == 0) {
            viewA02.setVisibility(8);
            c40719JPm = c39241IkE.A05;
            Preconditions.checkNotNull(c40719JPm);
            i = 4;
        } else {
            i = 0;
            viewA02.setVisibility(0);
            c40719JPm = c39241IkE.A05;
            Preconditions.checkNotNull(c40719JPm);
        }
        JLS jls = c40719JPm.A01.A01;
        if (jls == null || (view = jls.A00.mView) == null) {
            return true;
        }
        CallerContext callerContext2 = InboxAdsMediaViewerGalleryFragment.A06;
        AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b00ce).setVisibility(i);
        return true;
    }
}
