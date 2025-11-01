package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197829Ve extends AbstractC197839Vf {

    /* renamed from: $t */
    public final int f703$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C197829Ve(C89C c89c) {
        super(false);
        this.f703$t = 2;
        this.A00 = c89c;
        ((AbstractC197839Vf) this).A00 = C9VI.class;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        if (2 - this.f703$t == 0) {
            throw AnonymousClass001.A0R("getExtensionId$fbandroid_java_com_facebook_video_smartstates_playerbehavior_playerbehavior");
        }
        C89P c89p = (C89P) this.A00;
        InterfaceC22232AiA interfaceC22232AiA = c89p.A01;
        int i = c89p.A00;
        C6IQ c6iq = new C6IQ();
        c6iq.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC22232AiA.CXI(c6iq);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197829Ve(C89P c89p, Class cls, int i) {
        super(false);
        this.f703$t = i;
        this.A00 = c89p;
        ((AbstractC197839Vf) this).A00 = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
