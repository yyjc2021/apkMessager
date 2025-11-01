package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.792, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass792 implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f388$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public AnonymousClass792(int i, Object obj, Object obj2, Object obj3) {
        this.f388$t = i;
        this.A01 = obj2;
        this.A02 = obj;
        this.A00 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        if (this.f388$t != 0) {
            iA00 = C0D8.A00(-750527912);
            C24750yX.A0G(intent, 1);
            if (!AbstractC93754aD.A1X((C273418w) this.A00)) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01);
                if (!mobileConfigUnsafeContext.Ac4(36322044501248535L) && !mobileConfigUnsafeContext.Ac4(36322044501314072L)) {
                    ((C4C0) this.A02).A05(new C42271tO(intent.getIntExtra("EXTRA_BADGE_COUNT", 0), "RED_WITH_TEXT"));
                }
                i = 2088717931;
            }
        } else {
            iA00 = C0D8.A00(2132821009);
            int iA01 = AnonymousClass001.A01(this.A01);
            boolean zA0R = ((C126125wc) this.A02).A00.A0R();
            if (iA01 == 0 ? zA0R : !zA0R) {
                ((Runnable) this.A00).run();
            }
            i = 1662461030;
        }
        C0D8.A01(i, iA00);
    }
}
