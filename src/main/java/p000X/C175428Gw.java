package p000X;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8Gw */
/* loaded from: classes5.dex */
public final class C175428Gw {
    public final C175418Gv A01;
    public final Map A02 = new HashMap();
    public final Set A03 = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet A04 = new CopyOnWriteArraySet();
    public boolean A00 = true;

    public C175428Gw(C175418Gv c175418Gv) {
        this.A01 = c175418Gv;
        c175418Gv.A01 = this;
    }

    public C175438Gx A00() {
        C175438Gx c175438Gx = new C175438Gx(this);
        Map map = this.A02;
        String str = c175438Gx.A0C;
        if (map.containsKey(str)) {
            throw AnonymousClass001.A0L("spring is already registered");
        }
        map.put(str, c175438Gx);
        return c175438Gx;
    }

    public void A01(String str) {
        Object obj = this.A02.get(str);
        if (obj == null) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0k("springId ", str, " does not reference a registered spring"));
        }
        this.A03.add(obj);
        if (this.A00) {
            this.A00 = false;
            C175418Gv c175418Gv = this.A01;
            if (c175418Gv.A02) {
                return;
            }
            c175418Gv.A02 = true;
            c175418Gv.A00 = SystemClock.uptimeMillis();
            Choreographer choreographer = c175418Gv.A04;
            Choreographer.FrameCallback frameCallback = c175418Gv.A03;
            choreographer.removeFrameCallback(frameCallback);
            choreographer.postFrameCallback(frameCallback);
        }
    }
}
