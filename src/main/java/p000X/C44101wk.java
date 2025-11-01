package p000X;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.1wk */
/* loaded from: classes2.dex */
public final class C44101wk extends C41681s6 {
    public C89744Gn A00;
    public C45081yT A01;
    public C44481xR A02;
    public WeakReference A03;
    public final C44111wl A04;

    /* JADX WARN: Illegal instructions before constructor call */
    public C44101wk(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 1);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C41761sE c41761sE = c41681s6.A03;
        C45111yW c45111yW = c41681s6.A07;
        this(context, c41761sE, c45111yW == null ? null : AbstractC45101yV.A00(c45111yW));
    }

    @Override // p000X.C41681s6
    public String A0O() {
        AbstractC874845h abstractC874845h;
        WeakReference weakReference = this.A03;
        if (weakReference == null || (abstractC874845h = (AbstractC874845h) weakReference.get()) == null) {
            throw AnonymousClass001.A0P("getGlobalKey cannot be accessed from a SectionContext without a scope");
        }
        String str = abstractC874845h.A06;
        C24750yX.A0C(str);
        return str;
    }

    @Override // p000X.C41681s6
    public void A0R(C52122Sr c52122Sr) {
        AbstractC874845h abstractC874845h;
        C44481xR c44481xR = this.A02;
        WeakReference weakReference = this.A03;
        if (weakReference == null || (abstractC874845h = (AbstractC874845h) weakReference.get()) == null || c44481xR == null) {
            return;
        }
        String str = abstractC874845h.A06;
        synchronized (c44481xR) {
            C44481xR.A06(c52122Sr, c44481xR, str, true);
        }
    }

    public final AbstractC874845h A0V() {
        WeakReference weakReference = this.A03;
        if (weakReference != null) {
            return (AbstractC874845h) weakReference.get();
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C44101wk(Context context) {
        this(context, null, null, null, 6);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44101wk(Context context, C41761sE c41761sE, C45111yW c45111yW) {
        super(context, c41761sE, c45111yW);
        C24750yX.A0G(context, 1);
        this.A04 = new C44111wl();
    }

    public /* synthetic */ C44101wk(Context context, C41761sE c41761sE, C45111yW c45111yW, DefaultConstructorMarker defaultConstructorMarker, int i) {
        this(context, AbstractC41741sC.A00(context, null, AnonymousClass050.defaultInstance), null);
    }
}
