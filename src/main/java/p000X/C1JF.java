package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextLifecycleCallbacks;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.systrace.Systrace;
import com.facebook.systrace.SystraceMessage;

/* renamed from: X.1JF */
/* loaded from: classes2.dex */
public final class C1JF implements ReqContextLifecycleCallbacks, C0Jt, InterfaceC16480iN {
    public final long A00;
    public volatile C0w0 A01 = C0w0.NONE;

    public C1JF(long j) {
        this.A00 = j;
    }

    @Override // p000X.C0Jt
    public C0w0 BKm() {
        return this.A01;
    }

    @Override // p000X.InterfaceC16480iN
    public void Car() {
        this.A01 = Systrace.A0F(this.A00) ? C0w0.FINE : C0w0.NONE;
    }

    @Override // p000X.InterfaceC16480iN
    public void Cas() {
        this.A01 = C0w0.NONE;
    }

    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
    public void onActivate(ReqContext reqContext) {
        String tag = reqContext.getTag();
        String strResolveType = ReqContextTypeResolver.resolveType(reqContext.getType());
        if (strResolveType != null && strResolveType.length() > 0) {
            tag = AbstractC10760Rg.A0k(strResolveType, "_", tag);
        }
        long j = this.A00;
        AbstractC24680yQ abstractC24680yQA00 = SystraceMessage.A00(SystraceMessage.A00, tag, j);
        abstractC24680yQA00.A01(reqContext.hasParent() ? String.valueOf(reqContext.getParentSeqId()) : null, "runnable_parent");
        abstractC24680yQA00.A01(String.valueOf(reqContext.getCurrentSeqId()), "runnable_identifier");
        if (!reqContext.isFlagOn(1)) {
            abstractC24680yQA00.A01(true, "indirect_edge");
        }
        if (reqContext.isFlagOn(2)) {
            abstractC24680yQA00.A01(true, "manual_point");
        }
        abstractC24680yQA00.A02("app_custom_type", reqContext.getType());
        abstractC24680yQA00.A00();
        if (reqContext.isFlagOn(2)) {
            Systrace.A06(j, tag, (C18O.A00(reqContext.getCurrentTid()) * 31) + reqContext.getCurrentSeqId());
        } else if (reqContext.hasParent()) {
            int iA00 = (C18O.A00(reqContext.getParentTid()) * 31) + reqContext.getParentSeqId();
            if (iA00 != -1) {
                Systrace.A04(j, tag, iA00);
            }
        }
    }

    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
    public void onDeactivate(ReqContext reqContext) {
        SystraceMessage.A00(SystraceMessage.A01, "", this.A00).A00();
    }
}
