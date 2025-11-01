package p000X;

import android.database.Cursor;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SA9 extends AbstractC59761Tww {
    public Integer A00 = C0RG.A01;
    public Object A01;

    public Object A00() {
        Long lAT1;
        Long lAT12;
        if (!(this instanceof SA7)) {
            SA8 sa8 = (SA8) this;
            Cursor cursor = sa8.A02;
            if (cursor.isBeforeFirst()) {
                cursor.moveToNext();
            }
            if (cursor.isAfterLast()) {
                ((SA9) sa8).A00 = C0RG.A0C;
                return null;
            }
            long j = cursor.getLong(sa8.A01);
            String string = cursor.getString(sa8.A00);
            SgB sgB = new SgB();
            sgB.A00 = j;
            sgB.A02 = string;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            cursor.moveToNext();
            return sgB;
        }
        SA7 sa7 = (SA7) this;
        SkR skR = sa7.A02;
        if (!skR.A01() && !sa7.A03.A01()) {
            ((SA9) sa7).A00 = C0RG.A0C;
            return null;
        }
        Object objA00 = null;
        if (skR.A01()) {
            InterfaceC60102U7z interfaceC60102U7z = sa7.A00;
            if (!skR.A02) {
                skR.A00 = skR.A01.next();
                skR.A02 = true;
            }
            lAT1 = interfaceC60102U7z.AT1(skR.A00);
            Object obj = sa7.A04;
            if (obj != null) {
                boolean zA1T = C18O.A1T(sa7.A06.compare(lAT1, obj));
                StringBuilder sb = new StringBuilder("Left iterator keys must be strictly ascending. (");
                sb.append(sa7.A04);
                String strA0Z = AnonymousClass001.A0Z(lAT1, " ", sb);
                if (!zA1T) {
                    throw AnonymousClass001.A0P(String.valueOf(strA0Z));
                }
            }
        } else {
            lAT1 = null;
        }
        SkR skR2 = sa7.A03;
        if (skR2.A01()) {
            InterfaceC60102U7z interfaceC60102U7z2 = sa7.A01;
            if (!skR2.A02) {
                skR2.A00 = skR2.A01.next();
                skR2.A02 = true;
            }
            lAT12 = interfaceC60102U7z2.AT1(skR2.A00);
            Object obj2 = sa7.A05;
            if (obj2 != null) {
                boolean zA1T2 = C18O.A1T(sa7.A06.compare(lAT12, obj2));
                StringBuilder sb2 = new StringBuilder("Right iterator keys must be strictly ascending. (");
                sb2.append(sa7.A05);
                String strA0Z2 = AnonymousClass001.A0Z(lAT12, " ", sb2);
                if (!zA1T2) {
                    throw AnonymousClass001.A0P(String.valueOf(strA0Z2));
                }
            }
        } else {
            lAT12 = null;
        }
        if (skR.A01() || !skR2.A01()) {
            if (skR.A01() && !skR2.A01()) {
                Object objA002 = skR.A00();
                Sf2 sf2 = new Sf2();
                sf2.A00 = objA002;
                sf2.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return sf2;
            }
            int iCompare = sa7.A06.compare(lAT1, lAT12);
            if (iCompare > 0) {
                sa7.A05 = lAT12;
            } else {
                if (iCompare < 0) {
                    sa7.A04 = lAT1;
                    Object objA003 = skR.A00();
                    Sf2 sf22 = new Sf2();
                    sf22.A00 = objA003;
                    sf22.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return sf22;
                }
                sa7.A05 = lAT12;
                sa7.A04 = lAT1;
                objA00 = skR.A00();
            }
        }
        Object objA004 = skR2.A00();
        Sf2 sf23 = new Sf2();
        sf23.A00 = objA00;
        sf23.A01 = objA004;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sf23;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Integer num = this.A00;
        Integer num2 = C0RG.A0N;
        if (num == num2) {
            throw new IllegalStateException();
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 2) {
                this.A00 = num2;
                this.A01 = A00();
                if (this.A00 != C0RG.A0C) {
                    this.A00 = C0RG.A00;
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        this.A00 = C0RG.A01;
        return this.A01;
    }
}
