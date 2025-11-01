package p000X;

import android.database.Cursor;
import java.util.Arrays;

/* renamed from: X.4rp */
/* loaded from: classes4.dex */
public final class C103094rp extends C79E {
    public Cursor A00;
    public double[] A01;
    public int[] A02;
    public long[] A03;
    public String[] A04;
    public byte[][] A05;

    private final void A00() {
        if (this.A00 == null) {
            this.A00 = super.A01.CkJ(new InterfaceC163417kQ() { // from class: X.4rq
                @Override // p000X.InterfaceC163417kQ
                public void ABz(InterfaceC165547oB interfaceC165547oB) {
                    C103094rp c103094rp = this.A00;
                    int length = c103094rp.A02.length;
                    for (int i = 1; i < length; i++) {
                        int i2 = c103094rp.A02[i];
                        if (i2 == 1) {
                            interfaceC165547oB.ABr(i, c103094rp.A03[i]);
                        } else if (i2 == 2) {
                            interfaceC165547oB.ABm(i, c103094rp.A01[i]);
                        } else if (i2 == 3) {
                            String str = c103094rp.A04[i];
                            if (str == null) {
                                C24750yX.A0F(str);
                            }
                            interfaceC165547oB.ABw(i, str);
                        } else if (i2 == 4) {
                            byte[] bArr = c103094rp.A05[i];
                            C24750yX.A0F(bArr);
                            interfaceC165547oB.ABk(i, bArr);
                        } else if (i2 == 5) {
                            interfaceC165547oB.ABs(i);
                        }
                    }
                }

                @Override // p000X.InterfaceC163417kQ
                public String BF5() {
                    return ((C79E) this.A00).A02;
                }
            });
        }
    }

    public static final void A01(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            AbstractC103134ru.A02("column index out of range", 25);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABk(int i, byte[] bArr) {
        C24750yX.A0G(bArr, 1);
        A02();
        int i2 = i + 1;
        int[] iArr = this.A02;
        if (iArr.length < i2) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
            C24750yX.A0C(iArrCopyOf);
            this.A02 = iArrCopyOf;
        }
        byte[][] bArr2 = this.A05;
        if (bArr2.length < i2) {
            Object[] objArrCopyOf = Arrays.copyOf(bArr2, i2);
            C24750yX.A0C(objArrCopyOf);
            bArr2 = (byte[][]) objArrCopyOf;
            this.A05 = bArr2;
        }
        this.A02[i] = 4;
        bArr2[i] = bArr;
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABm(int i, double d) {
        A02();
        int i2 = i + 1;
        int[] iArr = this.A02;
        if (iArr.length < i2) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
            C24750yX.A0C(iArrCopyOf);
            this.A02 = iArrCopyOf;
        }
        double[] dArrCopyOf = this.A01;
        if (dArrCopyOf.length < i2) {
            dArrCopyOf = Arrays.copyOf(dArrCopyOf, i2);
            C24750yX.A0C(dArrCopyOf);
            this.A01 = dArrCopyOf;
        }
        this.A02[i] = 2;
        dArrCopyOf[i] = d;
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABr(int i, long j) {
        if (super.A00) {
            A02();
        }
        int i2 = i + 1;
        int[] iArr = this.A02;
        if (iArr.length < i2) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
            C24750yX.A0C(iArrCopyOf);
            this.A02 = iArrCopyOf;
        }
        long[] jArrCopyOf = this.A03;
        if (jArrCopyOf.length < i2) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
            C24750yX.A0C(jArrCopyOf);
            this.A03 = jArrCopyOf;
        }
        this.A02[i] = 1;
        jArrCopyOf[i] = j;
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABs(int i) {
        A02();
        int i2 = i + 1;
        int[] iArrCopyOf = this.A02;
        if (iArrCopyOf.length < i2) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i2);
            C24750yX.A0C(iArrCopyOf);
            this.A02 = iArrCopyOf;
        }
        iArrCopyOf[i] = 5;
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABy(int i, String str) {
        C24750yX.A0G(str, 1);
        if (super.A00) {
            A02();
        }
        int i2 = i + 1;
        int[] iArr = this.A02;
        if (iArr.length < i2) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
            C24750yX.A0C(iArrCopyOf);
            this.A02 = iArrCopyOf;
        }
        String[] strArr = this.A04;
        if (strArr.length < i2) {
            Object[] objArrCopyOf = Arrays.copyOf(strArr, i2);
            C24750yX.A0C(objArrCopyOf);
            strArr = (String[]) objArrCopyOf;
            this.A04 = strArr;
        }
        this.A02[i] = 3;
        strArr[i] = str;
    }

    @Override // p000X.InterfaceC44831L7o
    public String BIV(int i) {
        if (super.A00) {
            A02();
        }
        Cursor cursor = this.A00;
        if (cursor == null) {
            AbstractC103134ru.A01("no row");
            throw C0RU.createAndThrow();
        }
        A01(cursor, i);
        String string = cursor.getString(i);
        C24750yX.A0C(string);
        return string;
    }

    @Override // p000X.InterfaceC44831L7o
    public boolean DD4() {
        if (super.A00) {
            A02();
        }
        A00();
        Cursor cursor = this.A00;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC44831L7o, java.lang.AutoCloseable
    public void close() {
        if (!super.A00) {
            this.A02 = new int[0];
            this.A03 = new long[0];
            this.A01 = new double[0];
            this.A04 = new String[0];
            this.A05 = new byte[0][];
            reset();
        }
        super.A00 = true;
    }

    @Override // p000X.InterfaceC44831L7o
    public byte[] getBlob(int i) {
        if (super.A00) {
            A02();
        }
        Cursor cursor = this.A00;
        if (cursor == null) {
            AbstractC103134ru.A01("no row");
            throw C0RU.createAndThrow();
        }
        A01(cursor, i);
        byte[] blob = cursor.getBlob(i);
        C24750yX.A0C(blob);
        return blob;
    }

    @Override // p000X.InterfaceC44831L7o
    public int getColumnCount() {
        if (super.A00) {
            A02();
        }
        A00();
        Cursor cursor = this.A00;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // p000X.InterfaceC44831L7o
    public String getColumnName(int i) {
        if (super.A00) {
            A02();
        }
        A00();
        Cursor cursor = this.A00;
        if (cursor == null) {
            throw AnonymousClass001.A0O();
        }
        A01(cursor, i);
        String columnName = cursor.getColumnName(i);
        C24750yX.A0C(columnName);
        return columnName;
    }

    @Override // p000X.InterfaceC44831L7o
    public double getDouble(int i) {
        A02();
        Cursor cursor = this.A00;
        if (cursor != null) {
            A01(cursor, i);
            return cursor.getDouble(i);
        }
        AbstractC103134ru.A01("no row");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public long getLong(int i) {
        if (super.A00) {
            A02();
        }
        Cursor cursor = this.A00;
        if (cursor != null) {
            A01(cursor, i);
            return cursor.getLong(i);
        }
        AbstractC103134ru.A01("no row");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public boolean isNull(int i) {
        if (super.A00) {
            A02();
        }
        Cursor cursor = this.A00;
        if (cursor != null) {
            A01(cursor, i);
            return cursor.isNull(i);
        }
        AbstractC103134ru.A01("no row");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public void reset() {
        if (super.A00) {
            A02();
        }
        Cursor cursor = this.A00;
        if (cursor != null) {
            cursor.close();
        }
        this.A00 = null;
    }
}
