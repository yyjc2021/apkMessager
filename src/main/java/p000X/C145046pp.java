package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.initparams.metadataprovider.rtc.model.RtcMetadata;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreate;
import com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145046pp implements InterfaceC30531Og {
    public final Context A00;
    public final Bundle A01;
    public final LifecycleOwner A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final HeterogeneousMap A06;

    public C145046pp(Context context, Bundle bundle, LifecycleOwner lifecycleOwner, ThreadKey threadKey, HeterogeneousMap heterogeneousMap) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(heterogeneousMap, 3);
        C24750yX.A0G(bundle, 5);
        this.A00 = context;
        this.A05 = threadKey;
        this.A06 = heterogeneousMap;
        this.A02 = lifecycleOwner;
        this.A01 = bundle;
        this.A04 = C273318u.A01(context, 65552);
        this.A03 = C273318u.A00(68054);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        RtcMetadata rtcMetadata;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState")) {
                throw C18P.A0c(str);
            }
            OnSaveInstanceState onSaveInstanceState = (OnSaveInstanceState) interfaceC872644c;
            C24750yX.A0G(onSaveInstanceState, 0);
            C145056pq c145056pq = (C145056pq) this.A03.A00.get();
            Bundle bundle = onSaveInstanceState.A00;
            bundle.putBoolean("has_been_dismissed_key", c145056pq.A02);
            bundle.putBoolean("is_dialog_showing_key", c145056pq.A03);
            return;
        }
        OnCreate onCreate = (OnCreate) interfaceC872644c;
        C24750yX.A0G(onCreate, 0);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A04.A00.get());
        C145056pq c145056pq2 = (C145056pq) this.A03.A00.get();
        Context context = this.A00;
        ThreadKey threadKey = this.A05;
        LifecycleOwner lifecycleOwner = this.A02;
        Bundle bundle2 = this.A01;
        Bundle bundle3 = onCreate.A00;
        HeterogeneousMap heterogeneousMap = this.A06;
        C24750yX.A0G(fbUserSessionA06, 0);
        c145056pq2.A02 = bundle3 != null ? bundle3.getBoolean("has_been_dismissed_key") : false;
        c145056pq2.A03 = bundle3 != null ? bundle3.getBoolean("is_dialog_showing_key") : false;
        if (c145056pq2.A02) {
            return;
        }
        if (bundle2.getBoolean("EXTRA_VOIP_START_CALL_WITH_CONFIRMATION") || ((rtcMetadata = (RtcMetadata) heterogeneousMap.A00(RtcMetadata.A06)) != null && rtcMetadata.A05)) {
            LiveData liveDataAU7 = ((E9N) C273418w.A0D(c145056pq2.A05)).AU7(threadKey);
            c145056pq2.A00 = liveDataAU7;
            AnonymousClass944 anonymousClass944 = new AnonymousClass944(0, context, fbUserSessionA06, c145056pq2);
            c145056pq2.A01 = anonymousClass944;
            if (liveDataAU7 != null) {
                liveDataAU7.observe(lifecycleOwner, anonymousClass944);
            }
        }
    }
}
