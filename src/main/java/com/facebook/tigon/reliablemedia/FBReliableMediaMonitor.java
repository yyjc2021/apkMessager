package com.facebook.tigon.reliablemedia;

import android.content.Context;
import android.net.NetworkInfo;
import com.crossapp.reliablemedia.ReliableMediaMonitor;
import com.facebook.inject.FbInjector;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C4EB;
import p000X.C4MB;

/* loaded from: classes3.dex */
public final class FBReliableMediaMonitor {
    public C4EB A00;
    public final C273418w A01 = C273518x.A00(131140);
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C0K4 A05;
    public final Context A06;

    public FBReliableMediaMonitor() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = contextA00;
        this.A02 = C27791Ba.A00(contextA00, 65619);
        this.A03 = C273518x.A00(65824);
        this.A04 = C273518x.A00(66100);
        this.A05 = AnonymousClass016.A00(C0RG.A00, new C4MB(this, 21));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.facebook.tigon.reliablemedia.FBReliableMediaMonitor) */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0019 A[Catch: all -> 0x005f, TryCatch #0 {, blocks: (B:37:0x0003, B:39:0x0009, B:49:0x001f, B:50:0x0021, B:56:0x002e, B:57:0x003a, B:58:0x0046, B:59:0x0052, B:46:0x0016, B:47:0x0019, B:48:0x001c), top: B:65:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x001c A[Catch: all -> 0x005f, TryCatch #0 {, blocks: (B:37:0x0003, B:39:0x0009, B:49:0x001f, B:50:0x0021, B:56:0x002e, B:57:0x003a, B:58:0x0046, B:59:0x0052, B:46:0x0016, B:47:0x0019, B:48:0x001c), top: B:65:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A00(NetworkInfo networkInfo, FBReliableMediaMonitor fBReliableMediaMonitor) {
        Integer num;
        synchronized (fBReliableMediaMonitor) {
            if (networkInfo != null) {
                if (networkInfo.isConnected()) {
                    int type = networkInfo.getType();
                    if (type == 0) {
                        num = C0RG.A0C;
                    } else if (type == 1) {
                        num = C0RG.A01;
                    } else if (type != 6) {
                        num = C0RG.A0N;
                    }
                } else {
                    num = C0RG.A00;
                }
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                ((ReliableMediaMonitor) fBReliableMediaMonitor.A05.getValue()).onNoConnection();
            } else if (iIntValue == 1) {
                ((ReliableMediaMonitor) fBReliableMediaMonitor.A05.getValue()).onWifiConnection();
            } else if (iIntValue != 2) {
                ((ReliableMediaMonitor) fBReliableMediaMonitor.A05.getValue()).onOtherConnection();
            } else {
                ((ReliableMediaMonitor) fBReliableMediaMonitor.A05.getValue()).onCellConnection();
            }
        }
    }
}
