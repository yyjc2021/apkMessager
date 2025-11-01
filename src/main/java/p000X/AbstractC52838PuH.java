package p000X;

/* renamed from: X.PuH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52838PuH {
    public boolean A00(QJK future, QJK expect, REH update) {
        if (!(this instanceof C51564OvW)) {
            return AbstractC42711uA.A00(update, future, expect, ((C51563OvV) this).A00);
        }
        synchronized (update) {
            if (update.listeners != future) {
                return false;
            }
            update.listeners = expect;
            return true;
        }
    }

    public boolean A01(QWU future, QWU expect, REH update) {
        if (!(this instanceof C51564OvW)) {
            return AbstractC42711uA.A00(update, future, expect, ((C51563OvV) this).A04);
        }
        synchronized (update) {
            if (update.waiters != future) {
                return false;
            }
            update.waiters = expect;
            return true;
        }
    }

    public boolean A02(REH reh, Object obj) {
        if (!(this instanceof C51564OvW)) {
            return AbstractC42711uA.A00(reh, null, obj, ((C51563OvV) this).A01);
        }
        synchronized (reh) {
            if (reh.value != null) {
                return false;
            }
            reh.value = obj;
            return true;
        }
    }
}
