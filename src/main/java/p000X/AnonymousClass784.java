package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.784, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass784 implements InterfaceC30531Og {
    public Integer A00;
    public final Context A01;
    public final C273418w A02;
    public final HeterogeneousMap A03;

    @NeverInline
    public AnonymousClass784(Context context, HeterogeneousMap heterogeneousMap) {
        C18P.A1I(context, heterogeneousMap);
        this.A01 = context;
        this.A03 = heterogeneousMap;
        this.A02 = C273318u.A00(82908);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        Activity activity;
        Window window;
        Integer num;
        int iIntValue;
        Activity activity2;
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
            Context context = this.A01;
            if (!(context instanceof Activity) || (activity2 = (Activity) context) == null || (window = activity2.getWindow()) == null) {
                return;
            }
            this.A00 = Integer.valueOf(window.getAttributes().softInputMode);
            if (Build.VERSION.SDK_INT >= 30) {
                iIntValue = 48;
                if (!((C145176q9) this.A02.A00.get()).A01(context, this.A03)) {
                    iIntValue = 16;
                }
            }
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                throw C18P.A0c(str);
            }
            Context context2 = this.A01;
            if (!(context2 instanceof Activity) || (activity = (Activity) context2) == null || (window = activity.getWindow()) == null || (num = this.A00) == null) {
                return;
            } else {
                iIntValue = num.intValue();
            }
        }
        window.setSoftInputMode(iIntValue);
    }
}
