package com.facebook.video.heroplayer.service;

import android.text.TextUtils;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC103564sq;
import p000X.C115485bv;
import p000X.C18N;
import p000X.C50923Oh5;
import p000X.C53408QFz;
import p000X.EnumC132206Jy;
import p000X.InterfaceC119595kQ;
import p000X.InterfaceC162867jW;
import p000X.InterfaceC165067nH;
import p000X.P5L;
import p000X.P5R;

/* loaded from: classes4.dex */
public class ServiceEventCallbackImpl implements VpsEventCallback {
    public C53408QFz A00;
    public String A01;
    public final InterfaceC119595kQ A02;
    public final InterfaceC165067nH A03;
    public final C115485bv A04;
    public final AtomicReference A05;

    public ServiceEventCallbackImpl(InterfaceC119595kQ interfaceC119595kQ, InterfaceC165067nH interfaceC165067nH, C115485bv c115485bv, String str, AtomicReference atomicReference) {
        this.A05 = atomicReference;
        this.A04 = c115485bv;
        this.A02 = interfaceC119595kQ;
        this.A01 = str == null ? "" : str;
        this.A03 = interfaceC165067nH;
        StringBuilder sb = new StringBuilder();
        sb.append("setting listener for event callback to: ");
        sb.append(atomicReference);
        String string = sb.toString();
        Object[] objArr = new Object[0];
        if (AbstractC103564sq.A00) {
            AbstractC103564sq.A02("ServiceEventCallbackImpl", string, objArr);
        }
    }

    @Override // com.facebook.exoplayer.monitor.VpsEventCallback
    public void ADL(C50923Oh5 c50923Oh5) {
        InterfaceC119595kQ interfaceC119595kQ;
        InterfaceC162867jW interfaceC162867jW = (InterfaceC162867jW) this.A05.get();
        EnumC132206Jy enumC132206Jy = c50923Oh5.mEventType;
        C115485bv c115485bv = this.A04;
        if (c115485bv != null) {
            if (c115485bv.serviceEventLoggingDisabled && enumC132206Jy != EnumC132206Jy.A0T) {
                return;
            }
            if (enumC132206Jy.ordinal() == 17 && !c115485bv.logAbrDecisionEvent && ((interfaceC119595kQ = this.A02) == null || !interfaceC119595kQ.Bbj())) {
                return;
            }
        }
        InterfaceC165067nH interfaceC165067nH = this.A03;
        if (interfaceC165067nH != null) {
            int iOrdinal = c50923Oh5.mEventType.ordinal();
            if (iOrdinal == 10) {
                P5R p5r = (P5R) c50923Oh5;
                interfaceC165067nH.Cej(p5r.errorDomain, p5r.errorCode, p5r.errorDetails);
                return;
            } else if (iOrdinal == 41) {
                P5L p5l = (P5L) c50923Oh5;
                interfaceC165067nH.C9A(p5l.eventDomain, p5l.annotations);
                return;
            }
        }
        if (interfaceC162867jW != null) {
            interfaceC162867jW.ASK(c50923Oh5, c50923Oh5.mEventType.mValue);
        } else {
            AbstractC103564sq.A02("ServiceEventCallbackImpl", "skipping log because listener is null", C18N.A1Z());
        }
    }

    @Override // com.facebook.exoplayer.monitor.VpsEventCallback
    public void errorCallback(String str, String str2, String str3) {
        ADL(new P5R(this.A01, str, str2, str3));
        if (this.A00 == null || TextUtils.isEmpty(str3)) {
            return;
        }
        str3.contains("invalid native window size");
    }

    public ServiceEventCallbackImpl(InterfaceC119595kQ interfaceC119595kQ, C115485bv c115485bv, AtomicReference atomicReference) {
        this.A05 = atomicReference;
        this.A04 = c115485bv;
        this.A02 = interfaceC119595kQ;
        this.A01 = "";
        this.A03 = null;
        StringBuilder sb = new StringBuilder();
        sb.append("setting listener for event callback to: ");
        sb.append(atomicReference);
        String string = sb.toString();
        Object[] objArr = new Object[0];
        if (AbstractC103564sq.A00) {
            AbstractC103564sq.A02("ServiceEventCallbackImpl", string, objArr);
        }
    }
}
