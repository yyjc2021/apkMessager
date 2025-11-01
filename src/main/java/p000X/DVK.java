package p000X;

import android.text.Layout;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.litho.ComponentHost;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DVK implements InterfaceC883549s {

    /* renamed from: $t */
    public final int f1364$t;
    public final Object A00;

    public DVK(Object obj, int i) {
        this.f1364$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC883549s
    public C2K7 ABU(C49442Fu c49442Fu, Object obj, Object obj2) {
        Function0 function0A01;
        C2KV c2kv;
        Layout layout;
        if (this.f1364$t != 0) {
            C24750yX.A0G(c49442Fu, 1);
            C24750yX.A0G(obj, 1);
            if ((obj instanceof C2KV) && (c2kv = (C2KV) obj) != null && (layout = c2kv.A09) != null) {
                AbstractC22355AkG.A1P((C2JG) this.A00, layout.getEllipsisCount(layout.getLineCount() - 1) > 0);
            }
            function0A01 = C29616DvX.A00;
        } else {
            C24750yX.A0G(c49442Fu, 1);
            KeyEvent.Callback callback = (View) obj;
            C24750yX.A0G(callback, 1);
            if (!(callback instanceof UBG)) {
                throw AnonymousClass001.A0P("Setting transform pivot is only supported on Views that implement SupportsPivotTransform. If it isn't possible to add this interface to the View in question, wrap this Component in a Row or Column and apply the transform and pivot there instead.");
            }
            C03R c03r = (C03R) this.A00;
            float fA00 = C18N.A00(c03r.first);
            float fA002 = C18N.A00(c03r.second);
            ComponentHost componentHost = (ComponentHost) ((UBG) callback);
            componentHost.A00 = fA00;
            componentHost.A01 = fA002;
            ComponentHost.A0N(componentHost);
            function0A01 = C29681Dwa.A01(callback, 42);
        }
        return new C2K7(function0A01);
    }

    @Override // p000X.InterfaceC883549s
    public boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return !C2HV.A02(obj, obj2);
    }
}
