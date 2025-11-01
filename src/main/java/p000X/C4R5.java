package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.4R5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4R5 extends C79333mP {
    public transient C38421lP A00;
    public transient AbstractC65082x7 A01;
    public AbstractC38111ku _type;

    @NeverInline
    public C4R5(AbstractC78133k5 abstractC78133k5, C38421lP c38421lP, AbstractC65082x7 abstractC65082x7, String str) {
        super(abstractC78133k5, str);
        this._type = c38421lP.A05;
        this.A00 = c38421lP;
        this.A01 = abstractC65082x7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public static C4R5 A00(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku, String str) {
        C4R5 c4r5 = new C4R5(abstractC78133k5, str);
        c4r5._type = abstractC38111ku;
        c4r5.A00 = null;
        c4r5.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4r5;
    }
}
