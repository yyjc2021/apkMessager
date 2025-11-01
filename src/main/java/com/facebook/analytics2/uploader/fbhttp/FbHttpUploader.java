package com.facebook.analytics2.uploader.fbhttp;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.apache.http.message.BasicHeader;
import org.json.JSONArray;
import org.json.JSONException;
import p000X.AbstractC272018e;
import p000X.AbstractC863840k;
import p000X.AbstractC88854Ci;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1UK;
import p000X.C271818c;
import p000X.C2TX;
import p000X.C4PU;
import p000X.C4ZX;
import p000X.C69773Hg;
import p000X.C863540g;
import p000X.C863640h;
import p000X.C863740i;
import p000X.C863940l;
import p000X.InterfaceC89934Hl;
import p000X.InterfaceC90234Iy;
import p000X.InterfaceC93714a9;

/* loaded from: classes2.dex */
public class FbHttpUploader implements InterfaceC89934Hl, CallerContextable {
    public static Set A08;
    public C69773Hg A00;
    public Boolean A01;
    public boolean A02;
    public boolean A03;
    public final C0M4 A07 = new C271818c(65733);
    public final C0M4 A05 = new C271818c(16566);
    public final C0M4 A04 = new C271818c(16795);
    public final C0M4 A06 = new C271818c(16485);

    static {
        HashSet hashSet = new HashSet(1);
        hashSet.add("native_newsfeed");
        A08 = hashSet;
    }

    public FbHttpUploader(Context context) {
    }

    private void A00(C863540g c863540g, int i) {
        AbstractC88854Ci abstractC88854Ci;
        if (!this.A03) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(36311371507371033L);
            this.A02 = zAc4;
            if (zAc4 && mobileConfigUnsafeContext.Ac4(36311371507829790L)) {
                C69773Hg c69773Hg = new C69773Hg((AbstractC88854Ci) this.A05.get());
                boolean[] zArr = c69773Hg.A01;
                zArr[0] = mobileConfigUnsafeContext.Ac4(36311371507436570L);
                zArr[1] = mobileConfigUnsafeContext.Ac4(36311371507502107L);
                boolean[] zArr2 = c69773Hg.A02;
                zArr2[0] = mobileConfigUnsafeContext.Ac4(36311371507567644L);
                zArr2[1] = mobileConfigUnsafeContext.Ac4(36311371507633181L);
                this.A00 = c69773Hg;
            }
            this.A03 = true;
        }
        if (this.A02) {
            int i2 = 0;
            do {
                C69773Hg c69773Hg2 = this.A00;
                if (c69773Hg2 == null) {
                    return;
                }
                if (!(c863540g.A01.intValue() != 1 ? c69773Hg2.A02 : c69773Hg2.A01)[i] || !c69773Hg2.A00.A00 || !A08.contains(((C2TX) this.A04.get()).A02())) {
                    return;
                }
                C69773Hg c69773Hg3 = this.A00;
                if (c69773Hg3 != null && (abstractC88854Ci = c69773Hg3.A00) != null) {
                    Object obj = abstractC88854Ci.A01;
                    synchronized (obj) {
                        for (boolean z = abstractC88854Ci.A00; z; z = abstractC88854Ci.A00) {
                            try {
                                obj.wait();
                            } catch (InterruptedException unused) {
                                AnonymousClass001.A16();
                                return;
                            }
                        }
                    }
                }
                i2++;
            } while (i2 < 2);
        }
    }

    private void A01(C863540g c863540g, C863940l c863940l, C863740i c863740i) throws Throwable {
        C4ZX c4zx = c863540g.A00;
        try {
            ((C1UK) this.A07.get()).A05(CallerContext.A09(FbHttpUploader.class, "MAGIC_LOGOUT_TAG"), c863940l, c863740i, c4zx);
            A00(c863540g, 1);
        } catch (IOException e) {
            throw e;
        } catch (CancellationException e2) {
            IOException iOException = new IOException();
            iOException.initCause(e2);
            throw iOException;
        } catch (Exception e3) {
            Throwables.throwIfUnchecked(e3);
            IOException iOException2 = new IOException();
            iOException2.initCause(e3);
            throw iOException2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0117 A[PHI: r1 r2
      0x0117: PHI (r1v6 X.4a9) = (r1v5 X.4a9), (r1v7 X.4a9) binds: [B:39:0x010c, B:42:0x0115] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r2v21 'e' java.io.IOException) = (r2v19 'e' java.io.IOException), (r2v18 'e' java.io.IOException) binds: [B:39:0x010c, B:42:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC89934Hl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DJl(C863640h c863640h, C863540g c863540g) throws Throwable {
        InterfaceC93714a9 interfaceC93714a9;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A00(c863540g, 0);
        C863740i c863740i = new C863740i();
        c863740i.A01 = c863540g.A01.intValue() != 1 ? RequestPriority.CAN_WAIT : RequestPriority.INTERACTIVE;
        if (this.A01 == null) {
            this.A01 = false;
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ImmutableList immutableList = c863740i.A05;
        if (immutableList != null) {
            builder.addAll(immutableList);
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36314476768862686L)) {
            builder.add((Object) new BasicHeader("X-fb-a2-upload-elapsed-realtime-ms", Long.toString(SystemClock.elapsedRealtime())));
        }
        C0M4 c0m4 = this.A06;
        c0m4.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514009362511L, "[]").isEmpty()) {
            try {
                c0m4.get();
                JSONArray jSONArray = new JSONArray(((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514009362511L, "[]"));
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i).replace("exp:", ""));
                }
                builder.add((Object) new BasicHeader("x-fb-exp-tag", AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayList)));
            } catch (JSONException e) {
                C18960nH.A0L("FbHttpUploader", "Exception when de-serializing experiment tags array: %s", e, ((MobileConfigUnsafeContext) C1CO.A09(c0m4)).BGE(36873514009362511L, "[]"));
            }
        }
        c863740i.A00(builder.build());
        try {
            A01(c863540g, new C863940l(c863640h), c863740i);
        } catch (IOException e2) {
            e = e2;
            if (mobileConfigUnsafeContext.Ac4(36314476768731612L)) {
                try {
                    A01(c863540g, new C4PU(c863640h), c863740i);
                    return;
                } catch (IOException e3) {
                    e = e3;
                    interfaceC93714a9 = c863640h.A00;
                    if (interfaceC93714a9.BRZ()) {
                        interfaceC93714a9.unlock();
                    }
                    c863640h.A01.C4Z(e);
                }
            }
            interfaceC93714a9 = c863640h.A00;
            if (interfaceC93714a9.BRZ()) {
            }
            c863640h.A01.C4Z(e);
        }
    }
}
