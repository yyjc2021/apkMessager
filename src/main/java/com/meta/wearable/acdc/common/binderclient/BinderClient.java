package com.meta.wearable.acdc.common.binderclient;

import android.content.Context;
import android.content.Intent;
import android.os.IInterface;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC22357AkI;
import p000X.AbstractC42006Jte;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0PP;
import p000X.C18960nH;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C42911uX;
import p000X.C48M;
import p000X.EnumC46614MHw;
import p000X.InterfaceC09350Kg;
import p000X.NRA;

/* loaded from: classes9.dex */
public final class BinderClient {
    public IInterface A00;
    public final Context A01;
    public final String A02;
    public final Function1 A03;
    public final List A04;
    public final C48M A05 = new C42911uX();

    public BinderClient(Context context, String str, List list, Function1 function1) {
        this.A02 = str;
        this.A01 = context;
        this.A04 = list;
        this.A03 = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.48M] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        BinderClient binderClient;
        C48M c48m;
        ?? r3 = 47;
        if (C22712AqD.A02(47, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 47);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C48M c48m2 = this.A05;
                c22712AqD.A01 = this;
                c22712AqD.A02 = c48m2;
                c22712AqD.A00 = 1;
                if (c48m2.Bej(c22712AqD) == c0ay) {
                    return c0ay;
                }
                binderClient = this;
                r3 = c48m2;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C48M c48m3 = (C48M) c22712AqD.A02;
                    C0AX.A01(objA00);
                    c48m = c48m3;
                    return objA00;
                }
                C48M c48m4 = (C48M) c22712AqD.A02;
                binderClient = (BinderClient) c22712AqD.A01;
                C0AX.A01(objA00);
                r3 = c48m4;
            }
            IInterface iInterface = binderClient.A00;
            if (iInterface != null) {
                objA00 = AbstractC42006Jte.A02(iInterface);
                c48m = r3;
            } else {
                c22712AqD.A01 = binderClient;
                c22712AqD.A02 = r3;
                c22712AqD.A03 = c22712AqD;
                c22712AqD.A00 = 2;
                C0PP c0ppA15 = AbstractC22357AkI.A15(c22712AqD);
                try {
                    NRA nra = new NRA(c0ppA15, binderClient, 1);
                    Iterator it = binderClient.A04.iterator();
                    boolean z = false;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Intent intent = AnonymousClass001.A08("com.meta.wearable.acdc.service.ACDCService.BIND").setPackage(AnonymousClass001.A0h(it));
                        C24750yX.A0C(intent);
                        String str = binderClient.A02;
                        boolean zBindService = binderClient.A01.bindService(intent, nra, 1);
                        if (zBindService) {
                            z = zBindService;
                            break;
                        }
                        C18960nH.A0E(str, AnonymousClass001.A0Z(intent, "Failed to bind service ", AnonymousClass001.A0k()));
                    }
                    if (!z) {
                        binderClient.A01.unbindService(nra);
                        c0ppA15.resumeWith(AbstractC42006Jte.A01(EnumC46614MHw.A02));
                    }
                } catch (SecurityException e) {
                    C18960nH.A0H(binderClient.A02, "Failed to bind to service", e);
                    c0ppA15.resumeWith(AbstractC42006Jte.A01(EnumC46614MHw.A03));
                }
                objA00 = c0ppA15.A00();
                c48m = r3;
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return objA00;
        } finally {
            r3.DGa(null);
        }
    }
}
