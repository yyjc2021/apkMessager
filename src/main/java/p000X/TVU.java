package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;

/* loaded from: classes11.dex */
public abstract class TVU {
    public static final AbstractC58722TbZ A00(C59779TxW c59779TxW) {
        int i;
        if (c59779TxW == null || (i = c59779TxW.A00) == 0) {
            return null;
        }
        return (AbstractC58722TbZ) c59779TxW.A06(i - 1);
    }

    public static C58647TaK A01(U6A u6a) {
        return (C58647TaK) ((AndroidComposeView) A05(u6a)).A0a;
    }

    public static final C58734Tbl A02(U6A u6a) {
        S7C s7c = ((AbstractC58722TbZ) u6a).A03.A05;
        if (s7c != null) {
            return s7c.A0K;
        }
        throw AnonymousClass001.A0P("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final S7C A03(U6A u6a) {
        S7C s7c = ((AbstractC58722TbZ) u6a).A03.A05;
        C24750yX.A0F(s7c);
        if (s7c.A0h() == u6a) {
            C56375S3u c56375S3u = TVb.A00;
        }
        return s7c;
    }

    public static final S7C A04(U6A u6a) {
        String str;
        if (((AbstractC58722TbZ) u6a).A03.A09) {
            S7C s7cA03 = A03(u6a);
            if (s7cA03.A0h().A09) {
                return s7cA03;
            }
            str = "LayoutCoordinates is not attached.";
        } else {
            str = "Cannot get LayoutCoordinates, Modifier.Node is not attached.";
        }
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    public static final UCE A05(U6A u6a) {
        UCE uce = A02(u6a).A0F;
        if (uce != null) {
            return uce;
        }
        throw AnonymousClass001.A0P("This node does not have an owner.");
    }

    public static final void A06(C59779TxW c59779TxW, AbstractC58722TbZ abstractC58722TbZ) {
        C59779TxW c59779TxWA0E = A02(abstractC58722TbZ).A0E();
        int i = c59779TxWA0E.A00 - 1;
        Object[] objArr = c59779TxWA0E.A01;
        if (i < objArr.length) {
            while (i >= 0) {
                c59779TxW.A0E(((C58734Tbl) objArr[i]).A0a.A03);
                i--;
            }
        }
    }

    public static void A07(U6A u6a) {
        A02(u6a).A0L();
    }
}
