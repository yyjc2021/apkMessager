package p000X;

import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import androidx.compose.p002ui.layout.WindowInsetsRulers;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;

/* renamed from: X.Hq7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC37414Hq7 extends C0VN implements Runnable, InterfaceC11400Ue, View.OnAttachStateChangeListener {
    public static final String __redex_internal_original_name = "InsetsListener";
    public C56376S3v A00;
    public AbstractC56237Ryl A01;
    public InterfaceC60167UBx A02;
    public SnapshotStateList A03;
    public AndroidComposeView A04;
    public int A05;
    public C0A1 A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0093 A[PHI: r24 r25
      0x0093: PHI (r24v14 boolean) = (r24v13 boolean), (r24v15 boolean) binds: [B:6:0x0033, B:18:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r25v24 boolean) = (r25v23 boolean), (r25v25 boolean) binds: [B:6:0x0033, B:18:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0129 A[PHI: r24 r25
      0x0129: PHI (r24v8 boolean) = (r24v7 boolean), (r24v9 boolean) binds: [B:25:0x00b3, B:40:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r25v18 boolean) = (r25v17 boolean), (r25v19 boolean) binds: [B:25:0x00b3, B:40:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(C0A1 c0a1) {
        long j;
        long safeInsetTop;
        THB thb = AbstractC41557JjZ.A00;
        int[] iArr = thb.A02;
        Object[] objArr = thb.A04;
        long[] jArr = thb.A03;
        int length = jArr.length - 2;
        char c = 7;
        boolean z = false;
        boolean z2 = false;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j2 = jArr[i];
                if ((j2 & ((j2 ^ (-1)) << c) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((j2 & 255) < 128) {
                            int i4 = (i << 3) + i3;
                            int i5 = iArr[i4];
                            Object obj = objArr[i4];
                            C0PO c0poA0o = AbstractC36435HSq.A0o(c0a1, i5);
                            long j3 = (c0poA0o.A02 << 16) | (c0poA0o.A03 << 32) | (c0poA0o.A01 << 48) | c0poA0o.A00;
                            Object objA04 = this.A01.A04(obj);
                            C24750yX.A0F(objA04);
                            JUV juv = (JUV) objA04;
                            if (j3 != juv.A00) {
                                juv.A00 = j3;
                                z = true;
                                if (!AnonymousClass001.A1O((j3 > 0L ? 1 : (j3 == 0L ? 0 : -1)))) {
                                    z2 = true;
                                }
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                    c = 7;
                }
            }
        }
        C56373S3s c56373S3s = AbstractC41557JjZ.A01;
        int[] iArr2 = c56373S3s.A02;
        Object[] objArr2 = c56373S3s.A04;
        long[] jArr2 = c56373S3s.A03;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i6 = 0;
            while (true) {
                long j4 = jArr2[i6];
                if ((((j4 ^ (-1)) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - (((i6 - length2) ^ (-1)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((j4 & 255) < 128) {
                            int i9 = (i6 << 3) + i8;
                            int i10 = iArr2[i9];
                            Object objA042 = this.A01.A04(objArr2[i9]);
                            C24750yX.A0F(objA042);
                            JUV juv2 = (JUV) objA042;
                            if (i10 != 8) {
                                C0PO c0poA0D = c0a1.A00.A0D(i10);
                                long j5 = (c0poA0D.A01 << 48) | (c0poA0D.A03 << 32) | (c0poA0D.A02 << 16) | c0poA0D.A00;
                                if (juv2.A01 != j5) {
                                    juv2.A01 = j5;
                                    z = true;
                                    if (!AnonymousClass001.A1O((j5 > 0L ? 1 : (j5 == 0L ? 0 : -1)))) {
                                        z2 = true;
                                    }
                                }
                            }
                            juv2.A08.D60(Boolean.valueOf(c0a1.A00.A0J(i10)));
                        }
                        j4 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    } else if (i6 == length2) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
        }
        C0UL c0ulA05 = c0a1.A00.A05();
        if (c0ulA05 == null) {
            j = 0;
        } else {
            C0PO c0poA00 = c0ulA05.A00();
            j = (c0poA00.A01 << 48) | (c0poA00.A03 << 32) | (c0poA00.A02 << 16) | c0poA00.A00;
        }
        AbstractC56237Ryl abstractC56237Ryl = this.A01;
        A0I a0i = WindowInsetsRulers.A00;
        Object objA043 = abstractC56237Ryl.A04(A0I.A08);
        C24750yX.A0F(objA043);
        JUV juv3 = (JUV) objA043;
        if (juv3.A00 != j) {
            juv3.A00 = j;
            juv3.A01 = j;
            z = true;
            if (!AnonymousClass001.A1O((j > 0L ? 1 : (j == 0L ? 0 : -1)))) {
                z2 = true;
            }
        }
        if (c0ulA05 == null) {
            safeInsetTop = 0;
        } else {
            DisplayCutout displayCutout = c0ulA05.A00;
            int safeInsetLeft = displayCutout.getSafeInsetLeft();
            safeInsetTop = (displayCutout.getSafeInsetTop() << 32) | (safeInsetLeft << 48) | (displayCutout.getSafeInsetRight() << 16) | displayCutout.getSafeInsetBottom();
        }
        Object objA044 = abstractC56237Ryl.A04(A0I.A01);
        C24750yX.A0F(objA044);
        JUV juv4 = (JUV) objA044;
        if (safeInsetTop != juv4.A00) {
            juv4.A00 = safeInsetTop;
            juv4.A01 = safeInsetTop;
            z = true;
            if (!AnonymousClass001.A1O((safeInsetTop > 0L ? 1 : (safeInsetTop == 0L ? 0 : -1)))) {
                z2 = true;
            }
        }
        if (c0ulA05 != null) {
            List<Rect> boundingRects = c0ulA05.A00.getBoundingRects();
            int size = boundingRects.size();
            C56376S3v c56376S3v = this.A00;
            if (size < c56376S3v.A00) {
                c56376S3v.A05(boundingRects.size(), c56376S3v.A00);
                SnapshotStateList snapshotStateList = this.A03;
                snapshotStateList.A00(boundingRects.size(), snapshotStateList.size());
                z = true;
            } else {
                int size2 = boundingRects.size() - c56376S3v.A00;
                int i11 = 0;
                while (i11 < size2) {
                    c56376S3v.A06(AbstractC36440HSv.A0I(boundingRects.get(c56376S3v.A00)));
                    this.A03.add(new K2L(AbstractC10760Rg.A0V("display cutout rect ", c56376S3v.A00)));
                    i11++;
                    z = true;
                }
            }
            int size3 = boundingRects.size();
            for (int i12 = 0; i12 < size3; i12++) {
                Rect rect = boundingRects.get(i12);
                MutableState mutableState = (MutableState) c56376S3v.A01(i12);
                if (!C24750yX.areEqual(mutableState.getValue(), rect)) {
                    mutableState.D60(rect);
                    z = true;
                }
            }
            if (boundingRects.isEmpty()) {
            }
            if (z) {
                return;
            }
            InterfaceC60167UBx interfaceC60167UBx = this.A02;
            interfaceC60167UBx.D0D(interfaceC60167UBx.Atu() + 1);
            TUt.A05();
            return;
        }
        C56376S3v c56376S3v2 = this.A00;
        if (c56376S3v2.A00 > 0) {
            c56376S3v2.A04();
            this.A03.clear();
            z = true;
        }
        if (!z2 && this.A02.Atu() == 0) {
            return;
        }
        if (z) {
        }
    }

    @Override // p000X.C0VN
    public C0A1 A01(C0A1 c0a1, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0VV c0vv = (C0VV) list.get(i);
            Object objA02 = AbstractC41557JjZ.A01.A02(c0vv.A00.A07());
            if (objA02 != null) {
                Object objA04 = this.A01.A04(objA02);
                C24750yX.A0F(objA04);
                JUV juv = (JUV) objA04;
                if (AnonymousClass001.A1U(juv.A07.getValue())) {
                    juv.A05.Cz8(c0vv.A00.A06());
                    juv.A04.Cz8(0.0f);
                    juv.A06.D15(c0vv.A00.A08());
                }
            }
        }
        A00(c0a1);
        return c0a1;
    }

    @Override // p000X.C0VN
    public void A02(C0VM c0vm, C0VV c0vv) {
        C0A1 c0a1 = this.A06;
        this.A07 = false;
        this.A06 = null;
        if (c0vv.A00.A08() <= 0 || c0a1 == null) {
            return;
        }
        int iA07 = c0vv.A00.A07();
        this.A05 |= iA07;
        Object objA02 = AbstractC41557JjZ.A01.A02(iA07);
        if (objA02 != null) {
            Object objA04 = this.A01.A04(objA02);
            C24750yX.A0F(objA04);
            JUV juv = (JUV) objA04;
            C0PO c0poA0o = AbstractC36435HSq.A0o(c0a1, iA07);
            long j = c0poA0o.A00 | (c0poA0o.A01 << 48) | (c0poA0o.A03 << 32) | (c0poA0o.A02 << 16);
            long j2 = juv.A00;
            if (j != j2) {
                juv.A02 = j2;
                juv.A03 = j;
                juv.A07.D60(true);
                juv.A05.Cz8(c0vv.A00.A06());
                juv.A04.Cz8(0.0f);
                juv.A06.D15(c0vv.A00.A08());
                InterfaceC60167UBx interfaceC60167UBx = this.A02;
                interfaceC60167UBx.D0D(interfaceC60167UBx.Atu() + 1);
                TUt.A05();
            }
        }
    }

    @Override // p000X.C0VN
    public void A03(C0VV c0vv) {
        this.A07 = false;
        int iA07 = c0vv.A00.A07();
        this.A05 &= iA07 ^ (-1);
        this.A06 = null;
        Object objA02 = AbstractC41557JjZ.A01.A02(iA07);
        if (objA02 != null) {
            Object objA04 = this.A01.A04(objA02);
            C24750yX.A0F(objA04);
            JUV juv = (JUV) objA04;
            L0E l0e = juv.A05;
            l0e.Cz8(0.0f);
            juv.A04.Cz8(1.0f);
            juv.A06.D15(0L);
            l0e.Cz8(0.0f);
            juv.A07.D60(false);
            juv.A02 = -1L;
            juv.A03 = -1L;
            InterfaceC60167UBx interfaceC60167UBx = this.A02;
            interfaceC60167UBx.D0D(interfaceC60167UBx.Atu() + 1);
            TUt.A05();
        }
    }

    @Override // p000X.C0VN
    public void A04(C0VV c0vv) {
        this.A07 = true;
    }

    @Override // p000X.InterfaceC11400Ue
    public C0A1 BpV(View view, C0A1 c0a1) {
        if (this.A07) {
            this.A06 = c0a1;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (this.A05 == 0) {
            A00(c0a1);
            return c0a1;
        }
        return c0a1;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        View view2;
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            view = view2;
        }
        C0B9.A00(view, this);
        C0VV.A01(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        View view2;
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            view = view2;
        }
        C0B9.A00(view, null);
        C0VV.A01(view, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.A07) {
            this.A05 = 0;
            this.A07 = false;
            C0A1 c0a1 = this.A06;
            if (c0a1 != null) {
                A00(c0a1);
                this.A06 = null;
            }
        }
    }
}
