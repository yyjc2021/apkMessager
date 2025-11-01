package p000X;

import android.text.TextUtils;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.P5i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51829P5i extends AbstractC51051OjD {
    public int A00;
    public int A01;
    public C116065d4 A02;
    public HeroPlayerSetting A03;
    public List A04;
    public boolean A05;

    @Override // p000X.InterfaceC132646Lr
    public int BCo() {
        return this.A01;
    }

    @Override // p000X.InterfaceC132646Lr
    public Object BCu() {
        return null;
    }

    @Override // p000X.InterfaceC132646Lr
    public int BCv() {
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC132646Lr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DJ3(List list, InterfaceC56080RvV[] interfaceC56080RvVArr, long j, long j2, long j3) {
        C132756Mc[] c132756McArr;
        C132756Mc c132756Mc;
        String str;
        int iA06;
        int i = super.A01;
        if (i > 0 && (c132756Mc = (c132756McArr = super.A05)[0]) != null && (str = c132756Mc.A0b) != null && str.contains("video")) {
            if (!this.A05) {
                HashMap mapA0w = AnonymousClass001.A0w();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int i2 = 0;
                do {
                    C132756Mc c132756Mc2 = c132756McArr[i2];
                    arrayListA0t.add(c132756Mc2);
                    if (c132756Mc2 != null) {
                        String str2 = c132756Mc2.A0b;
                        if (!TextUtils.isEmpty(str2)) {
                            if (!mapA0w.containsKey(str2)) {
                                mapA0w.put(str2, new C53441QHm());
                            }
                            C53441QHm c53441QHm = (C53441QHm) mapA0w.get(str2);
                            if (c53441QHm != null) {
                                C18N.A1S(c53441QHm.A01, i2);
                            }
                        }
                    }
                    i2++;
                } while (i2 < i);
                this.A04 = AnonymousClass001.A0v(mapA0w.values());
                C132756Mc[] c132756McArr2 = (C132756Mc[]) arrayListA0t.toArray(new C132756Mc[0]);
                C116065d4 c116065d4 = this.A02;
                if (c132756McArr2 != null && c132756McArr2.length != 0) {
                    C115825ca c115825ca = c116065d4.A0H;
                    if (c115825ca != null) {
                        boolean z = c115825ca.A02;
                        C116065d4.A01(c116065d4, c132756McArr2, z);
                    }
                }
                this.A05 = true;
                this.A01 = 0;
                this.A00 = 0;
                return;
            }
            if (this.A03.forceVideoCodecChangeInSequentialTrackSelection) {
                int i3 = this.A00 + 1;
                this.A00 = i3;
                if (i3 >= this.A04.size()) {
                    this.A00 = 0;
                }
                C53441QHm c53441QHm2 = (C53441QHm) this.A04.get(this.A00);
                if (c53441QHm2 != null) {
                    int i4 = c53441QHm2.A00 + 1;
                    c53441QHm2.A00 = i4;
                    List list2 = c53441QHm2.A01;
                    if (i4 >= list2.size()) {
                        c53441QHm2.A00 = 0;
                    }
                    iA06 = AbstractC93754aD.A06(list2, c53441QHm2.A00);
                }
                if (this.A01 < i) {
                    return;
                }
            } else {
                iA06 = this.A01 + 1;
            }
            this.A01 = iA06;
            if (this.A01 < i) {
            }
        }
        this.A01 = 0;
    }

    @Override // p000X.InterfaceC56113RwD
    public void DJ4(InterfaceC55852Rr4 interfaceC55852Rr4, List list, InterfaceC56080RvV[] interfaceC56080RvVArr, long j, long j2, long j3) {
        DJ3(list, interfaceC56080RvVArr, j, j2, j3);
    }
}
