package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;

/* renamed from: X.LGm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class DialogC44986LGm extends Dialog {
    public final /* synthetic */ BaseLoadingActionDialogFragment A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC44986LGm(Context context, BaseLoadingActionDialogFragment baseLoadingActionDialogFragment, int i) {
        super(context, i);
        this.A00 = baseLoadingActionDialogFragment;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        BaseLoadingActionDialogFragment baseLoadingActionDialogFragment = this.A00;
        View view = baseLoadingActionDialogFragment.mView;
        if (view != null && view.getWindowToken() != null) {
            Rect rect = new Rect();
            Window window = getWindow();
            if (window == null) {
                throw AnonymousClass001.A0O();
            }
            window.getDecorView().getHitRect(rect);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                BaseLoadingActionDialogFragment.A0C(baseLoadingActionDialogFragment);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
