package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class PPJ extends AbstractC54629REl {
    public PPK A00;
    public final PPK A01;

    public PPJ(PPK defaultInstance) {
        this.A01 = defaultInstance;
        if ((defaultInstance.memoizedSerializedSize & Integer.MIN_VALUE) != 0) {
            throw AnonymousClass001.A0L("Default instance must be immutable.");
        }
        this.A00 = (PPK) defaultInstance.A0G(C0RG.A0N);
    }

    public static PPK A00(PPJ ppj) {
        ppj.A05();
        return ppj.A00;
    }

    public PPJ A02() {
        PPJ ppjA0C = AbstractC54628REk.A0C(this.A01);
        ppjA0C.A00 = A03();
        return ppjA0C;
    }

    public PPK A03() {
        PPK ppk = this.A00;
        if ((ppk.memoizedSerializedSize & Integer.MIN_VALUE) != 0) {
            AbstractC50864Ofz.A0h(ppk).Bi4(ppk);
            ppk.memoizedSerializedSize &= Integer.MAX_VALUE;
        }
        return this.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
    
        if (r1 != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PPK A04() {
        PPK ppkA03 = A03();
        byte bByteValue = ((Number) ppkA03.A0G(C0RG.A00)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue != 0) {
                boolean zBYN = AbstractC50864Ofz.A0h(ppkA03).BYN(ppkA03);
                ppkA03.A0G(C0RG.A01);
            }
            C55174Rbn c55174Rbn = new C55174Rbn("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
            c55174Rbn.missingFields = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw c55174Rbn;
        }
        return ppkA03;
    }

    public final void A05() {
        if ((this.A00.memoizedSerializedSize & Integer.MIN_VALUE) == 0) {
            PPK ppk = (PPK) this.A01.A0G(C0RG.A0N);
            AbstractC50864Ofz.A0h(ppk).Bjz(ppk, this.A00);
            this.A00 = ppk;
        }
    }

    public void A06(PPK message) {
        if (this.A01.equals(message)) {
            return;
        }
        PPK ppkA00 = A00(this);
        AbstractC50864Ofz.A0h(ppkA00).Bjz(ppkA00, message);
    }
}
