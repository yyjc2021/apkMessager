package p000X;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.ephemeralmedia.viewer.EphemeralMediaViewerFragment;
import com.facebook.messaging.p070ui.name.ThreadNameView;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.messaging.rtc.incall.impl.widgets.overflow.ParticipantOverflowPill;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.threadview.ThreadViewVideoStateButton;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.91u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1917791u implements InterfaceC76003eL {

    /* renamed from: $t */
    public final int f628$t;
    public final Object A00;

    @NeverInline
    public C1917791u(Object obj, int i) {
        this.f628$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76003eL
    public /* bridge */ /* synthetic */ void C98(View view) {
        ThreadNameView threadNameView;
        switch (this.f628$t) {
            case 0:
                EphemeralMediaViewerFragment ephemeralMediaViewerFragment = (EphemeralMediaViewerFragment) this.A00;
                CallerContext callerContext = EphemeralMediaViewerFragment.A09;
                C43961wV c43961wV = ephemeralMediaViewerFragment.A01;
                if (c43961wV != null) {
                    c43961wV.A04();
                    return;
                }
                return;
            case 1:
                C24750yX.A0G(view, 0);
                ActiveCallControls activeCallControls = (ActiveCallControls) this.A00;
                activeCallControls.A03 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b09b5);
                ThreadNameView threadNameView2 = (ThreadNameView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b09c8);
                activeCallControls.A0K = threadNameView2;
                View view2 = threadNameView2;
                if (threadNameView2 != null) {
                    C2KC.A01(threadNameView2, C0RG.A01);
                    if (((C8J0) C273418w.A0D(activeCallControls.A0w)).A05() && (threadNameView = activeCallControls.A0K) != null) {
                        threadNameView.A07(17, 17);
                        int color = Color.parseColor("#52000000");
                        ((HVJ) threadNameView).A00 = 8.0f;
                        threadNameView.A05 = color;
                        AbstractC93744aC.A17(threadNameView.getContext());
                        HVJ.A04(threadNameView);
                        threadNameView.invalidate();
                        threadNameView.invalidate();
                    }
                    activeCallControls.A04 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b09b6);
                    activeCallControls.A0O = (FbTextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b09c6);
                    View view3 = activeCallControls.A0F;
                    view2 = view3;
                    if (view3 != null) {
                        activeCallControls.A0M = (FbImageButton) AbstractC07540Bh.A02(view3, R.id._name_removed__res_0x7f0b09b3);
                        FbTextView fbTextView = (FbTextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b09c5);
                        activeCallControls.A0N = fbTextView;
                        if (fbTextView != null) {
                            fbTextView.setCompoundDrawablesWithIntrinsicBounds(AbstractC165617oR.A0D(activeCallControls.A0v).A0B(EnumC34131dQ.A7s, EnumC45771zl.SIZE_16, -1), (Drawable) null, (Drawable) null, (Drawable) null);
                        }
                        View view4 = activeCallControls.A03;
                        if (view4 != null) {
                            A8B.A01(view4, activeCallControls, 31);
                            return;
                        }
                        return;
                    }
                }
                C24750yX.A0K(view2, "null cannot be cast to non-null type android.view.View");
                throw C0RU.createAndThrow();
            case 2:
                ParticipantOverflowPill participantOverflowPill = (ParticipantOverflowPill) view;
                C24750yX.A0G(participantOverflowPill, 0);
                participantOverflowPill.A02 = new ADJ((ActiveCallControls) this.A00);
                return;
            default:
                ((ThreadViewVideoStateButton) this.A00).A04 = (FbTextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0643);
                return;
        }
    }
}
