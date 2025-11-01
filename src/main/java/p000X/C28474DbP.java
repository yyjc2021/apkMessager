package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.DbP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28474DbP implements HOZ {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ HeterogeneousMap A01;

    public C28474DbP(ThreadKey threadKey, HeterogeneousMap heterogeneousMap) {
        this.A01 = heterogeneousMap;
        this.A00 = threadKey;
    }

    @Override // p000X.HOZ
    public final void onClick(View view) {
        String str;
        boolean z;
        C24750yX.A0G(view, 0);
        C23922BQz c23922BQz = (C23922BQz) this.A01.A00(C23922BQz.A02);
        if (c23922BQz != null) {
            str = c23922BQz.A00;
            z = c23922BQz.A01;
        } else {
            str = null;
            z = true;
        }
        ThreadKey threadKey = this.A00;
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        C24750yX.A0G(interfaceC875145mA00, 3);
        C25726C6y c25726C6y = new C25726C6y();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("arg_thread_key", threadKey);
        if (str == null) {
            str = "";
        }
        bundleA0G.putString("AiInitiatedMessagingControlFragment.bot_name", str);
        bundleA0G.putBoolean("arg_is_control_enabled", z);
        c25726C6y.setArguments(bundleA0G);
        AbstractC22352AkD.A18(c25726C6y, interfaceC875145mA00, C25726C6y.__redex_internal_original_name);
    }
}
