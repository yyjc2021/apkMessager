package p000X;

import android.graphics.Rect;

/* loaded from: classes11.dex */
public final class S88 extends AbstractC58729Tbg {
    public static S88 A03;
    public C58572TUr A00;
    public TNS A01;
    public Rect A02 = AbstractC36435HSq.A0Y();
    public static final Integer A05 = C0RG.A01;
    public static final Integer A04 = C0RG.A00;

    private final int A00(Integer num, int i) {
        TNS tns = this.A01;
        if (tns != null) {
            int iA04 = tns.A04(i);
            TNS tns2 = this.A01;
            if (tns2 != null) {
                Integer numA07 = tns2.A07(iA04);
                TNS tns3 = this.A01;
                if (num != numA07) {
                    if (tns3 != null) {
                        return tns3.A04(i);
                    }
                } else if (tns3 != null) {
                    return tns3.A03.A01(i) - 1;
                }
            }
        }
        C24750yX.A0O("layoutResult");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.U9G
    public int[] AVC(int i) {
        int iA02;
        if (AbstractC58729Tbg.A01(this) <= 0 || i >= AbstractC58729Tbg.A01(this)) {
            return null;
        }
        try {
            C58572TUr c58572TUr = this.A00;
            if (c58572TUr == null) {
                C24750yX.A0O("node");
                throw C0RU.createAndThrow();
            }
            TNO tnoA05 = c58572TUr.A05();
            int iRound = Math.round(tnoA05.A00 - tnoA05.A03);
            int i2 = 0 < i ? i : 0;
            TNS tns = this.A01;
            if (tns != null) {
                int iA03 = tns.A03(i2);
                TNS tns2 = this.A01;
                if (tns2 != null) {
                    float fA01 = tns2.A01(iA03) + iRound;
                    TNS tns3 = this.A01;
                    if (tns3 != null) {
                        float fA012 = tns3.A01(tns3.A03.A02 - 1);
                        TNS tns4 = this.A01;
                        if (fA01 < fA012) {
                            if (tns4 != null) {
                                iA02 = tns4.A02(fA01);
                                return A03(i2, A00(A04, iA02 - 1) + 1);
                            }
                        } else if (tns4 != null) {
                            iA02 = tns4.A03.A02;
                            return A03(i2, A00(A04, iA02 - 1) + 1);
                        }
                    }
                }
            }
            C24750yX.A0O("layoutResult");
            throw C0RU.createAndThrow();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p000X.U9G
    public int[] CiC(int i) {
        int iA02;
        if (AbstractC58729Tbg.A01(this) <= 0 || i <= 0) {
            return null;
        }
        try {
            C58572TUr c58572TUr = this.A00;
            if (c58572TUr == null) {
                C24750yX.A0O("node");
                throw C0RU.createAndThrow();
            }
            TNO tnoA05 = c58572TUr.A05();
            int iRound = Math.round(tnoA05.A00 - tnoA05.A03);
            int iA01 = AbstractC58729Tbg.A01(this);
            if (iA01 > i) {
                iA01 = i;
            }
            TNS tns = this.A01;
            if (tns != null) {
                int iA03 = tns.A03(iA01);
                TNS tns2 = this.A01;
                if (tns2 != null) {
                    float fA01 = tns2.A01(iA03) - iRound;
                    if (fA01 > 0.0f) {
                        TNS tns3 = this.A01;
                        iA02 = tns3 != null ? tns3.A02(fA01) : 0;
                    }
                    if (iA01 == AbstractC58729Tbg.A01(this) && iA02 < iA03) {
                        iA02++;
                    }
                    return A03(A00(A05, iA02), iA01);
                }
            }
            C24750yX.A0O("layoutResult");
            throw C0RU.createAndThrow();
        } catch (IllegalStateException unused) {
            return null;
        }
    }
}
