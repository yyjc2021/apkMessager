package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TbI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58706TbI implements InterfaceC60141UAh {

    /* renamed from: $t */
    public final int f3352$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C58706TbI(C58602TZa c58602TZa, InterfaceC60141UAh interfaceC60141UAh, InterfaceC60141UAh interfaceC60141UAh2, int i, int i2) {
        this.f3352$t = i2;
        this.A03 = c58602TZa;
        this.A00 = i;
        this.A02 = interfaceC60141UAh2;
        this.A01 = interfaceC60141UAh;
    }

    @Override // p000X.InterfaceC60141UAh
    public Map AYY() {
        return ((InterfaceC60141UAh) this.A01).AYY();
    }

    @Override // p000X.InterfaceC60141UAh
    public Function1 BBU() {
        return ((InterfaceC60141UAh) this.A01).BBU();
    }

    @Override // p000X.InterfaceC60141UAh
    public void ChG() {
        int i = this.f3352$t;
        Object obj = this.A03;
        if (i != 0) {
            C58602TZa c58602TZa = (C58602TZa) obj;
            c58602TZa.A01 = this.A00;
            ((InterfaceC60141UAh) this.A02).ChG();
            c58602TZa.A07(c58602TZa.A01);
            return;
        }
        C58602TZa c58602TZa2 = (C58602TZa) obj;
        c58602TZa2.A00 = this.A00;
        ((InterfaceC60141UAh) this.A02).ChG();
        C42121sv c42121sv = c58602TZa2.A04;
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i2, length);
                for (int i3 = 0; i3 < iA06; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i2 << 3) + i3;
                        Object obj2 = c42121sv.A03[i4];
                        UAU uau = (UAU) c42121sv.A04[i4];
                        C59779TxW c59779TxW = c58602TZa2.A09;
                        Object[] objArr = c59779TxW.A01;
                        int i5 = c59779TxW.A00;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                break;
                            }
                            if (AbstractC56224RyX.A1U(obj2, objArr, i6)) {
                                if (i6 < 0 || i6 >= c58602TZa2.A00) {
                                    break;
                                }
                            } else {
                                i6++;
                            }
                        }
                        uau.dispose();
                        c42121sv.A09(i4);
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // p000X.InterfaceC60141UAh
    public int getHeight() {
        return ((InterfaceC60141UAh) this.A01).getHeight();
    }

    @Override // p000X.InterfaceC60141UAh
    public int getWidth() {
        return ((InterfaceC60141UAh) this.A01).getWidth();
    }
}
