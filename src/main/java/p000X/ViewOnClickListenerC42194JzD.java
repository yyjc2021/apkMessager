package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.JzD */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42194JzD implements View.OnClickListener {
    public Context A00;
    public View A01;
    public String A02;
    public Method A03;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        IllegalStateException illegalStateException;
        int i;
        int iA05 = C0DX.A05(-1856024572);
        Method method = this.A03;
        if (method == null) {
            for (Context context = this.A01.getContext(); context != null; context = AbstractC36435HSq.A0R(context)) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.A02, View.class)) != null) {
                        this.A03 = method;
                        this.A00 = context;
                    }
                } catch (NoSuchMethodException unused) {
                }
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
            }
            View view2 = this.A01;
            int id = view2.getId();
            String strA0k = id == -1 ? "" : AbstractC10760Rg.A0k(" with id '", AbstractC36437HSs.A0S(view2).getResourceEntryName(id), "'");
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Could not find method ");
            sbA0k.append(this.A02);
            sbA0k.append("(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
            sbA0k.append(view2.getClass());
            throw AnonymousClass001.A0Q(strA0k, sbA0k);
        }
        try {
            method.invoke(this.A00, view);
            C0DX.A0B(-677595971, iA05);
        } catch (IllegalAccessException e) {
            illegalStateException = new IllegalStateException("Could not execute non-public method for android:onClick", e);
            i = 318258167;
            C0DX.A0B(i, iA05);
            throw illegalStateException;
        } catch (InvocationTargetException e2) {
            illegalStateException = new IllegalStateException("Could not execute method for android:onClick", e2);
            i = -1849108503;
            C0DX.A0B(i, iA05);
            throw illegalStateException;
        }
    }
}
