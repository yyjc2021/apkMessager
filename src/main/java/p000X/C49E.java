package p000X;

import android.graphics.Paint;
import com.facebook.common.callercontext.CallerContext;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.http.client.HttpResponseException;

/* renamed from: X.49E, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C49E extends C4JS {
    public Paint A00;
    public CallerContext A01;
    public String A02;
    public final Queue A03;
    public final Queue A04;
    public final Executor A05;
    public final AtomicInteger A06;
    public final AtomicReference A07;
    public volatile Object A08;

    public C49E(Paint paint, Executor executor) {
        C24750yX.A0G(executor, 1);
        this.A05 = executor;
        this.A00 = paint;
        this.A03 = new ConcurrentLinkedQueue();
        this.A04 = new ConcurrentLinkedQueue();
        this.A06 = new AtomicInteger();
        this.A07 = new AtomicReference();
    }

    public static final void A00(C49E c49e) {
        if (c49e.A03.isEmpty() && c49e.A04.isEmpty()) {
            AtomicReference atomicReference = c49e.A07;
            C4AG c4ag = (C4AG) atomicReference.get();
            if (c4ag == null || !C1GT.A00(atomicReference, c4ag, null)) {
                return;
            }
            c4ag.AGF();
        }
    }

    public static final void A01(C49E c49e) {
        if (c49e.A06.get() > 0 || c49e.A08 == null) {
            return;
        }
        synchronized (c49e.A07) {
            if (c49e.A08 != null) {
                c49e.A07();
                c49e.A08 = null;
            }
        }
    }

    public static final void A02(C49E c49e) {
        C4AG c4agA05;
        if (c49e.A08 == null) {
            AtomicReference atomicReference = c49e.A07;
            if (atomicReference.get() != null || (c4agA05 = c49e.A05()) == null) {
                return;
            }
            if (C1GT.A00(atomicReference, null, c4agA05)) {
                c4agA05.DDv(c49e, c49e.A05);
            } else {
                c4agA05.AGF();
            }
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        boolean zA00 = C1GT.A00(this.A07, c4ag, null);
        Throwable thAnr = c4ag.Anr();
        if (thAnr instanceof HttpResponseException) {
            ((HttpResponseException) thAnr).getStatusCode();
            Iterator it = this.A03.iterator();
            while (it.hasNext()) {
                AnonymousClass486 anonymousClass486 = (AnonymousClass486) ((Reference) it.next()).get();
                if (anonymousClass486 == null) {
                    it.remove();
                } else {
                    AnonymousClass486.A02(anonymousClass486);
                    if (zA00) {
                        Map map = AbstractC57862iU.A01;
                        synchronized (map) {
                            map.remove(anonymousClass486);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    public abstract C4AG A05();

    public abstract Object A06();

    public abstract void A07();

    public abstract boolean A08(Object obj);
}
