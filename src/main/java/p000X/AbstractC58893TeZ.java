package p000X;

import java.util.WeakHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.TeZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58893TeZ implements InterfaceC60146UAo {
    public final int A00;
    public final int[] A01;
    public final Object[] A02;
    public final String[] A03;
    public final TDF A04;
    public final TAL A05;
    public final U82 A06;
    public final String A07;
    public final String[] A08;

    public AbstractC58893TeZ(TAL tal, TAN tan, U82 u82, Object[] objArr) {
        TDF tdf;
        this.A06 = u82;
        this.A05 = tal;
        synchronized (tan) {
            String str = (String) objArr[0];
            String str2 = (String) objArr[1];
            String[] strArr = (String[]) objArr[4];
            String[] strArr2 = (String[]) objArr[2];
            String str3 = (String) objArr[6];
            C0SJ c0sj = tan.A00;
            tdf = (TDF) c0sj.get(str);
            if (tdf == null) {
                tdf = new TDF();
                tdf.A02 = new WeakHashMap(1);
                tdf.A00 = str2;
                tdf.A04 = strArr;
                tdf.A03 = strArr2;
                tdf.A01 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0sj.put(str, tdf);
            }
        }
        this.A04 = tdf;
        String[] strArr3 = (String[]) objArr[2];
        this.A08 = strArr3;
        this.A00 = AnonymousClass001.A01(objArr[3]);
        this.A03 = (String[]) objArr[4];
        this.A01 = (int[]) objArr[5];
        int iA01 = AnonymousClass001.A01(objArr[7]);
        String str4 = (String) objArr[8];
        this.A07 = str4;
        this.A02 = new Object[str4 == null ? strArr3.length + iA01 : AnonymousClass001.A01(objArr[9])];
    }

    public void A00(int i) {
        this.A02[i] = null;
    }

    @Override // p000X.InterfaceC60146UAo
    public void Cvm(Long l, int i) {
        if (l == null) {
            A00(i);
        } else {
            this.A02[i] = l;
        }
    }

    @Override // p000X.InterfaceC60146UAo
    public void Cvn(Boolean bool) {
        if (bool == null) {
            A00(2);
        } else {
            this.A02[2] = bool;
        }
    }

    @Override // p000X.InterfaceC60146UAo
    public void Cvo(String str, int i) {
        if (str == null) {
            A00(i);
        } else {
            this.A02[i] = str;
        }
    }

    @Override // p000X.InterfaceC60146UAo
    public void Cvp(Double d, int i) {
        if (d == null) {
            A00(i);
        } else {
            this.A02[i] = d;
        }
    }
}
