package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.H5k */
/* loaded from: classes7.dex */
public final class C35872H5k implements InterfaceC36400HRa {
    public int A00;
    public int A01;
    public C0SJ A02;
    public C0SJ A03;
    public C0SJ A04;
    public C0SJ A05;
    public TM8 A06;
    public C0NH A07;
    public C1CI A08;
    public C1Ae A09;
    public C273418w A0A;
    public SKE A0B;
    public List A0C;
    public boolean A0D;

    /* JADX WARN: Removed duplicated region for block: B:115:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00a1 A[Catch: all -> 0x014f, TryCatch #0 {all -> 0x014f, blocks: (B:108:0x0017, B:111:0x003d, B:122:0x0078, B:125:0x008a, B:127:0x0093, B:129:0x009b, B:131:0x00a1, B:133:0x00a9, B:135:0x00ad, B:136:0x00b2, B:138:0x00c4, B:139:0x00cd, B:141:0x00d5, B:143:0x00de, B:145:0x00e5, B:146:0x00eb, B:150:0x00f5, B:153:0x0107, B:154:0x010a, B:157:0x0118, B:159:0x0121, B:161:0x0129, B:163:0x0131, B:165:0x0139, B:167:0x0142), top: B:174:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00e5 A[SYNTHETIC] */
    @Override // p000X.InterfaceC36400HRa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CRo(InterfaceC182428iC interfaceC182428iC, int i, int i2, int i3) {
        boolean z;
        boolean z2;
        if (!this.A0D || interfaceC182428iC == null || i == -1) {
            return;
        }
        C02M.A05("BaseViewportMonitor.onScroll", -261071765);
        try {
            int i4 = this.A01;
            this.A00 = i;
            this.A01 = (i + i2) - 1;
            this.A04.clear();
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(this.A0A);
            int count = interfaceC182428iC.getCount();
            Object obj = null;
            int i5 = 0;
            for (int i6 = this.A00; i5 < i2 && i6 < count; i6++) {
                C35874H5m c35874H5m = (C35874H5m) interfaceC182428iC;
                Object itemAtPosition = c35874H5m.A00.getItemAtPosition(i6);
                int height = c35874H5m.A00.getHeight();
                SKE ske = this.A0B;
                ske.A05();
                int iA04 = ske.A04();
                View childAt = c35874H5m.A00.getChildAt(i5);
                C24750yX.A0C(childAt);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                if (top <= iA04) {
                    z = bottom <= iA04;
                }
                if (top >= height) {
                    z2 = bottom >= height;
                }
                if (!z && !z2) {
                    if (this.A05.put(Integer.valueOf(i6), AnonymousClass001.A0K()) == null) {
                        if (itemAtPosition != null) {
                            List list = this.A0C;
                            int size = list.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                list.get(i7);
                            }
                            if (!itemAtPosition.equals(obj)) {
                                if (this.A02.put(itemAtPosition, itemAtPosition) == null) {
                                    TM8 tm8 = this.A06;
                                    if (tm8 != null) {
                                        tm8.A00(ske, interfaceC182428iC, itemAtPosition, "onScroll");
                                    }
                                    C24750yX.A0C(c35874H5m.A00.getChildAt(i5));
                                    List list2 = this.A0C;
                                    int size2 = list2.size();
                                    for (int i8 = 0; i8 < size2; i8++) {
                                        list2.get(i8);
                                        list2.get(i8);
                                    }
                                }
                                if (this.A04.put(itemAtPosition, itemAtPosition) == null) {
                                    List list3 = this.A0C;
                                    int size3 = list3.size();
                                    for (int i9 = 0; i9 < size3; i9++) {
                                        list3.get(i9);
                                    }
                                }
                                obj = itemAtPosition;
                            }
                        }
                    } else if (itemAtPosition != null) {
                        if (!itemAtPosition.equals(obj)) {
                        }
                    }
                }
                i5++;
            }
            int i10 = this.A00;
            int i11 = this.A01;
            for (int i12 = this.A00; i12 <= i4 && i12 < i3; i12++) {
                Object itemAtPosition2 = ((C35874H5m) interfaceC182428iC).A00.getItemAtPosition(i12);
                this.A0B.A04();
                if (i12 < i10 || i12 > i11) {
                    if (this.A05.remove(Integer.valueOf(i12)) != null) {
                        if (itemAtPosition2 != null) {
                            List list4 = this.A0C;
                            int size4 = list4.size();
                            for (int i13 = 0; i13 < size4; i13++) {
                                list4.get(i13);
                            }
                            if (this.A04.containsKey(itemAtPosition2) && this.A02.remove(itemAtPosition2) != null) {
                                List list5 = this.A0C;
                                int size5 = list5.size();
                                for (int i14 = 0; i14 < size5; i14++) {
                                    list5.get(i14);
                                }
                            }
                        }
                    } else if (itemAtPosition2 != null) {
                        if (this.A04.containsKey(itemAtPosition2)) {
                        }
                    }
                }
            }
            C02M.A00(-1533916245);
        } catch (Throwable th) {
            C02M.A00(503654593);
            throw th;
        }
    }
}
