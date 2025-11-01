package com.facebook.expression.activities.effect;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rtcactivity.RtcActivity;
import com.facebook.rtcactivity.common.RtcActivityStartCallbackNative;
import com.facebook.rtcactivity.common.RtcRequestedActivitySession;
import com.facebook.rtcactivity.common.SessionWithMaster;
import com.facebook.rtcactivity.interfaces.RtcActivityType;
import com.facebook.rtcactivity.interfaces.Version;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p000X.ATU;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C175558Hj;
import p000X.C18N;
import p000X.C1917391q;
import p000X.C193729Cj;
import p000X.C1C7;
import p000X.C1q6;
import p000X.C200379e8;
import p000X.C24750yX;
import p000X.C4GG;
import p000X.C8MA;
import p000X.InterfaceC22024AeM;

/* loaded from: classes5.dex */
public final class EffectActivity extends RtcActivity {
    public Context A00;
    public FbUserSession A01;
    public C200379e8 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public EffectItem A06;
    public SessionWithMaster A07;
    public String A08;
    public HashMap A09;
    public boolean A0A;

    public static void A00(FbUserSession fbUserSession, EffectActivity effectActivity, RtcRequestedActivitySession rtcRequestedActivitySession) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) rtcRequestedActivitySession.getAcceptedPeers());
        C18N.A14(effectActivity.A05).execute(new ATU(effectActivity, (C1917391q) C1C7.A04(fbUserSession, 66494), immutableListCopyOf));
    }

    @Override // com.facebook.rtcactivity.RtcActivity
    public void finish() {
        ((C175558Hj) C1C7.A04(this.A01, 66439)).A03(new C193729Cj(this, 0));
        InterfaceC22024AeM interfaceC22024AeM = this.mListener;
        if (interfaceC22024AeM != null) {
            interfaceC22024AeM.Bnt();
        }
        RtcActivityStartCallbackNative rtcActivityStartCallbackNative = this.mNativeCallback;
        if (rtcActivityStartCallbackNative != null) {
            rtcActivityStartCallbackNative.onActivityFinished();
        }
        this.A0A = true;
    }

    @Override // com.facebook.rtcactivity.RtcActivity
    public Iterable getSupportedFeatures() {
        return new SingletonImmutableSet("SessionWithMaster");
    }

    @Override // com.facebook.rtcactivity.RtcActivity
    public RtcActivityType getType() {
        return RtcActivityType.EFFECT;
    }

    @Override // com.facebook.rtcactivity.RtcActivity
    public Version getVersion() {
        return new Version(1, 0);
    }

    @Override // com.facebook.rtcactivity.RtcActivity
    public void initParticipants(ImmutableMap immutableMap) {
        C200379e8 c200379e8 = this.A02;
        Set setSynchronizedSet = Collections.synchronizedSet(AnonymousClass001.A0x());
        c200379e8.A02 = setSynchronizedSet;
        if (immutableMap != null) {
            C4GG c4ggA0e = C18N.A0e((ImmutableCollection) immutableMap.values());
            while (c4ggA0e.hasNext()) {
                C8MA c8ma = (C8MA) c4ggA0e.next();
                if (c8ma.A00() == C1q6.CONNECTED) {
                    C24750yX.A0F(setSynchronizedSet);
                    setSynchronizedSet.add(c8ma);
                }
            }
        }
    }

    @Override // com.facebook.rtcactivity.RtcActivity
    public void onParticipantsChanged(ImmutableMap immutableMap) {
        C200379e8 c200379e8 = this.A02;
        Set set = c200379e8.A02;
        if (set != null) {
            synchronized (set) {
                Set set2 = c200379e8.A02;
                C24750yX.A0F(set2);
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    C8MA c8ma = (C8MA) immutableMap.get(((C8MA) it.next()).A03);
                    if (c8ma == null || c8ma.A00() != C1q6.CONNECTED) {
                        it.remove();
                    }
                }
            }
        }
    }
}
