package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Optional;

/* renamed from: X.8HP */
/* loaded from: classes5.dex */
public final class C8HP extends C8r3 {
    public final C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C1916791i A0B;
    public final InterfaceC21961AdK A0C;
    public final AbstractC190188xX A0D;
    public final C4GU A0E;
    public final InterfaceC12750aj A0F;
    public final Context A0G;
    public final FbUserSession A0H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8HP(FbUserSession fbUserSession, Context context) {
        super("ActiveCallPresenter");
        C24750yX.A0G(fbUserSession, 1);
        this.A0H = fbUserSession;
        this.A0G = context;
        this.A08 = C273518x.A00(98454);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A07 = C273318u.A00(66848);
        this.A06 = C273318u.A01(context, 66508);
        this.A0A = C273518x.A00(65663);
        this.A09 = C273318u.A01(context, 66519);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0F = new C187298rX((Context) AbstractC272018e.A07(context, 66026), 23);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66478);
        this.A0C = new InterfaceC21961AdK() { // from class: X.8KE
            @Override // p000X.InterfaceC21961AdK
            public final void CD7() {
                C8HP c8hp = this.A00;
                C8KG c8kgA00 = C8HP.A00(c8hp);
                c8kgA00.A05 = ((AbstractC191428zf) c8hp.A02.get()).A00;
                c8hp.A0a(new C8KH(c8kgA00));
            }
        };
        this.A0B = new C1916791i(this, 2);
        this.A0D = new C1916691h(this, 1);
        this.A0E = new C1920593i(this, 4);
    }

    public static final C8KG A00(C8HP c8hp) {
        if (!Optional.fromNullable(((C8r3) c8hp).A01).isPresent()) {
            C8KG c8kg = new C8KG();
            boolean z = false;
            if (((Boolean) c8hp.A08.A00.get()).booleanValue() && C273418w.A0B(c8hp.A0A).Ac7(C8KF.A00, false)) {
                z = true;
            }
            c8kg.A04 = z;
            c8hp.A07.A00.get();
            c8kg.A02 = true;
            return c8kg;
        }
        C8KH c8kh = (C8KH) Optional.fromNullable(((C8r3) c8hp).A01).get();
        C8KG c8kg2 = new C8KG();
        if (c8kh == null) {
            C2N6.A06(c8kh);
            throw C0RU.createAndThrow();
        }
        c8kg2.A00 = c8kh.A00;
        c8kg2.A01 = c8kh.A01;
        c8kg2.A02 = c8kh.A02;
        c8kg2.A03 = c8kh.A03;
        c8kg2.A04 = c8kh.A04;
        c8kg2.A05 = c8kh.A05;
        return c8kg2;
    }
}
