package p000X;

/* renamed from: X.JCo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40397JCo {
    public static final C41921Jrm A00(EnumC41571rt enumC41571rt, IF1 if1, C41731sB c41731sB) {
        Integer num;
        Integer num2;
        Integer num3;
        EnumC39870IwF enumC39870IwF;
        C24750yX.A0G(enumC41571rt, 1);
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        if (if1 != null) {
            c41921JrmA00.A0F = if1.A0D;
            c41921JrmA00.A0G = if1.A0E;
            c41921JrmA00.A09(if1.A07);
            c41921JrmA00.A05(if1.A04);
            c41921JrmA00.A0A = null;
            c41921JrmA00.A02 = if1.A01;
            c41921JrmA00.A01 = if1.A00;
            c41921JrmA00.A00 = C2H6.A00(c41731sB, if1.A02);
            int iIntValue = if1.A0A.intValue();
            if (iIntValue == 0) {
                num = C0RG.A00;
            } else if (iIntValue == 1) {
                num = C0RG.A01;
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                num = C0RG.A0C;
            }
            c41921JrmA00.A0C = num;
            int iIntValue2 = if1.A08.intValue();
            if (iIntValue2 == 0) {
                num2 = C0RG.A00;
            } else if (iIntValue2 == 1) {
                num2 = C0RG.A01;
            } else {
                if (iIntValue2 != 2) {
                    throw C18N.A16();
                }
                num2 = C0RG.A0C;
            }
            c41921JrmA00.A0B = num2;
            int iIntValue3 = if1.A0B.intValue();
            if (iIntValue3 == 0) {
                num3 = C0RG.A00;
            } else {
                if (iIntValue3 != 1) {
                    throw C18N.A16();
                }
                num3 = C0RG.A01;
            }
            c41921JrmA00.A0D = num3;
            c41921JrmA00.A07 = if1.A06;
            int iIntValue4 = if1.A09.intValue();
            if (iIntValue4 == 0) {
                enumC39870IwF = EnumC39870IwF.A03;
            } else {
                if (iIntValue4 != 1) {
                    throw C18N.A16();
                }
                enumC39870IwF = EnumC39870IwF.A02;
            }
            c41921JrmA00.A05 = enumC39870IwF.locale;
            c41921JrmA00.A0H = false;
            c41921JrmA00.A09 = null;
            c41921JrmA00.A03 = C09670Ly.A01(c41731sB.A00(C2H6.A00(c41731sB, if1.A03)));
            c41921JrmA00.A0E = if1.A0C;
            K6A k6a = if1.A05;
            if (k6a != null) {
                c41921JrmA00.A06 = new C41673JlX(k6a.A01, k6a.A00);
                return c41921JrmA00;
            }
        }
        c41921JrmA00.A06(enumC41571rt);
        return c41921JrmA00;
    }
}
