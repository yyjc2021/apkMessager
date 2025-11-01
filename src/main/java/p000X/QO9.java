package p000X;

import com.facebook.fury.context.ReqContext;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class QO9 {
    public C53707QYn A00;
    public List A01;
    public BlockingQueue A02;
    public Executor A03;
    public static final AtomicInteger A05 = AbstractC50863Ofy.A18(Integer.MIN_VALUE);
    public static final AtomicBoolean A04 = AbstractC93744aC.A10();

    public void A00(OGO ogo) {
        C24750yX.A0G(ogo, 0);
        MEO meo = new MEO(ogo);
        if (meo.A03) {
            this.A03.execute(C0w1.A01(meo, "Fury", 1));
            return;
        }
        List list = this.A01;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                it.next();
                this.A00.A01();
                throw AnonymousClass001.A0R("onAddTask");
            }
        }
        ReqContext reqContextA04 = C03H.A04("Fury", 1);
        reqContextA04.close();
        meo.A04 = reqContextA04;
        C53707QYn c53707QYn = this.A00;
        ((AbstractCollection) c53707QYn.A04.get(((OGO) meo).A00 - 1)).add(meo);
        C53707QYn.A00(c53707QYn, c53707QYn.A04, c53707QYn.A03, c53707QYn.A05, c53707QYn.A06, -1);
    }
}
