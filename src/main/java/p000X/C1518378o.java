package p000X;

import com.facebook.messaging.dialog.MenuDialogItem;
import java.util.List;

/* renamed from: X.78o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1518378o {
    public int A00;
    public Object A01;
    public String A02;
    public boolean A04 = false;
    public List A03 = AnonymousClass001.A0t();

    public static void A00(GSX gsx, C1518378o c1518378o, int i) {
        gsx.A03 = i;
        c1518378o.A03.add(new MenuDialogItem(gsx));
    }

    public static void A01(GSX gsx, C1518378o c1518378o, String str) {
        gsx.A06 = str;
        c1518378o.A03.add(new MenuDialogItem(gsx));
    }
}
