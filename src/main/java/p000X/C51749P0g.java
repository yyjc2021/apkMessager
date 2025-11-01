package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.P0g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51749P0g extends QZQ {
    public static final InterfaceC15950gF A04;
    public static final InterfaceC15950gF A05;
    public C41671JlV A00;
    public boolean A01;
    public final QP1 A02;
    public final C40691qE A03;

    static {
        C14000cq c14000cq = new C14000cq();
        c14000cq.A05("sms");
        final AbstractC18500mL abstractC18500mLA00 = c14000cq.A00();
        final String str = "android.intent.action.VIEW";
        A04 = new C14550dm(abstractC18500mLA00, str) { // from class: X.0dl
            {
                C16070gR c16070gR = new C16070gR(str);
                C25070zm c25070zmA06 = C09a.A00().A06();
                AbstractC18500mL[] abstractC18500mLArr = {AbstractC15710fm.A00(), abstractC18500mLA00};
                C14390dW c14390dW = new C14390dW();
                c14390dW.A00 = abstractC18500mLArr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                super(c25070zmA06, new C15470fK().A00(), c16070gR, c14390dW);
            }
        };
        C14000cq c14000cq2 = new C14000cq();
        c14000cq2.A05("tel");
        final AbstractC18500mL abstractC18500mLA002 = c14000cq2.A00();
        final String str2 = "android.intent.action.DIAL";
        A05 = new C14550dm(abstractC18500mLA002, str2) { // from class: X.0dl
            {
                C16070gR c16070gR = new C16070gR(str2);
                C25070zm c25070zmA06 = C09a.A00().A06();
                AbstractC18500mL[] abstractC18500mLArr = {AbstractC15710fm.A00(), abstractC18500mLA002};
                C14390dW c14390dW = new C14390dW();
                c14390dW.A00 = abstractC18500mLArr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                super(c25070zmA06, new C15470fK().A00(), c16070gR, c14390dW);
            }
        };
    }

    public C51749P0g() {
        C41671JlV c41671JlV = (C41671JlV) AbstractC272018e.A05(148533);
        QP1 qp1A0Q = AbstractC50866Og1.A0Q();
        C40691qE c40691qE = (C40691qE) C272118f.A01(16674);
        this.A00 = c41671JlV;
        this.A02 = qp1A0Q;
        this.A01 = false;
        this.A03 = c40691qE;
    }
}
