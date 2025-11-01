package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.event.OnThemeChanged;
import java.lang.ref.WeakReference;

/* renamed from: X.74K, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C74K implements InterfaceC30531Og {
    public WeakReference A00;
    public final Context A01;

    public C74K(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView")) {
            OnCreateView onCreateView = (OnCreateView) interfaceC872644c;
            C24750yX.A0G(onCreateView, 0);
            this.A00 = new WeakReference(onCreateView.A00.findViewById(R.id._name_removed__res_0x7f0b0f03));
        } else {
            if (!str.equals("com.facebook.xapp.messaging.threadview.theme.event.OnThemeChanged")) {
                throw C18P.A0c(str);
            }
            OnThemeChanged onThemeChanged = (OnThemeChanged) interfaceC872644c;
            C24750yX.A0G(onThemeChanged, 0);
            MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(this.A01, 66203);
            WeakReference weakReference = this.A00;
            if (weakReference == null) {
                C24750yX.A0O("overscrollView");
                throw C0RU.createAndThrow();
            }
            View view = (View) weakReference.get();
            if (view != null) {
                ThreadThemeInfo threadThemeInfo = onThemeChanged.A00;
                view.setBackground(new ColorDrawable(threadThemeInfo != null ? threadThemeInfo.A00 : migColorScheme.BHB()));
            }
        }
    }
}
