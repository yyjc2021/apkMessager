package p000X;

import com.facebook.fury.context.ReqContext;

/* renamed from: X.0H1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0H1 extends AbstractRunnableC08330Et {
    public static final String __redex_internal_original_name = "ReqContextRunnable";
    public volatile ReqContext A00;

    @Override // p000X.AbstractRunnableC08330Et
    public void A00() {
        ReqContext reqContext = this.A00;
        if (reqContext != null) {
            this.A00 = null;
            reqContext.close();
        }
    }

    @Override // p000X.AbstractRunnableC08330Et
    public void A01() {
        ReqContext reqContext = this.A00;
        if (reqContext != null) {
            this.A00 = C03H.A01(reqContext, reqContext.getTag(), reqContext.getType());
        }
    }

    @Override // p000X.AbstractRunnableC08330Et
    public void A02(Throwable th) {
        ReqContext reqContext = this.A00;
        if (reqContext != null) {
            C03H.A05(reqContext, th);
        }
    }
}
