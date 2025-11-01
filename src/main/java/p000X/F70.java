package p000X;

import android.content.Context;
import android.view.MotionEvent;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F70 extends XMALinearLayout {
    public Context A00;
    public GPg A01;
    public C33865FxE A02;
    public C33866FxF A03;
    public static final C14540dl A05 = new C14550dm(new C16070gR("android.intent.action.DIAL")) { // from class: X.0dl
        {
            C16070gR c16070gR = new C16070gR(str2);
            C25070zm c25070zmA06 = C09a.A00().A06();
            AbstractC18500mL[] abstractC18500mLArr = {AbstractC15710fm.A00(), abstractC18500mLA002};
            C14390dW c14390dW = new C14390dW();
            c14390dW.A00 = abstractC18500mLArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            super(c25070zmA06, new C15470fK().A00(), c16070gR, c14390dW);
        }
    };
    public static final C14540dl A04 = new C14550dm(new C16070gR("android.intent.action.SENDTO")) { // from class: X.0dl
        {
            C16070gR c16070gR = new C16070gR(str2);
            C25070zm c25070zmA06 = C09a.A00().A06();
            AbstractC18500mL[] abstractC18500mLArr = {AbstractC15710fm.A00(), abstractC18500mLA002};
            C14390dW c14390dW = new C14390dW();
            c14390dW.A00 = abstractC18500mLArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            super(c25070zmA06, new C15470fK().A00(), c16070gR, c14390dW);
        }
    };

    @Override // com.facebook.messaging.xma.p073ui.XMALinearLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
