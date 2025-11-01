package p000X;

import com.facebook.xapp.messaging.composer.rowselector.event.ExpressionClickedEvent;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.7VP, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VP {
    @NeverInline
    public static final ExpressionClickedEvent A00(Integer num) {
        C24750yX.A0G(num, 0);
        ExpressionClickedEvent expressionClickedEvent = new ExpressionClickedEvent();
        expressionClickedEvent.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return expressionClickedEvent;
    }
}
