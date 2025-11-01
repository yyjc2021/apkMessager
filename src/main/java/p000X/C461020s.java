package p000X;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: X.20s */
/* loaded from: classes2.dex */
public final class C461020s implements C4KR, InterfaceC76143eZ {
    public final C0M4 A02 = new C271818c(131160);
    public final C0M4 A04 = new C271818c(16814);
    public final C0M4 A01 = new C271818c(65725);
    public final C0M4 A03 = new C271818c(67293);
    public long A00 = 0;
    public final C0M4 A05 = new C056602h(new C62302s0(this, 4));

    /* JADX WARN: Removed duplicated region for block: B:108:0x007f A[Catch: all -> 0x00e6, TryCatch #0 {, blocks: (B:75:0x0003, B:130:0x00e4, B:88:0x001e, B:90:0x0025, B:100:0x0048, B:102:0x004c, B:104:0x005e, B:105:0x0064, B:106:0x006a, B:112:0x0091, B:113:0x00a3, B:115:0x00a9, B:117:0x00b5, B:120:0x00c1, B:122:0x00c8, B:124:0x00d0, B:126:0x00d6, B:127:0x00db, B:129:0x00e1, B:107:0x0071, B:95:0x0037, B:99:0x0042, B:98:0x003e, B:108:0x007f, B:110:0x0083), top: B:135:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0091 A[Catch: all -> 0x00e6, TryCatch #0 {, blocks: (B:75:0x0003, B:130:0x00e4, B:88:0x001e, B:90:0x0025, B:100:0x0048, B:102:0x004c, B:104:0x005e, B:105:0x0064, B:106:0x006a, B:112:0x0091, B:113:0x00a3, B:115:0x00a9, B:117:0x00b5, B:120:0x00c1, B:122:0x00c8, B:124:0x00d0, B:126:0x00d6, B:127:0x00db, B:129:0x00e1, B:107:0x0071, B:95:0x0037, B:99:0x0042, B:98:0x003e, B:108:0x007f, B:110:0x0083), top: B:135:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C461020s c461020s, int i, long j) {
        C95134cq c95134cqA00;
        C0M4 c0m4 = c461020s.A05;
        synchronized (c0m4) {
            C81023pX c81023pX = (C81023pX) c0m4.get();
            if (i == 0) {
                if (c81023pX.A06 != null) {
                    c95134cqA00 = C81023pX.A00(c81023pX, i, j / 1000);
                    c81023pX.A06 = null;
                    c81023pX.A03 = 0L;
                    if (c95134cqA00 != null) {
                        C55842eX c55842eX = (C55842eX) c461020s.A04.get();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (AbstractC88684Bk abstractC88684Bk : c55842eX.A00) {
                            if (abstractC88684Bk.BXT()) {
                                arrayListA0t.add(abstractC88684Bk.A00().intValue() != 0 ? "ZR" : "DT");
                            }
                        }
                        C56332fO c56332fO = c95134cqA00.A00;
                        if (C0JZ.A00(c56332fO) && !arrayListA0t.isEmpty()) {
                            c56332fO.A0D("enabled_features", arrayListA0t);
                        }
                        if (C0JZ.A00(c56332fO)) {
                            c56332fO.Beo();
                        }
                    }
                }
            } else if (i == 1) {
                long j2 = j / 1000;
                if (j2 > c81023pX.A03) {
                    long j3 = j2 - c81023pX.A02;
                    if (j3 < 0 || j3 >= 64) {
                        c95134cqA00 = c81023pX.A06 == null ? null : C81023pX.A00(c81023pX, 1, j2);
                        c81023pX.A06 = null;
                        c81023pX.A03 = 0L;
                    } else {
                        c95134cqA00 = null;
                    }
                    int[] iArr = c81023pX.A06;
                    if (iArr == null) {
                        c81023pX.A03 = j2;
                        c81023pX.A02 = j2;
                        c81023pX.A06 = new int[]{1, 0};
                        C1MV c1mv = c81023pX.A04;
                        if (c1mv != null) {
                            c81023pX.A05 = c1mv.A06();
                        }
                        c81023pX.A01++;
                    } else {
                        int i2 = (int) j3;
                        int i3 = i2 >> 5;
                        iArr[i3] = (1 << (i2 & 31)) | iArr[i3];
                        c81023pX.A03 = j2;
                    }
                    c81023pX.A00++;
                    if (c95134cqA00 != null) {
                    }
                }
            } else if (i == 2 || i == 3 || i == 5 || i == 6) {
            }
        }
    }

    @Override // p000X.C4KR
    public void CZK(long j) {
        long j2 = j / 1000;
        if (j2 > this.A00) {
            A00(this, 1, j);
            this.A00 = j2;
        }
    }

    @Override // p000X.C4KR
    public void CaX(long j) {
        long j2 = j / 1000;
        if (j2 > this.A00) {
            A00(this, 1, j);
            this.A00 = j2;
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
        A00(this, 6, C18P.A0D(this.A02));
    }
}
