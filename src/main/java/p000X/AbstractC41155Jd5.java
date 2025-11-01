package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.ComponentTree;
import com.google.common.base.Enums;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jd5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41155Jd5 {
    public static final CallerContext A00 = CallerContext.A0B("BKBloksFbFdsPressedstateV2BinderUtil");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0095, code lost:
    
        if (r9 == null) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd A[PHI: r1
      0x00cd: PHI (r1v7 X.IwK) = (r1v6 X.IwK), (r1v8 X.IwK), (r1v8 X.IwK) binds: [B:28:0x00a4, B:30:0x00ac, B:32:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C22749Aqz A00(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        C89744Gn c38396IJt;
        C37911I0e c37911I0e;
        JXE jxe;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(c49632Go.A04);
        C118825ig c118825ig = (C118825ig) c49632Go.A05;
        boolean z = htz.getBoolean(36, false);
        int i3 = htz.getInt(44, 0);
        String string = htz.getString(42);
        String strA0I = htz.A0I();
        String strA0H = htz.A0H();
        String strA0F = htz.A0F();
        HTZ htzA08 = htz.A08();
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(43);
        if (c118825ig == null || htzA08 == null) {
            throw AnonymousClass001.A0P("Null child component or a null bloksContext");
        }
        C2GO c2goA01 = AbstractC36812Hdg.A01(c41681s6A0L, c118825ig, htzA08);
        if (interfaceC44543KyPAnO == null) {
            c38396IJt = new C38397IJu();
        } else {
            C1GE c1ge = C1GE.A02;
            C42481K9f c42481K9f = new C42481K9f();
            c42481K9f.A02 = interfaceC44543KyPAnO;
            c42481K9f.A01 = htz;
            c42481K9f.A00 = c118825ig;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38396IJt = new C38396IJt(new C1GF(null, c42481K9f), c1ge, null, -1);
        }
        JXI jxiA00 = null;
        if (strA0H != null) {
            switch (strA0H.hashCode()) {
                case -617550:
                    if (strA0H.equals("NON_MEDIA")) {
                        c37911I0e = AbstractC41931Jrw.A03(c41681s6A0L);
                        if (strA0F != null || !strA0F.equals("CIRCLE")) {
                            c37911I0e.A02 = EnumC39736Iu5.A03;
                            c37911I0e.A0S(i3);
                            break;
                        } else {
                            c37911I0e.A02 = EnumC39736Iu5.A02;
                            break;
                        }
                    }
                    c37911I0e = null;
                    break;
                case 73234372:
                    if (strA0H.equals("MEDIA")) {
                        c37911I0e = AbstractC41931Jrw.A02(c41681s6A0L);
                        if (strA0F != null) {
                            c37911I0e.A02 = EnumC39736Iu5.A03;
                            c37911I0e.A0S(i3);
                            break;
                        }
                    }
                    c37911I0e = null;
                    break;
                case 1490523391:
                    if (strA0H.equals("HIGH_CONTRAST")) {
                        c37911I0e = new C37911I0e(EnumC39897Iwg.A04, c41681s6A0L);
                        if (strA0F != null) {
                        }
                    }
                    c37911I0e = null;
                    break;
                case 1951491921:
                    if (strA0H.equals("NON_MEDIA_ON_MEDIA")) {
                        c37911I0e = new C37911I0e(EnumC39897Iwg.A07, c41681s6A0L);
                        if (strA0F != null) {
                        }
                    }
                    c37911I0e = null;
                    break;
                default:
                    c37911I0e = null;
                    break;
            }
        } else {
            c37911I0e = null;
        }
        if (z) {
            c2goA01.A2G(true);
        }
        I1N i1nA00 = AbstractC40391JCi.A00(c41681s6A0L);
        ((AbstractC37926I0w) i1nA00).A04 = c2goA01;
        i1nA00.A06 = c38396IJt;
        i1nA00.A08 = null;
        i1nA00.A0s(c37911I0e);
        if (z) {
            JXE jxe2 = new JXE(C0RG.A0C);
            jxe2.A02 = i3;
            jxiA00 = jxe2.A00();
        } else {
            EnumC39875IwK enumC39875IwK = null;
            if (strA0I != null) {
                enumC39875IwK = (EnumC39875IwK) Enums.getIfPresent(EnumC39875IwK.class, strA0I).orNull();
                if (string == null) {
                    jxe = new JXE(C0RG.A00);
                    if (enumC39875IwK != null) {
                        jxe.A06 = enumC39875IwK;
                    }
                    jxiA00 = jxe.A00();
                }
            }
            if (!string.equals("DEFAULT") && string.equals("INNER")) {
                Integer num = C0RG.A01;
                jxe = new JXE(num);
                float f = i3;
                jxe.A03 = f;
                jxe.A04 = f;
                jxe.A01 = f;
                jxe.A00 = f;
                jxe.A07 = num;
            }
            jxiA00 = jxe.A00();
        }
        ((AbstractC37926I0w) i1nA00).A02 = jxiA00;
        C1GB c1gbA0T = i1nA00.A0T(A00);
        ComponentTree componentTree = (ComponentTree) HYL.A06(htz, c118825ig);
        if (componentTree == null) {
            throw AnonymousClass001.A0P("Null component tree");
        }
        if (c1gbA0T != null) {
            return AbstractC36812Hdg.A02(c1gbA0T, componentTree, c49632Go, abstractC89014Dc, i, i2);
        }
        throw AnonymousClass001.A0P("Null pressed state component");
    }
}
