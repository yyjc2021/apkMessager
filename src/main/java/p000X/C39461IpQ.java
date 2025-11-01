package p000X;

import android.content.Context;
import android.graphics.Paint;
import redex.C$StoreFenceHelper;

/* renamed from: X.IpQ */
/* loaded from: classes8.dex */
public final class C39461IpQ extends AbstractC37238Hl8 {
    public C39461IpQ(Context context) {
        super(context, null);
        Paint paintA0U = AbstractC36435HSq.A0U();
        AbstractC36435HSq.A1R(paintA0U);
        paintA0U.setAntiAlias(true);
        this.A0J = paintA0U;
        this.A0R = C0RG.A00;
        this.A0P = new C41773JnJ(0.5f, 1.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
        this.A0Q = new C41773JnJ(0.5f, 1.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
        this.A03 = 1.0f;
        this.A08 = 0.1f;
        this.A09 = 1.0f;
        this.A0I = AbstractC36435HSq.A0T();
        this.A0H = AbstractC36435HSq.A0T();
        this.A0L = AbstractC36435HSq.A0W();
        this.A0K = AbstractC36435HSq.A0W();
        this.A07 = 1.0f;
        this.A0S = C18N.A11();
        this.A0F = 10;
        this.A0U = new float[]{1.0f, 1.0f, 1.0f};
        this.A0V = new float[]{1.0f, 1.0f, 1.0f};
        this.A02 = 1.0f;
        this.A0C = 1.0f;
        ChoreographerFrameCallbackC42172Jyr choreographerFrameCallbackC42172Jyr = new ChoreographerFrameCallbackC42172Jyr();
        choreographerFrameCallbackC42172Jyr.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0O = choreographerFrameCallbackC42172Jyr;
        getWidth();
        getHeight();
        AbstractC37238Hl8.A00(this);
        A03(C0RG.A0N);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final void A04(CQB cqb) {
        Integer num;
        if (cqb.equals(C25867CHn.A00)) {
            num = C0RG.A01;
        } else if (cqb.equals(C25866CHm.A00) || cqb.equals(C25868CHo.A00)) {
            num = C0RG.A0C;
        } else if (cqb.equals(C25870CHq.A00)) {
            num = C0RG.A0j;
        } else if (cqb.equals(C25869CHp.A00)) {
            num = C0RG.A0Y;
        } else {
            if (!(cqb instanceof C25865CHl) && !(cqb instanceof C25864CHk)) {
                throw C18N.A16();
            }
            num = C0RG.A0u;
        }
        A03(num);
    }
}
