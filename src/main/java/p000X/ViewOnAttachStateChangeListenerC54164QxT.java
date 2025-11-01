package p000X;

import android.view.OrientationEventListener;
import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.QxT */
/* loaded from: classes10.dex */
public final class ViewOnAttachStateChangeListenerC54164QxT implements View.OnAttachStateChangeListener {

    /* renamed from: $t */
    public final int f3142$t;
    public final Object A00;

    public ViewOnAttachStateChangeListenerC54164QxT(Object obj, int i) {
        this.f3142$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Boolean bool;
        C54043Qmt c54043Qmt;
        switch (this.f3142$t) {
            case 0:
                AbstractC56363S3h abstractC56363S3h = (AbstractC56363S3h) this.A00;
                for (Object obj : C0K9.A0D(abstractC56363S3h.getParent(), C0V7.A00)) {
                    if (obj instanceof View) {
                        View view2 = (View) obj;
                        C24750yX.A0G(view2, 0);
                        Object tag = view2.getTag(R.id._name_removed__res_0x7f0b0be4);
                        if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null && bool.booleanValue()) {
                            return;
                        }
                    }
                }
                abstractC56363S3h.A02();
                return;
            case 1:
                c54043Qmt = ((R8U) this.A00).A05;
                break;
            default:
                c54043Qmt = ((R8V) this.A00).A07;
                break;
        }
        OrientationEventListener orientationEventListener = c54043Qmt.A01;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }
}
