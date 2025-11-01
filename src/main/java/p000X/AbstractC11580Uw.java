package p000X;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;

/* renamed from: X.0Uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11580Uw {
    public static void A01(View view, final InterfaceC11410Uf interfaceC11410Uf, String[] strArr) {
        view.setOnReceiveContentListener(strArr, new OnReceiveContentListener(interfaceC11410Uf) { // from class: X.0Ux
            public final InterfaceC11410Uf A00;

            {
                this.A00 = interfaceC11410Uf;
            }

            @Override // android.view.OnReceiveContentListener
            public ContentInfo onReceiveContent(View view2, ContentInfo contentInfo) {
                C0UG c0ugA00 = C0UG.A00(contentInfo);
                C0UG c0ugCOC = this.A00.COC(view2, c0ugA00);
                if (c0ugCOC == null) {
                    return null;
                }
                return c0ugCOC != c0ugA00 ? c0ugCOC.A01() : contentInfo;
            }
        });
    }

    public static C0UG A00(View view, C0UG c0ug) {
        ContentInfo contentInfoA01 = c0ug.A01();
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoA01);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent != contentInfoA01 ? C0UG.A00(contentInfoPerformReceiveContent) : c0ug;
    }

    public static String[] A02(View view) {
        return view.getReceiveContentMimeTypes();
    }
}
