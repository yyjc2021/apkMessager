package com.facebook.device_id;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.io.PrintStream;
import p000X.C63012tB;
import p000X.InterfaceC09450Kv;

/* loaded from: classes2.dex */
public final class UniqueIdSupplier extends C63012tB {
    public UniqueIdSupplier() {
        super(new InterfaceC09450Kv() { // from class: X.3Tj
            public C0M4 A00;
            public Boolean A01;
            public final C273418w A02 = C273318u.A00(82685);

            @Override // p000X.InterfaceC09450Kv
            public void CO9(Context context, Intent intent, C0NL c0nl) {
                IllegalStateException illegalStateExceptionA0P;
                int i;
                int i2;
                int iA00 = C0D8.A00(-1210713403);
                C24750yX.A0H(context, 0, c0nl);
                AbstractC33001b8.A00(context);
                Boolean bool = (Boolean) AbstractC272018e.A05(66751);
                this.A01 = bool;
                this.A00 = C18N.A0L();
                if (bool != null) {
                    if (bool.booleanValue()) {
                        C1QO c1qo = c0nl.getResultCode() == -1 ? new C1QO(c0nl.getResultData(), c0nl.getResultExtras(true).getLong("device_id_generated_timestamp_ms", Long.MAX_VALUE)) : null;
                        PrintStream printStream = System.out;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("James fbsp: ");
                        C0M4 c0m4 = this.A00;
                        printStream.println(AnonymousClass001.A0b(c0m4 != null ? c0m4.get() : null, sbA0k));
                        C0M4 c0m42 = this.A00;
                        if (c0m42 != null) {
                            String strBGH = C18N.A0Q(c0m42).BGH(C1QN.A00);
                            C0M4 c0m43 = this.A00;
                            if (c0m43 != null) {
                                long jAxM = C18N.A0Q(c0m43).AxM(C1QN.A01, Long.MAX_VALUE);
                                if (strBGH == null || jAxM == Long.MAX_VALUE) {
                                    i2 = 2119269818;
                                } else if (c1qo == null || jAxM <= c1qo.A00) {
                                    ((C27467Cvb) C273418w.A0D(this.A02)).A00("UniqueIdSupplier");
                                    c0nl.setResultCode(-1);
                                    c0nl.setResultData(strBGH);
                                    Bundle bundleA0G = C18N.A0G();
                                    bundleA0G.putLong("device_id_generated_timestamp_ms", jAxM);
                                    c0nl.setResultExtras(bundleA0G);
                                    i2 = 575470894;
                                } else {
                                    i2 = -527252126;
                                }
                            } else {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = 729922849;
                            }
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = -1748750250;
                        }
                    } else {
                        i2 = -2010738147;
                    }
                    C0D8.A01(i2, iA00);
                    return;
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 94507222;
                C0D8.A01(i, iA00);
                throw illegalStateExceptionA0P;
            }
        }, "com.facebook.GET_UNIQUE_ID");
    }
}
