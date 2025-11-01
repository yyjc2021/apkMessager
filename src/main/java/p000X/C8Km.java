package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Km */
/* loaded from: classes5.dex */
public final class C8Km extends C8r3 {
    public DialogC39082Ift A00;
    public final InterfaceC22165Agt A01;
    public final AbstractC1919993c A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final AbstractC200799fs A0C;
    public final C4JB A0D;
    public final Context A0E;
    public final FbUserSession A0F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8Km(FbUserSession fbUserSession, Context context) {
        super("ExpressionListHeaderPresenter");
        C18P.A1I(fbUserSession, context);
        this.A0F = fbUserSession;
        this.A0E = context;
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66018);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66492);
        this.A05 = C273318u.A01(context, 66872);
        this.A06 = C273318u.A01(context, 67188);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A04 = C273318u.A01(context, 69536);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A0A = C273518x.A00(98454);
        this.A02 = new C191398zc(this, 8);
        this.A0C = new C1916591g(this, 3);
        this.A0D = new C188508ub(this, 6);
        this.A01 = new C21148AAe(this);
    }

    private final C207899tp A00() {
        if (!C8r3.A0T(this)) {
            return new C207899tp();
        }
        C21223ADe c21223ADe = (C21223ADe) C8r3.A0O(this);
        C207899tp c207899tp = new C207899tp();
        C2N6.A06(c21223ADe);
        c207899tp.A00 = c21223ADe.A00;
        c207899tp.A01 = c21223ADe.A01;
        c207899tp.A02 = c21223ADe.A02;
        c207899tp.A03 = c21223ADe.A03;
        c207899tp.A04 = c21223ADe.A04;
        return c207899tp;
    }

    public static final void A01(EffectItem effectItem, C8Km c8Km, Integer num) {
        C0M4 c0m4 = c8Km.A07.A00;
        ((C91K) c0m4.get()).A00 = effectItem;
        if (effectItem != null) {
            if (effectItem.A04()) {
                C273418w.A0G(c8Km.A0A);
            }
            Activity activityA0B = AbstractC165637oT.A0B();
            if (activityA0B != null) {
                FbUserSession fbUserSession = c8Km.A0F;
                DialogC39082Ift dialogC39082IftA00 = AbstractC202009iF.A00(activityA0B, false, AbstractC93754aD.A1U(effectItem.A04() ? 1 : 0, 1));
                c8Km.A00 = dialogC39082IftA00;
                dialogC39082IftA00.A0F(true, false);
                DialogC39082Ift dialogC39082Ift = c8Km.A00;
                if (dialogC39082Ift != null) {
                    dialogC39082Ift.A07 = new C21163AAt(c8Km, 0);
                }
                ((C91K) c0m4.get()).A01 = true;
                C209659yG c209659yG = (C209659yG) C273418w.A0D(c8Km.A05);
                C273418w.A0G(c8Km.A06);
                Integer num2 = C0RG.A0u;
                C209219x1 c209219x1 = new C209219x1(effectItem, num2, null, null);
                C24750yX.A0G(num, 1);
                if (num == C0RG.A01) {
                    num2 = C0RG.A15;
                }
                C209659yG.A00(fbUserSession, c209219x1, c209659yG, null, num2, c209659yG.A01());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C8Km c8Km) {
        C207899tp c207899tpA00;
        String str;
        C8JC c8jc;
        C0M4 c0m4 = c8Km.A09.A00;
        EffectItem effectItemA0D = AbstractC165607oQ.A0l(c0m4).A0D();
        if (effectItemA0D == null || !effectItemA0D.A05()) {
            c207899tpA00 = c8Km.A00();
            C8JB c8jbA0l = AbstractC165607oQ.A0l(c0m4);
            C8JC c8jc2 = c8jbA0l.A02;
            C8JC c8jc3 = C8JC.A07;
            if (c8jc2 == c8jc3 || c8jc2 == C8JC.A02) {
                boolean z = ((C8GR) AbstractC165627oS.A0d(c8jbA0l.A0K)).A02 == 2;
                c207899tpA00.A03 = z;
                C8JB c8jbA0l2 = AbstractC165607oQ.A0l(c0m4);
                C92Q c92q = C92Q.A01;
                EffectItem effectItemA0C = c8jbA0l2.A0C();
                if (effectItemA0C != null) {
                    boolean z2 = AbstractC202069iL.A00(effectItemA0C) ? false : true;
                    boolean z3 = true;
                    if (C8JB.A00(c8jbA0l2).A0D()) {
                        boolean z4 = c8jbA0l2.A02 == c8jc3;
                        boolean z5 = C8JB.A00(c8jbA0l2).A0C() && ((c8jc = c8jbA0l2.A02) == C8JC.A06 || c8jc == C8JC.A05);
                        EffectItem effectItemA0C2 = c8jbA0l2.A0C();
                        if (effectItemA0C2 != null) {
                            boolean z6 = effectItemA0C2.A04();
                            if (!c8jbA0l2.A0P() || !z2 || z6 || (!z4 && !z5)) {
                                z3 = false;
                            }
                            c207899tpA00.A04 = z3;
                            c207899tpA00.A02 = effectItemA0D != null ? effectItemA0D.A03() : "";
                            c207899tpA00.A01 = AbstractC165607oQ.A0l(c0m4).A0E().name();
                            if (effectItemA0D == null || (str = effectItemA0D.A0P) == null) {
                                str = "";
                            }
                            c207899tpA00.A00 = str;
                        }
                    }
                }
            }
        } else {
            c207899tpA00 = c8Km.A00();
            c207899tpA00.A04 = false;
        }
        C21223ADe c21223ADe = new C21223ADe();
        c21223ADe.A00 = c207899tpA00.A00;
        c21223ADe.A01 = c207899tpA00.A01;
        c21223ADe.A02 = c207899tpA00.A02;
        c21223ADe.A03 = c207899tpA00.A03;
        c21223ADe.A04 = c207899tpA00.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8Km.A0a(c21223ADe);
    }
}
