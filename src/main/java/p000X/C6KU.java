package p000X;

import android.os.Handler;
import android.util.Pair;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.6KU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KU {
    public Pair A00;
    public CopyOnWriteArrayList A01;
    public Handler A03;
    public final C6KG A05;
    public final C6KO A06;
    public final ArrayDeque A08 = new ArrayDeque();
    public final ArrayDeque A07 = new ArrayDeque();
    public boolean A02 = true;
    public C6KV A04 = C6KV.A03;

    public C6KU(C6KG c6kg, C6KO c6ko) {
        this.A06 = c6ko;
        this.A05 = c6kg;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C132756Mc c132756Mc) {
        if (this.A02) {
            if (this.A01 == null) {
                this.A02 = false;
                return;
            }
            this.A03 = Util.A0H(null);
            C6KG c6kg = this.A05;
            C133286Oe c133286Oe = c132756Mc.A0S;
            if (c133286Oe == null) {
                c133286Oe = C133286Oe.A07;
                Pair.create(c133286Oe, c133286Oe);
            } else {
                int i = c133286Oe.A04;
                if (i != 7) {
                    if (i != 6) {
                    }
                    Pair.create(c133286Oe, c133286Oe);
                } else {
                    Pair.create(c133286Oe, new C133286Oe(c133286Oe.A06, c133286Oe.A03, c133286Oe.A02, 6, c133286Oe.A05, c133286Oe.A01));
                }
            }
            try {
                QDY.A00();
                AbstractC116205dI.A01(QDY.A03.invoke(QDY.A01.newInstance(null), null));
                AbstractC116205dI.A01(this.A01);
                this.A03.getClass();
                throw AnonymousClass001.A0R("create");
            } catch (Exception e) {
                throw c6kg.A0Z(c132756Mc, e, 7000, false);
            }
        }
    }
}
