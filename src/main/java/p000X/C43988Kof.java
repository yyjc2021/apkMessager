package p000X;

import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kof */
/* loaded from: classes8.dex */
public final class C43988Kof extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2606$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43988Kof(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        super(1);
        this.f2606$t = i3;
        this.A00 = i;
        if (i3 != 0) {
            this.A02 = iArr;
            this.A01 = i2;
            this.A03 = iArr2;
        } else {
            this.A03 = iArr;
            this.A01 = i2;
            this.A02 = iArr2;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f2606$t) {
            case 0:
                int iA01 = AnonymousClass001.A01(obj);
                C066307b c066307bA09 = AbstractC066207a.A09(0, this.A00);
                int[] iArr = (int[]) this.A03;
                int i = this.A01;
                int[] iArr2 = (int[]) this.A02;
                Iterator it = c066307bA09.iterator();
                while (it.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it) * i;
                    int i2 = iA03 + iA01;
                    if (iArr[i2] != BitmapExtKt.A00) {
                        int i3 = BitmapExtKt.A01;
                        iArr2[i2] = i3;
                        if (iA01 > 0) {
                            iArr2[(iA01 - 1) + iA03] = i3;
                        }
                        if (iA01 < i - 1) {
                            iArr2[iA01 + 1 + iA03] = i3;
                        }
                    }
                }
                break;
            case 1:
                int iA012 = AnonymousClass001.A01(obj);
                int i4 = this.A00;
                C066307b c066307bA092 = AbstractC066207a.A09(0, i4);
                int[] iArr3 = (int[]) this.A02;
                int i5 = this.A01;
                int[] iArr4 = (int[]) this.A03;
                Iterator it2 = c066307bA092.iterator();
                while (it2.hasNext()) {
                    int iA032 = AbstractC22352AkD.A03(it2);
                    int i6 = (iA032 * i5) + iA012;
                    if (iArr3[i6] != BitmapExtKt.A00) {
                        int i7 = BitmapExtKt.A01;
                        iArr4[i6] = i7;
                        if (iA032 > 0) {
                            iArr4[((iA032 - 1) * i5) + iA012] = i7;
                        }
                        if (iA032 < i4 - 1) {
                            iArr4[((iA032 + 1) * i5) + iA012] = i7;
                        }
                    }
                }
                break;
            case 2:
                int iA013 = AnonymousClass001.A01(obj);
                int i8 = this.A00;
                C066307b c066307bA093 = AbstractC066207a.A09(0, i8);
                int[] iArr5 = (int[]) this.A02;
                int i9 = this.A01;
                C03G c03g = (C03G) this.A03;
                Iterator it3 = c066307bA093.iterator();
                while (it3.hasNext()) {
                    int iA033 = AbstractC22352AkD.A03(it3);
                    int i10 = (iA033 * i9) + iA013;
                    int i11 = iArr5[i10];
                    int i12 = BitmapExtKt.A00;
                    if (i11 != i12) {
                        int i13 = iA013 - 1;
                        int i14 = iA013 + 1;
                        if (i13 <= i14) {
                            while (true) {
                                int i15 = iA033 - 1;
                                int i16 = iA033 + 1;
                                if (i15 <= i16) {
                                    while (true) {
                                        if (i13 < 0 || i13 >= i9 || i15 < 0 || i15 >= i8 || iArr5[(i15 * i9) + i13] != i12) {
                                            if (i15 != i16) {
                                                i15++;
                                            }
                                        }
                                    }
                                }
                                if (i13 != i14) {
                                    i13++;
                                }
                            }
                        }
                        ((int[]) c03g.element)[i10] = i12;
                    }
                }
                break;
            default:
                C2KK c2kk = (C2KK) obj;
                C24750yX.A0G(c2kk, 0);
                if (((IPH) this.A03).A03 && c2kk.A00 >= this.A00 && c2kk.A01 >= this.A01) {
                    C167327sI c167327sI = (C167327sI) this.A02;
                    if (c167327sI != null) {
                        c167327sI.ChJ(EnumC105054wK.A2g);
                        break;
                    }
                } else {
                    C167327sI c167327sI2 = (C167327sI) this.A02;
                    if (c167327sI2 != null) {
                        c167327sI2.Cgd(EnumC105054wK.A2g);
                        break;
                    }
                }
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43988Kof(Object obj, int i, Object obj2, int i2, int i3) {
        super(1);
        this.f2606$t = i3;
        this.A00 = i;
        this.A02 = obj;
        this.A01 = i2;
        this.A03 = obj2;
    }
}
