package p000X;

/* renamed from: X.9gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201269gn {
    public C2CD A00(C2CD c2cd) {
        C2F8 c2f8A02 = C2F8.A02(c2cd);
        c2f8A02.A0C = AbstractC204549nI.A00;
        return c2f8A02.A04();
    }

    public C177848Xf A01(C177848Xf c177848Xf) {
        C2CD[] c2cdArr = c177848Xf.A01;
        int length = c2cdArr.length;
        C2CD[] c2cdArr2 = new C2CD[length];
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            C2CD c2cd = c2cdArr[i];
            if (c2cd != null) {
                c2cdA00 = A00(c2cd);
            }
            c2cdArr2[i] = c2cdA00;
            i++;
        }
        C2CD c2cd2 = c177848Xf.A00;
        return new C177848Xf(c2cd2 != null ? A00(c2cd2) : null, c2cdArr2);
    }
}
