package p000X;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.34o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C675534o extends AbstractC49669Ntd {
    public Context A00;
    public C59992nu A01;
    public HashMap A02;

    @Override // p000X.AbstractC49669Ntd
    public void A02(long j, Throwable th) {
    }

    @Override // p000X.AbstractC49669Ntd
    public void A03(NGZ ngz) {
        Long lValueOf;
        C60932pX c60932pX;
        long j = ngz.A02;
        synchronized (this) {
            HashMap map = this.A02;
            lValueOf = Long.valueOf(j);
            c60932pX = (C60932pX) map.get(lValueOf);
        }
        if (c60932pX != null) {
            Integer num = C0RG.A00;
            int iOrdinal = ngz.A05.ordinal();
            if (iOrdinal == 3 || iOrdinal == 2) {
                num = C0RG.A0N;
                C60932pX.A00(c60932pX, AnonymousClass001.A0K());
                synchronized (this) {
                    this.A02.remove(lValueOf);
                }
            } else if (iOrdinal != 7 && iOrdinal == 1) {
                num = C0RG.A0C;
                C60932pX.A00(c60932pX, true);
                synchronized (this) {
                    this.A02.remove(lValueOf);
                }
                C24750yX.A0G(this.A00, 0);
            }
            if (num != num) {
                Iterator it = C18N.A0y(ngz.A0A).iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C02C c02cA00 = C02C.A06.A00();
                    C24750yX.A0F(strA0h);
                    c02cA00.A01(strA0h, num);
                }
            }
        }
    }
}
