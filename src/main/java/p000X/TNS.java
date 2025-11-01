package p000X;

import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TNS {
    public final float A00;
    public final float A01;
    public final long A02;
    public final TMJ A03;
    public final C57327SlQ A04;
    public final List A05;

    public TNS(TMJ tmj, C57327SlQ c57327SlQ, long j) {
        float fA03;
        this.A04 = c57327SlQ;
        this.A03 = tmj;
        this.A02 = j;
        List list = tmj.A04;
        this.A00 = list.isEmpty() ? 0.0f : ((C58743Tbu) ((C57323SlM) list.get(0)).A06).A01.A03(0);
        if (list.isEmpty()) {
            fA03 = 0.0f;
        } else {
            C57323SlM c57323SlM = (C57323SlM) AbstractC12100Xa.A0W(list);
            fA03 = ((C58743Tbu) c57323SlM.A06).A01.A03(r1.A04 - 1) + c57323SlM.A01;
        }
        this.A01 = fA03;
        this.A05 = tmj.A05;
    }

    public static final int A00(List list, int i) {
        StringBuilder sbA0k;
        int i2;
        int i3 = ((C57323SlM) AbstractC12100Xa.A0W(list)).A02;
        if (i <= ((C57323SlM) AbstractC12100Xa.A0W(list)).A02) {
            int size = list.size() - 1;
            int i4 = 0;
            while (true) {
                if (i4 > size) {
                    i2 = -(i4 + 1);
                    break;
                }
                i2 = (i4 + size) >>> 1;
                C57323SlM c57323SlM = (C57323SlM) list.get(i2);
                if (c57323SlM.A04 <= i) {
                    if (c57323SlM.A02 > i) {
                        break;
                    }
                    i4 = i2 + 1;
                } else {
                    size = i2 - 1;
                }
            }
            if (i2 >= 0 && i2 < list.size()) {
                return i2;
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Found paragraph index ");
            sbA0k.append(i2);
            sbA0k.append(" should be in range [0, ");
            sbA0k.append(list.size());
            sbA0k.append(").\nDebug info: index=");
            sbA0k.append(i);
            sbA0k.append(", paragraphs=[");
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append((CharSequence) "");
            int size2 = list.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size2; i6++) {
                Object obj = list.get(i6);
                i5++;
                if (i5 > 1) {
                    sbA0k2.append((CharSequence) ", ");
                }
                C57323SlM c57323SlM2 = (C57323SlM) obj;
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append('[');
                sbA0k3.append(c57323SlM2.A04);
                sbA0k3.append(", ");
                sbA0k2.append((CharSequence) AbstractC36440HSv.A0h(sbA0k3, c57323SlM2.A02));
            }
            sbA0k2.append((CharSequence) "");
            AnonymousClass001.A1H(sbA0k, sbA0k2);
            sbA0k.append(']');
        } else {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Index ");
            sbA0k.append(i);
            sbA0k.append(" should be less or equal than last line's end ");
            sbA0k.append(i3);
        }
        throw AnonymousClass001.A0L(sbA0k.toString());
    }

    public final float A01(int i) {
        TMJ tmj = this.A03;
        TMJ.A00(tmj, i);
        List list = tmj.A04;
        C57323SlM c57323SlM = (C57323SlM) list.get(AbstractC57419Smx.A00(list, i));
        InterfaceC60095U7p interfaceC60095U7p = c57323SlM.A06;
        return ((C58743Tbu) interfaceC60095U7p).A01.A05(i - c57323SlM.A05) + c57323SlM.A01;
    }

    public final int A02(float f) {
        List list = this.A03.A04;
        int iA05 = 0;
        if (f > 0.0f) {
            if (f < ((C57323SlM) AbstractC12100Xa.A0W(list)).A00) {
                int size = list.size() - 1;
                int i = 0;
                while (true) {
                    if (i > size) {
                        iA05 = -(i + 1);
                        break;
                    }
                    iA05 = (i + size) >>> 1;
                    C57323SlM c57323SlM = (C57323SlM) list.get(iA05);
                    if (c57323SlM.A01 <= f) {
                        if (c57323SlM.A00 > f) {
                            break;
                        }
                        i = iA05 + 1;
                    } else {
                        size = iA05 - 1;
                    }
                }
            } else {
                C24750yX.A0G(list, 0);
                iA05 = AnonymousClass001.A05(list);
            }
        }
        C57323SlM c57323SlM2 = (C57323SlM) list.get(iA05);
        if (c57323SlM2.A02 - c57323SlM2.A04 == 0) {
            return c57323SlM2.A05;
        }
        InterfaceC60095U7p interfaceC60095U7p = c57323SlM2.A06;
        float f2 = f - c57323SlM2.A01;
        TSM tsm = ((C58743Tbu) interfaceC60095U7p).A01;
        return tsm.A08.getLineForVertical(((int) f2) - tsm.A05) + c57323SlM2.A05;
    }

    public final int A03(int i) {
        TMJ tmj = this.A03;
        C57323SlM c57323SlM = (C57323SlM) tmj.A04.get(i >= tmj.A03.A00.length() ? C24750yX.A02(tmj.A04) : i < 0 ? 0 : A00(tmj.A04, i));
        InterfaceC60095U7p interfaceC60095U7p = c57323SlM.A06;
        int i2 = c57323SlM.A04;
        return ((C58743Tbu) interfaceC60095U7p).A01.A08.getLineForOffset(AbstractC066207a.A02(i, i2, c57323SlM.A02) - i2) + c57323SlM.A05;
    }

    public final int A04(int i) {
        TMJ tmj = this.A03;
        TMJ.A00(tmj, i);
        List list = tmj.A04;
        C57323SlM c57323SlM = (C57323SlM) list.get(AbstractC57419Smx.A00(list, i));
        InterfaceC60095U7p interfaceC60095U7p = c57323SlM.A06;
        return ((C58743Tbu) interfaceC60095U7p).A01.A08.getLineStart(i - c57323SlM.A05) + c57323SlM.A04;
    }

    public final TNO A05(int i) {
        StringBuilder sbA0k;
        int length;
        float fA01;
        float fA012;
        TMJ tmj = this.A03;
        if (i < 0 || i >= tmj.A03.A00.A00.length()) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("offset(");
            sbA0k.append(i);
            sbA0k.append(") is out of bounds [0, ");
            length = tmj.A03.A00.length();
        } else {
            List list = tmj.A04;
            C57323SlM c57323SlM = (C57323SlM) list.get(A00(list, i));
            InterfaceC60095U7p interfaceC60095U7p = c57323SlM.A06;
            int i2 = c57323SlM.A04;
            int iA02 = AbstractC066207a.A02(i, i2, c57323SlM.A02) - i2;
            C58743Tbu c58743Tbu = (C58743Tbu) interfaceC60095U7p;
            if (iA02 >= 0 && iA02 < c58743Tbu.A03.length()) {
                TSM tsm = c58743Tbu.A01;
                int lineForOffset = tsm.A08.getLineForOffset(iA02);
                float fA05 = tsm.A05(lineForOffset);
                float fA04 = tsm.A04(lineForOffset);
                boolean zA1P = AnonymousClass001.A1P(tsm.A08.getParagraphDirection(lineForOffset), 1);
                boolean zIsRtlCharAt = tsm.A08.isRtlCharAt(iA02);
                if (zA1P) {
                    if (zIsRtlCharAt) {
                        fA012 = TSM.A01(tsm, iA02, false);
                        fA01 = TSM.A01(tsm, iA02 + 1, true);
                    } else {
                        fA01 = TSM.A00(tsm, iA02, false);
                        fA012 = TSM.A00(tsm, iA02 + 1, true);
                    }
                } else if (zIsRtlCharAt) {
                    fA012 = TSM.A00(tsm, iA02, false);
                    fA01 = TSM.A00(tsm, iA02 + 1, true);
                } else {
                    fA01 = TSM.A01(tsm, iA02, false);
                    fA012 = TSM.A01(tsm, iA02 + 1, true);
                }
                RectF rectF = new RectF(fA01, fA05, fA012, fA04);
                return new TNO(rectF.left, rectF.top, rectF.right, rectF.bottom).A02(AbstractC56225RyY.A0O(0.0f, c57323SlM.A01));
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("offset(");
            sbA0k.append(iA02);
            sbA0k.append(") is out of bounds [0,");
            length = c58743Tbu.A03.length();
        }
        sbA0k.append(length);
        throw AnonymousClass001.A0L(C18P.A0o(sbA0k));
    }

    public final C58657TaU A06(int i, int i2) {
        String strA10;
        TMJ tmj = this.A03;
        if (i >= 0 && i <= i2 && i2 <= tmj.A03.A00.A00.length()) {
            C58657TaU c58657TaUA00 = C58657TaU.A00();
            if (i != i2) {
                List list = tmj.A04;
                long jA0K = AbstractC56224RyX.A0K(i, i2);
                int i3 = (int) (jA0K >> 32);
                int i4 = (int) (jA0K & KeyPairVersion.UINT32MAX);
                int size = list.size();
                for (int iA00 = A00(list, Math.min(i3, i4)); iA00 < size; iA00++) {
                    C57323SlM c57323SlM = (C57323SlM) list.get(iA00);
                    if (c57323SlM.A04 >= Math.max(i3, i4)) {
                        break;
                    }
                    if (c57323SlM.A04 != c57323SlM.A02) {
                        InterfaceC60095U7p interfaceC60095U7p = c57323SlM.A06;
                        int i5 = c57323SlM.A04;
                        int iA02 = AbstractC066207a.A02(i, i5, c57323SlM.A02) - i5;
                        int i6 = c57323SlM.A04;
                        int iA022 = AbstractC066207a.A02(i2, i6, c57323SlM.A02) - i6;
                        C58743Tbu c58743Tbu = (C58743Tbu) interfaceC60095U7p;
                        if (iA02 < 0 || iA02 > iA022 || iA022 > c58743Tbu.A03.length()) {
                            strA10 = AbstractC10760Rg.A10("start(", ") or end(", ") is out of range [0..", "], or start > end!", iA02, iA022, c58743Tbu.A03.length());
                        } else {
                            Path pathA0W = AbstractC36435HSq.A0W();
                            TSM tsm = c58743Tbu.A01;
                            tsm.A08.getSelectionPath(iA02, iA022, pathA0W);
                            int i7 = tsm.A05;
                            if (i7 != 0 && !pathA0W.isEmpty()) {
                                pathA0W.offset(0.0f, i7);
                            }
                            C58657TaU c58657TaU = new C58657TaU();
                            c58657TaU.A00 = pathA0W;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c58657TaU.A01(AbstractC56226RyZ.A0S(0.0f, c57323SlM.A01));
                            c58657TaUA00.A00.addPath(c58657TaU.A00, AbstractC36439HSu.A01(0L), Float.intBitsToFloat(0));
                        }
                    }
                }
            }
            return c58657TaUA00;
        }
        strA10 = AbstractC10760Rg.A10("Start(", ") or End(", ") is out of range [0..", "), or start > end!", i, i2, tmj.A03.A00.A00.length());
        throw AnonymousClass001.A0L(strA10);
    }

    public final Integer A07(int i) {
        TMJ tmj = this.A03;
        if (i >= 0) {
            C59557TsM c59557TsM = tmj.A03.A00;
            if (i <= c59557TsM.A00.length()) {
                int length = c59557TsM.length();
                List list = tmj.A04;
                C57323SlM c57323SlM = (C57323SlM) list.get(i == length ? C24750yX.A02(list) : A00(list, i));
                InterfaceC60095U7p interfaceC60095U7p = c57323SlM.A06;
                int i2 = c57323SlM.A04;
                int iA02 = AbstractC066207a.A02(i, i2, c57323SlM.A02) - i2;
                TSM tsm = ((C58743Tbu) interfaceC60095U7p).A01;
                return tsm.A08.getParagraphDirection(tsm.A08.getLineForOffset(iA02)) == 1 ? C0RG.A00 : C0RG.A01;
            }
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("offset(", ") is out of bounds [0, ", ']', i, tmj.A03.A00.length()));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TNS) {
                TNS tns = (TNS) obj;
                if (!C24750yX.areEqual(this.A04, tns.A04) || !C24750yX.areEqual(this.A03, tns.A03) || this.A02 != tns.A02 || this.A00 != tns.A00 || this.A01 != tns.A01 || !C24750yX.areEqual(this.A05, tns.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A05, C18N.A01(C18N.A01(AbstractC22364AkP.A00(this.A02, AnonymousClass002.A03(this.A03, C18N.A06(this.A04))), this.A00), this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextLayoutResult(layoutInput=");
        sbA0k.append(this.A04);
        sbA0k.append(", multiParagraph=");
        sbA0k.append(this.A03);
        sbA0k.append(", size=");
        long j = this.A02;
        sbA0k.append((Object) AbstractC10760Rg.A0B(AbstractC56224RyX.A0A(j), AbstractC36437HSs.A07(j), " x "));
        sbA0k.append(", firstBaseline=");
        sbA0k.append(this.A00);
        sbA0k.append(", lastBaseline=");
        sbA0k.append(this.A01);
        sbA0k.append(", placeholderRects=");
        return AnonymousClass001.A0a(this.A05, sbA0k);
    }
}
