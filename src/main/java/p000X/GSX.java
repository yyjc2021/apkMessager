package p000X;

import android.os.Parcelable;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.orca.R$color.C01872;

/* loaded from: classes7.dex */
public final class GSX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Parcelable A04;
    public CharSequence A05;
    public String A06;

    public static MenuDialogItem A00(GSX gsx, String str) {
        gsx.A06 = str;
        return new MenuDialogItem(gsx);
    }

    public static GSX A01() {
        return new GSX();
    }

    public static GSX A02(int i) {
        GSX gsx = new GSX();
        gsx.A02 = i;
        return gsx;
    }

    public static void A03(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, GSX gsx) {
        gsx.A01 = c45761zk.A04(enumC34131dQ);
        gsx.A00 = C01872._name_removed__res_0x7f1802b7;
    }

    public static void A04(GSX gsx, FN2 fn2) {
        gsx.A02 = fn2.f1747id;
    }
}
