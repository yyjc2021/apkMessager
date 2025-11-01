package p000X;

import android.os.Handler;
import android.util.Pair;
import androidx.media3.common.util.Util;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.OlB */
/* loaded from: classes10.dex */
public final class C51159OlB {
    public Pair A00;
    public CopyOnWriteArrayList A01;
    public Handler A03;
    public final C6NR A05;
    public final C6KO A06;
    public final ArrayDeque A08 = AbstractC50863Ofy.A11();
    public final ArrayDeque A07 = AbstractC50863Ofy.A11();
    public boolean A02 = true;
    public C6KV A04 = C6KV.A03;

    public C51159OlB(C6NR c6nr, C6KO c6ko) {
        this.A06 = c6ko;
        this.A05 = c6nr;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C132756Mc c132756Mc) throws IllegalAccessException, InstantiationException, ClassNotFoundException, Ot0, IllegalArgumentException, InvocationTargetException {
        if (this.A02) {
            if (this.A01 == null) {
                this.A02 = false;
                return;
            }
            this.A03 = Util.A0H(null);
            C6NR c6nr = this.A05;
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
                if (Plq.A00 == null || Plq.A04 == null || Plq.A02 == null) {
                    Class<?> cls = Class.forName("androidx.media3.exoplayer.effect.ScaleAndRotateTransformation$Builder");
                    Plq.A00 = cls.getConstructor(null);
                    Plq.A04 = cls.getMethod("setRotationDegrees", Float.TYPE);
                    Plq.A02 = cls.getMethod("build", null);
                }
                if (Plq.A01 == null || Plq.A03 == null) {
                    Class<?> cls2 = Class.forName("androidx.media3.exoplayer.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    Plq.A01 = cls2.getConstructor(null);
                    Plq.A03 = cls2.getMethod("build", null);
                }
                AbstractC116205dI.A01(Plq.A03.invoke(Plq.A01.newInstance(null), null));
                AbstractC116205dI.A01(this.A01);
                this.A03.getClass();
                throw AnonymousClass001.A0R("create");
            } catch (Exception e) {
                throw c6nr.A0Z(c132756Mc, e, 7000, false);
            }
        }
    }
}
