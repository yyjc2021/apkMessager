package p000X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TsZ implements Iterable, U63, C0SI {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C56373S3s A04;
    public HashMap A06;
    public boolean A07;
    public int[] A08 = new int[0];
    public Object[] A09 = new Object[0];
    public ArrayList A05 = AnonymousClass001.A0t();

    public final THU A00() {
        if (this.A07) {
            throw AnonymousClass001.A0P("Cannot read while a writer is pending");
        }
        this.A01++;
        THU thu = new THU();
        thu.A07 = this;
        thu.A09 = this.A08;
        int i = this.A00;
        thu.A03 = i;
        thu.A0A = this.A09;
        thu.A05 = this.A02;
        thu.A00 = i;
        thu.A04 = -1;
        thu.A06 = new TH6();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return thu;
    }

    public final TWI A01() {
        String str;
        if (this.A07) {
            str = "Cannot start a writer when another writer is pending";
        } else {
            if (this.A01 <= 0) {
                this.A07 = true;
                this.A03++;
                TWI twi = new TWI();
                twi.A0H = this;
                int[] iArr = this.A08;
                twi.A0L = iArr;
                Object[] objArr = this.A09;
                twi.A0M = objArr;
                twi.A0I = this.A05;
                twi.A0J = this.A06;
                twi.A0C = this.A04;
                int i = this.A00;
                twi.A05 = i;
                twi.A04 = (iArr.length / 5) - i;
                int i2 = this.A02;
                twi.A0B = i2;
                twi.A09 = objArr.length - i2;
                twi.A0A = i;
                twi.A0G = new TH6();
                twi.A0E = new TH6();
                twi.A0F = new TH6();
                twi.A01 = i;
                twi.A08 = -1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return twi;
            }
            str = "Cannot start a writer when a reader is pending";
        }
        AbstractC11020Sm.A0H(str);
        throw C0RU.createAndThrow();
    }

    public final void A02() {
        this.A04 = new C56373S3s(6);
    }

    public final void A03() {
        this.A06 = AnonymousClass001.A0w();
    }

    public final void A04(int i) {
        int i2;
        ArrayList arrayList;
        int iA00;
        Object obj;
        HashMap map = this.A06;
        if (map != null) {
            if (this.A07) {
                AbstractC11020Sm.A0H("use active SlotWriter to crate an anchor for location instead");
                throw C0RU.createAndThrow();
            }
            if (i < 0 || i >= (i2 = this.A00) || (iA00 = AbstractC57374SmE.A00((arrayList = this.A05), i, i2)) < 0 || (obj = arrayList.get(iA00)) == null) {
                return;
            }
            map.get(obj);
        }
    }

    public boolean A05() {
        return this.A00 == 0;
    }

    public final boolean A06() {
        return this.A00 > 0 && (this.A08[1] & 67108864) != 0;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new TxB(this, 0, this.A00);
    }
}
