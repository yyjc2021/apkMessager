package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;

/* loaded from: classes11.dex */
public abstract class TVb {
    public static final C56375S3u A00;

    static {
        C56375S3u c56375S3u = AbstractC57734SuI.A00;
        A00 = C56375S3u.A02();
    }

    public static final int A00(UCB ucb) {
        int i = ucb instanceof UC8 ? 3 : 1;
        if (ucb instanceof UC3) {
            i |= 4;
        }
        if (ucb instanceof UCA) {
            i |= 8;
        }
        if ((ucb instanceof UC9) || (ucb instanceof UC7)) {
            i |= 32;
        }
        if (ucb instanceof UC4) {
            i |= 256;
        }
        if (ucb instanceof UC5) {
            i |= 64;
        }
        return ucb instanceof UCV ? i | Constants.LOAD_RESULT_WITH_VDEX_ODEX : i;
    }

    public static final int A01(AbstractC58722TbZ abstractC58722TbZ) {
        int i = abstractC58722TbZ.A01;
        if (i != 0) {
            return i;
        }
        C56375S3u c56375S3u = A00;
        Class<?> cls = abstractC58722TbZ.getClass();
        int iA04 = c56375S3u.A04(cls);
        if (iA04 >= 0) {
            return c56375S3u.A02[iA04];
        }
        int i2 = abstractC58722TbZ instanceof UCY ? 3 : 1;
        if (abstractC58722TbZ instanceof UCW) {
            i2 |= 4;
        }
        if (abstractC58722TbZ instanceof InterfaceC50573Oao) {
            i2 |= 8;
        }
        if (abstractC58722TbZ instanceof InterfaceC60170UCa) {
            i2 |= 16;
        }
        if (abstractC58722TbZ instanceof UCK) {
            i2 |= 32;
        }
        if (abstractC58722TbZ instanceof UCU) {
            i2 |= 64;
        }
        if (abstractC58722TbZ instanceof UCX) {
            i2 |= 128;
        }
        if (abstractC58722TbZ instanceof UCS) {
            i2 |= 256;
        }
        if (abstractC58722TbZ instanceof C56410S5e) {
            i2 |= 1024;
        }
        if (abstractC58722TbZ instanceof UCM) {
            i2 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        if (abstractC58722TbZ instanceof UCL) {
            i2 |= 4096;
        }
        if (abstractC58722TbZ instanceof UCR) {
            i2 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
        }
        if (abstractC58722TbZ instanceof UCO) {
            i2 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        }
        if (abstractC58722TbZ instanceof UCP) {
            i2 |= Constants.LOAD_RESULT_PGO;
        }
        if (abstractC58722TbZ instanceof InterfaceC60171UCb) {
            i2 |= Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
        }
        if (abstractC58722TbZ instanceof UCV) {
            i2 |= Constants.LOAD_RESULT_WITH_VDEX_ODEX;
        }
        c56375S3u.A08(cls, i2);
        return i2;
    }

    public static final int A02(AbstractC58722TbZ abstractC58722TbZ) {
        if (!(abstractC58722TbZ instanceof AbstractC56408S5c)) {
            return A01(abstractC58722TbZ);
        }
        AbstractC56408S5c abstractC56408S5c = (AbstractC56408S5c) abstractC58722TbZ;
        int iA02 = abstractC56408S5c.A01;
        for (AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5c.A00; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A02) {
            iA02 |= A02(abstractC58722TbZ2);
        }
        return iA02;
    }

    public static final void A03(AbstractC58722TbZ abstractC58722TbZ) {
        if (abstractC58722TbZ.A09) {
            A05(abstractC58722TbZ, -1, 1);
        } else {
            AbstractC58463THh.A01("autoInvalidateInsertedNode called on unattached node");
            throw C0RU.createAndThrow();
        }
    }

    public static final void A04(AbstractC58722TbZ abstractC58722TbZ) {
        if (abstractC58722TbZ.A09) {
            A05(abstractC58722TbZ, -1, 0);
        } else {
            AbstractC58463THh.A01("autoInvalidateUpdatedNode called on unattached node");
            throw C0RU.createAndThrow();
        }
    }

    public static final void A05(AbstractC58722TbZ abstractC58722TbZ, int i, int i2) {
        if (!(abstractC58722TbZ instanceof AbstractC56408S5c)) {
            A06(abstractC58722TbZ, i & abstractC58722TbZ.A01, i2);
            return;
        }
        AbstractC56408S5c abstractC56408S5c = (AbstractC56408S5c) abstractC58722TbZ;
        int i3 = abstractC56408S5c.A01;
        A06(abstractC58722TbZ, i3 & i, i2);
        int i4 = i & (i3 ^ (-1));
        for (AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5c.A00; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A02) {
            A05(abstractC58722TbZ2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A06(AbstractC58722TbZ abstractC58722TbZ, int i, int i2) {
        if (i2 == 0 && ((abstractC58722TbZ instanceof S64) || (abstractC58722TbZ instanceof S63) || (abstractC58722TbZ instanceof C56410S5e) || (abstractC58722TbZ instanceof S60) || (abstractC58722TbZ instanceof C56418S5m) || (abstractC58722TbZ instanceof S65) || (abstractC58722TbZ instanceof S66) || (abstractC58722TbZ instanceof C56419S5n) || (abstractC58722TbZ instanceof S6G) || (abstractC58722TbZ instanceof S5s) || (abstractC58722TbZ instanceof C56417S5l) || (abstractC58722TbZ instanceof S6H) || (abstractC58722TbZ instanceof S4A) || (abstractC58722TbZ instanceof S75) || (abstractC58722TbZ instanceof S78) || (abstractC58722TbZ instanceof S77))) {
            return;
        }
        if ((i & 2) != 0 && (abstractC58722TbZ instanceof UCY)) {
            TVU.A07(abstractC58722TbZ);
            if (i2 == 2) {
                S7C s7cA03 = TVU.A03(abstractC58722TbZ);
                s7cA03.A0F = true;
                s7cA03.A0L.invoke();
                s7cA03.A0o();
                if (s7cA03.A01 != 0) {
                    s7cA03.A0K.A0O();
                }
            }
        }
        if ((128 & i) != 0 && (abstractC58722TbZ instanceof UCX) && i2 != 2) {
            TVU.A07(abstractC58722TbZ);
        }
        if ((256 & i) != 0 && (abstractC58722TbZ instanceof UCS)) {
            if (i2 == 1) {
                C58734Tbl c58734TblA02 = TVU.A02(abstractC58722TbZ);
                c58734TblA02.A0U(c58734TblA02.A01 + 1);
            } else if (i2 == 2) {
                TVU.A02(abstractC58722TbZ).A0U(r1.A01 - 1);
            }
            C58734Tbl c58734TblA022 = TVU.A02(abstractC58722TbZ);
            int i3 = c58734TblA022.A01;
            if (i3 != 0) {
                C56445S6u c56445S6u = c58734TblA022.A0Y.A06;
                if (!c56445S6u.A0O && !c56445S6u.A0Q && !c58734TblA022.A0Q) {
                    AndroidComposeView androidComposeView = (AndroidComposeView) TIq.A00(c58734TblA022);
                    C58524TKv c58524TKv = androidComposeView.A0i.A04;
                    if (i3 > 0) {
                        c58524TKv.A01.A0E(c58734TblA022);
                        c58734TblA022.A0Q = true;
                    }
                    AndroidComposeView.A0C(null, androidComposeView);
                }
            }
        }
        if ((i & 4) != 0 && (abstractC58722TbZ instanceof UCW)) {
            AbstractC57407Sml.A00((UCW) abstractC58722TbZ);
        }
        if ((i & 8) != 0 && (abstractC58722TbZ instanceof InterfaceC50573Oao)) {
            TVU.A02(abstractC58722TbZ).A0P = true;
        }
        if ((i & 64) != 0 && (abstractC58722TbZ instanceof UCU)) {
            C58452TGr c58452TGr = TVU.A02(abstractC58722TbZ).A0Y;
            c58452TGr.A06.A0T = true;
            C56444S6t c56444S6t = c58452TGr.A05;
            if (c56444S6t != null) {
                c56444S6t.A0F = true;
            }
        }
        if ((2048 & i) != 0 && (abstractC58722TbZ instanceof UCM)) {
            AbstractC58463THh.A01("applyFocusProperties called on wrong node");
            throw C0RU.createAndThrow();
        }
        if ((i & 4096) == 0 || !(abstractC58722TbZ instanceof UCL)) {
            return;
        }
        C57167ShZ c57167ShZ = TVU.A01(abstractC58722TbZ).A03;
        if (!c57167ShZ.A00.A0C(abstractC58722TbZ) || c57167ShZ.A04) {
            return;
        }
        c57167ShZ.A03.CmU(new C59930U0l(c57167ShZ, 1));
        c57167ShZ.A04 = true;
    }
}
