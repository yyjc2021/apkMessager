package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.common.collect.ImmutableList;
import java.util.zip.Inflater;

/* renamed from: X.RIs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54694RIs implements InterfaceC55843Rqq {
    public C6OJ A00;
    public C6OJ A01;
    public QXH A02;
    public Inflater A03;

    /* JADX WARN: Removed duplicated region for block: B:73:0x01ae  */
    @Override // p000X.InterfaceC55843Rqq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CgV(InterfaceC56100Rvq interfaceC56100Rvq, QIQ qiq, byte[] bArr, int i, int i2) {
        ImmutableList immutableListM410of;
        Rect rect;
        AbstractC50866Og1.A1E(this.A01, bArr, i2, i);
        Inflater inflater = this.A03;
        if (inflater == null) {
            inflater = new Inflater();
            this.A03 = inflater;
        }
        C6OJ c6oj = this.A01;
        AbstractC50866Og1.A1D(c6oj, this.A00, inflater);
        QXH qxh = this.A02;
        qxh.A05 = false;
        qxh.A04 = null;
        qxh.A00 = -1;
        qxh.A01 = -1;
        int iA05 = c6oj.A05();
        if (iA05 < 2 || c6oj.A0G() != iA05) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            int[] iArr = qxh.A07;
            if (iArr != null && qxh.A06) {
                int iA0A = AbstractC50863Ofy.A0A(c6oj, c6oj.A0G() - 2);
                while (c6oj.A01 < iA0A && c6oj.A05() > 0) {
                    switch (c6oj.A0B()) {
                        case 3:
                            if (c6oj.A05() < 2) {
                                break;
                            } else {
                                int iA0B = c6oj.A0B();
                                int iA0B2 = c6oj.A0B();
                                int[] iArr2 = qxh.A08;
                                int i3 = iA0B >> 4;
                                if (i3 < 0 || i3 >= iArr.length) {
                                    i3 = 0;
                                }
                                iArr2[3] = iArr[i3];
                                int i4 = iA0B & 15;
                                if (i4 < 0 || i4 >= iArr.length) {
                                    i4 = 0;
                                }
                                iArr2[2] = iArr[i4];
                                int i5 = iA0B2 >> 4;
                                if (i5 < 0 || i5 >= iArr.length) {
                                    i5 = 0;
                                }
                                iArr2[1] = iArr[i5];
                                int i6 = iA0B2 & 15;
                                if (i6 < 0 || i6 >= iArr.length) {
                                    i6 = 0;
                                }
                                iArr2[0] = iArr[i6];
                                qxh.A05 = true;
                            }
                            break;
                        case 4:
                            if (c6oj.A05() < 2 || !qxh.A05) {
                                break;
                            } else {
                                int iA0B3 = c6oj.A0B();
                                int iA0B4 = c6oj.A0B();
                                int[] iArr3 = qxh.A08;
                                AbstractC50866Og1.A1X(iArr3, iArr3[3], iA0B3 >> 4, 3);
                                AbstractC50866Og1.A1X(iArr3, iArr3[2], iA0B3 & 15, 2);
                                AbstractC50866Og1.A1X(iArr3, iArr3[1], iA0B4 >> 4, 1);
                                AbstractC50866Og1.A1X(iArr3, iArr3[0], iA0B4 & 15, 0);
                            }
                            break;
                        case 5:
                            if (c6oj.A05() < 6) {
                                break;
                            } else {
                                qxh.A04 = AbstractC50867Og2.A0M(c6oj);
                            }
                        case 6:
                            if (c6oj.A05() < 4) {
                                break;
                            } else {
                                qxh.A00 = c6oj.A0G();
                                qxh.A01 = c6oj.A0G();
                            }
                    }
                }
            }
            if (qxh.A07 != null && qxh.A06 && qxh.A05 && (rect = qxh.A04) != null && qxh.A00 != -1 && qxh.A01 != -1 && rect.width() >= 2 && qxh.A04.height() >= 2) {
                Rect rect2 = qxh.A04;
                int[] iArr4 = new int[rect2.width() * rect2.height()];
                C133336Oj c133336Oj = new C133336Oj();
                c6oj.A0X(qxh.A00);
                c133336Oj.A09(c6oj);
                QXH.A00(rect2, c133336Oj, qxh, iArr4, true);
                c6oj.A0X(qxh.A01);
                c133336Oj.A09(c6oj);
                QXH.A00(rect2, c133336Oj, qxh, iArr4, false);
                immutableListM410of = ImmutableList.m411of((Object) new C53730QZt(Bitmap.createBitmap(iArr4, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), null, null, null, rect2.top / qxh.A02, rect2.left / qxh.A03, -3.4028235E38f, rect2.width() / qxh.A03, rect2.height() / qxh.A02, 0.0f, 0, 0, 0, Integer.MIN_VALUE, -16777216, Integer.MIN_VALUE, 0, false));
            }
        }
        interfaceC56100Rvq.accept(new C53488QJr(immutableListM410of, -9223372036854775807L, 5000000L));
    }

    @Override // p000X.InterfaceC55843Rqq
    public /* synthetic */ void reset() {
    }
}
