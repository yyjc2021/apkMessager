package com.facebook.security.detectkitv2.m4a;

import com.facebook.security.detectkitv2.DetectKitV2;
import java.time.DateTimeException;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC065506r;
import p000X.AbstractC156507Vk;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C065606s;
import p000X.C06q;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C5HX;

/* loaded from: classes4.dex */
public final class DetectController {
    public C5HX A00;
    public boolean A01;
    public final long A02;
    public final C273418w A03;
    public final AtomicBoolean A05 = AbstractC93744aC.A10();
    public final DetectKitV2 A04 = (DetectKitV2) DetectKitV2.INSTANCE$delegate.getValue();

    public DetectController() throws Exception {
        C5HX c5hx;
        long jA02 = AbstractC065506r.A02(C06q.A03, 8);
        this.A02 = jA02;
        long j = ((-(jA02 >> 1)) << 1) + (((int) jA02) & 1);
        try {
            Instant instantPlusNanos = AbstractC156507Vk.A00().A00.plusSeconds(C065606s.A07(C06q.A08, j)).plusNanos(C065606s.A01(j));
            C24750yX.A0C(instantPlusNanos);
            c5hx = new C5HX(instantPlusNanos);
        } catch (Exception e) {
            if (!(e instanceof ArithmeticException) && !(e instanceof DateTimeException)) {
                throw e;
            }
            c5hx = j > 0 ? C5HX.A01 : C5HX.A02;
        }
        this.A00 = c5hx;
        this.A03 = AbstractC93734aB.A0X();
    }
}
