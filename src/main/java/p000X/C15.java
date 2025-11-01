package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C15 extends C7TS {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public AbstractC90674Kz A03;
    public EBB A04;

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ InterfaceC164997nA A00() {
        AbstractC90674Kz abstractC90674Kz = this.A03;
        Context context = this.A00;
        C0X0 c0x0 = this.A01;
        LifecycleOwner lifecycleOwner = this.A02;
        EBB ebb = this.A04;
        AbstractC22363AkO.A1U(abstractC90674Kz, context, c0x0, lifecycleOwner);
        C18 c18 = new C18(context, abstractC90674Kz);
        c18.A00 = context;
        c18.A03 = c0x0;
        c18.A04 = lifecycleOwner;
        c18.A0A = ebb;
        c18.A07 = C273318u.A00(152);
        c18.A0E = AnonymousClass016.A01(C29320Dqj.A00);
        c18.A05 = AbstractC22362AkN.A0B(context);
        c18.A06 = C273318u.A00(83234);
        c18.A0F = AnonymousClass016.A01(new C29102DnB(c18, 21));
        c18.A0C = new DYW(c18);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c18;
    }

    @Override // p000X.C7TS
    public String A01() {
        return "GIFS";
    }

    @Override // p000X.C7TS
    public String A02() {
        return "gif_keyboard";
    }

    @Override // p000X.C7TS
    public String A03() {
        return "expression";
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ void A04(InterfaceC164997nA interfaceC164997nA) {
        AbstractC42536KBi abstractC42536KBi = (AbstractC42536KBi) interfaceC164997nA;
        C24750yX.A0G(abstractC42536KBi, 0);
        C42534KBg c42534KBg = new C42534KBg(this, 0);
        View view = abstractC42536KBi.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((AbstractC39182Ii6) view).A0a(null, null, c42534KBg);
    }
}
