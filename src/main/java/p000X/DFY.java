package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.litho.LithoView;
import com.facebook.messaging.chatheads.view.ChatHeadForegroundActivity;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayPlayerView;
import com.facebook.resources.p103ui.FbLinearLayout;

/* loaded from: classes6.dex */
public final class DFY implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f1194$t;
    public final Object A00;

    public DFY(DFZ dfz, int i) {
        this.f1194$t = i;
        if (i != 0) {
            this.A00 = dfz;
        } else {
            this.A00 = dfz;
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C7n9 c7n9;
        switch (this.f1194$t) {
            case 0:
                C24750yX.A0I(view, motionEvent);
                break;
            case 1:
                break;
            case 2:
                ChatHeadForegroundActivity chatHeadForegroundActivity = (ChatHeadForegroundActivity) this.A00;
                chatHeadForegroundActivity.finish();
                chatHeadForegroundActivity.overridePendingTransition(0, 0);
                chatHeadForegroundActivity.A03.DBI("ChatHeadForegroundActivity", "ChatHeadForegroundActivity is opened but chat head is collapsed");
                return true;
            case 3:
                if (!view.isPressed()) {
                    return false;
                }
                C37518HsD c37518HsD = (C37518HsD) this.A00;
                if (c37518HsD.A08 == null || motionEvent.getAction() == 0) {
                    return false;
                }
                C136646ar c136646ar = c37518HsD.A08.A00.A0R.A02.A00.A0H.A00;
                if (!c136646ar.A20() || (c7n9 = c136646ar.A0G) == null) {
                    return false;
                }
                c7n9.CBi(view, motionEvent);
                return false;
            case 4:
                C667330b c667330b = (C667330b) this.A00;
                if (c667330b.A0R == null) {
                    return false;
                }
                float fA01 = AbstractC066207a.A01(motionEvent.getX(), r5.getWidth() / 2.0f, view.getWidth() - (r5.getWidth() / 2.0f));
                FbLinearLayout fbLinearLayout = c667330b.A0R;
                if (fbLinearLayout == null) {
                    return true;
                }
                fbLinearLayout.setX(fA01 - (fbLinearLayout.getWidth() / 2));
                return true;
            case 5:
                C24750yX.A0G(motionEvent, 1);
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment = (MsgrQuicksnapAudiencePickerFragment) this.A00;
                InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(msgrQuicksnapAudiencePickerFragment.requireContext());
                LithoView lithoView = msgrQuicksnapAudiencePickerFragment.A00;
                if (lithoView == null) {
                    AbstractC22352AkD.A12();
                    throw C0RU.createAndThrow();
                }
                AbstractC22359AkK.A1A(lithoView, inputMethodManagerA07);
                return false;
            case 6:
                C176248Ks c176248Ks = ((CoplayPlayerView) this.A00).A03;
                if (c176248Ks == null) {
                    return true;
                }
                c176248Ks.A0U = true;
                C176248Ks.A03(c176248Ks);
                return true;
            case 7:
                if (motionEvent == null) {
                    return false;
                }
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    return false;
                }
                C22542AnM.A00((C22542AnM) this.A00);
                return false;
            default:
                GestureDetector gestureDetector = ((C23348B4t) this.A00).A00;
                if (gestureDetector == null) {
                    return true;
                }
                gestureDetector.onTouchEvent(motionEvent);
                return true;
        }
        return ((DFZ) this.A00).onTouch(view, motionEvent);
    }

    public DFY(Object obj, int i) {
        this.f1194$t = i;
        this.A00 = obj;
    }
}
