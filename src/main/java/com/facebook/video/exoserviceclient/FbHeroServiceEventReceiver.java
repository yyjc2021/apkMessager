package com.facebook.video.exoserviceclient;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.facebook.video.events.VideoCacheStatus;
import com.mapbox.mapboxsdk.C0424R;
import p000X.AbstractC56625SMa;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C132196Jx;
import p000X.C132216Jz;
import p000X.C139506g0;
import p000X.C139516g1;
import p000X.C139656gF;
import p000X.C139676gH;
import p000X.C139706gK;
import p000X.C158527c6;
import p000X.C158547c8;
import p000X.C158557c9;
import p000X.C158567cA;
import p000X.C158577cB;
import p000X.C24750yX;
import p000X.C476427v;
import p000X.C49303Nli;
import p000X.C49304Nlj;
import p000X.C4GI;
import p000X.C50923Oh5;
import p000X.C6PP;
import p000X.C6PQ;
import p000X.InterfaceC162867jW;
import p000X.P5D;
import p000X.P5G;
import p000X.P5H;
import p000X.P5J;
import p000X.P5M;
import p000X.P5N;
import p000X.P5Q;

/* loaded from: classes4.dex */
public final class FbHeroServiceEventReceiver extends ResultReceiver implements InterfaceC162867jW {
    public final C476427v A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbHeroServiceEventReceiver(C476427v c476427v) {
        super(null);
        C24750yX.A0G(c476427v, 1);
        this.A00 = c476427v;
    }

    @Override // p000X.InterfaceC162867jW
    public void ASK(C50923Oh5 c50923Oh5, int i) {
        Object c132216Jz;
        C476427v c476427v;
        Object c158577cB;
        switch (c50923Oh5.mEventType.ordinal()) {
            case 0:
                c132216Jz = new C49303Nli((AbstractC56625SMa) c50923Oh5);
                this.A00.A03(c132216Jz);
                return;
            case 1:
                C139706gK c139706gK = (C139706gK) c50923Oh5;
                C24750yX.A0B(c139706gK.videoId);
                C24750yX.A0B(c139706gK.renderMode);
                final VideoCacheStatus videoCacheStatus = new VideoCacheStatus(c139706gK.steamType, c139706gK.ready);
                c132216Jz = new C4GI(videoCacheStatus) { // from class: X.6gM
                    public final VideoCacheStatus A00;

                    {
                        this.A00 = videoCacheStatus;
                    }

                    @Override // p000X.C4GI
                    public int AVp() {
                        return 66;
                    }
                };
                this.A00.A03(c132216Jz);
                return;
            case 2:
                c132216Jz = new C49304Nlj((P5N) c50923Oh5);
                this.A00.A03(c132216Jz);
                return;
            case 4:
                c132216Jz = new C139676gH((C139656gF) c50923Oh5);
                this.A00.A03(c132216Jz);
                return;
            case 11:
                C139506g0 c139506g0 = (C139506g0) c50923Oh5;
                C24750yX.A0B(c139506g0.videoId);
                C24750yX.A0B(c139506g0.streamType);
                c132216Jz = new C139516g1();
                this.A00.A03(c132216Jz);
                return;
            case 16:
                C24750yX.A0B(((P5Q) c50923Oh5).videoId);
                c132216Jz = new C158527c6();
                this.A00.A03(c132216Jz);
                return;
            case 17:
                c132216Jz = new C158547c8((P5M) c50923Oh5);
                this.A00.A03(c132216Jz);
                return;
            case 18:
                c132216Jz = new C158577cB((P5G) c50923Oh5);
                this.A00.A03(c132216Jz);
                return;
            case 20:
                throw AnonymousClass001.A0R("videoId");
            case 24:
                P5D p5d = (P5D) c50923Oh5;
                if ("STREAM_INFO".equals(p5d.severity)) {
                    c476427v = this.A00;
                    c158577cB = new C158577cB(p5d);
                    c476427v.A03(c158577cB);
                    return;
                }
                return;
            case 25:
                C24750yX.A0G(null, 1);
                throw C0RU.createAndThrow();
            case 26:
                c476427v = this.A00;
                c158577cB = new C158557c9((P5J) c50923Oh5);
                c476427v.A03(c158577cB);
                return;
            case 27:
                c476427v = this.A00;
                c158577cB = new C158567cA((P5H) c50923Oh5);
                c476427v.A03(c158577cB);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c132216Jz = new C6PQ((C6PP) c50923Oh5);
                this.A00.A03(c132216Jz);
                return;
            case 34:
                c132216Jz = new C132216Jz((C132196Jx) c50923Oh5);
                this.A00.A03(c132216Jz);
                return;
            default:
                return;
        }
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i, Bundle bundle) {
        C24750yX.A0G(bundle, 1);
        bundle.setClassLoader(C50923Oh5.class.getClassLoader());
        C50923Oh5 c50923Oh5 = (C50923Oh5) bundle.getSerializable("ServiceEvent");
        if (c50923Oh5 != null) {
            ASK(c50923Oh5, c50923Oh5.mEventType.mValue);
        }
    }
}
