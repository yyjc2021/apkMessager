package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tic, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public class C59124Tic implements U8F {
    public long A00;
    public U8G A01;
    public U8G A03;
    public U8G A04;
    public U8G A05;
    public U8G A06;
    public U8I A07;
    public U8I A08;
    public boolean A09;
    public final U8I A0B;
    public final List A0C;
    public static final U8G A0E = new C59125Tid(-0.4f, 0.4f);
    public static final String A0D = C59124Tic.class.getName();
    public final U8G A0A = A0E;
    public U8G A02 = null;

    public C59124Tic(List list) {
        C59126Tie c59126Tie = C59126Tie.A02;
        this.A05 = c59126Tie;
        this.A06 = c59126Tie;
        this.A01 = c59126Tie;
        this.A04 = c59126Tie;
        this.A03 = c59126Tie;
        this.A00 = 50L;
        this.A07 = C59129Tih.A02;
        this.A08 = C59129Tih.A01;
        C59126Tie c59126Tie2 = new C59126Tie(255.0f);
        C59129Tih c59129Tih = new C59129Tih();
        c59129Tih.A00 = c59126Tie2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c59129Tih;
        this.A0C = AnonymousClass001.A0v(list);
    }

    public SkB A00(SkB skB) {
        if (!(this instanceof C25813CDz)) {
            if (skB != null && (skB instanceof SKL)) {
                ((SKL) skB).A01(this);
                return skB;
            }
            SKL skl = new SKL();
            skl.A01(this);
            return skl;
        }
        C25813CDz c25813CDz = (C25813CDz) this;
        if (skB != null && (skB instanceof SKK)) {
            ((SKL) skB).A01(c25813CDz);
            return skB;
        }
        SKK skk = new SKK();
        skk.A01(c25813CDz);
        skk.A02 = c25813CDz;
        skk.A01 = c25813CDz.A00.AVs();
        skk.A00 = c25813CDz.A05.AVs();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return skk;
    }

    public void A01(U8G u8g) {
        C59129Tih c59129Tih = new C59129Tih();
        c59129Tih.A00 = u8g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c59129Tih;
    }

    @Override // p000X.U8F
    public long AjQ() {
        return this.A00;
    }
}
