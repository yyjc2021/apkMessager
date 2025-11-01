package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;

/* renamed from: X.53l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1075853l {
    public static final C1075753k A00(Rect rect, Uri uri, InterfaceC161407h4 interfaceC161407h4, C53F c53f, InterfaceC162197iL interfaceC162197iL, C41681s6 c41681s6, Boolean bool, Object obj, String str) {
        C1076553s c1076553sA03 = C1075053c.A03();
        Resources resources = c41681s6.A0C.getResources();
        C24750yX.A0C(resources);
        if (interfaceC162197iL == null) {
            interfaceC162197iL = uri != null ? C5LL.A01(uri, null) : str != null ? C5LL.A02(str, null) : C5LL.A02;
        }
        return c1076553sA03.A03(resources, rect, null, interfaceC161407h4, c53f, interfaceC162197iL, obj, bool != null ? bool.booleanValue() : false);
    }
}
