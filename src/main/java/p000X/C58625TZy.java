package p000X;

import java.util.List;

/* renamed from: X.TZy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58625TZy implements U7X {
    public final /* synthetic */ TWI A00;
    public final /* synthetic */ U7X A01;

    public C58625TZy(TWI twi, U7X u7x) {
        this.A01 = u7x;
        this.A00 = twi;
    }

    @Override // p000X.U7X
    public List ACh() {
        List listACh = this.A01.ACh();
        TWI twi = this.A00;
        int i = twi.A08;
        return i < 0 ? listACh : AbstractC12100Xa.A0e(listACh, AbstractC57381SmL.A00(twi, Integer.valueOf(TWI.A06(twi, twi.A0L, i)), i));
    }
}
