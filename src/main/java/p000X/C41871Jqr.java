package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jqr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41871Jqr {
    public static final C41871Jqr A00 = new C41871Jqr();

    public static final boolean A00(Fragment fragment, LER ler) {
        C40339JAi c40339JAiA01;
        if (ler == null || (c40339JAiA01 = C36822Hdq.A01.A01(ler.A01.A07)) == null) {
            return false;
        }
        c40339JAiA01.A02(new C56252Rz4(fragment, 45));
        c40339JAiA01.A01(ler.Abs());
        c40339JAiA01.A00();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[PHI: r2
      0x0023: PHI (r2v4 X.JAi) = (r2v3 X.JAi), (r2v5 X.JAi) binds: [B:11:0x001e, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C37006Hgv A01(Fragment fragment, LER ler, boolean z, boolean z2) {
        Object next;
        float elevation;
        float translationZ;
        Drawable background;
        C37006Hgv c37006Hgv = null;
        if (ler != null) {
            String str = ler.A01.A07;
            C40339JAi c40339JAi = C36822Hdq.A00;
            Map map = C36822Hdq.A02;
            if (!z) {
                if (c40339JAi == null || !C24750yX.areEqual(c40339JAi.A05, str)) {
                    c40339JAi = null;
                }
                Iterator itA0u = C18O.A0u(map);
                while (true) {
                    if (!itA0u.hasNext()) {
                        next = null;
                        break;
                    }
                    next = itA0u.next();
                    if (C24750yX.areEqual(((C40339JAi) next).A05, str)) {
                        break;
                    }
                }
            } else {
                if (c40339JAi == null || !C24750yX.areEqual(c40339JAi.A03, str)) {
                    c40339JAi = null;
                }
                next = map.get(str);
            }
            C40339JAi c40339JAi2 = (C40339JAi) next;
            if (c40339JAi == null) {
                c40339JAi = c40339JAi2;
                if (c40339JAi2 != null) {
                    C118825ig c118825igAbs = ler.Abs();
                    c37006Hgv = new C37006Hgv();
                    c37006Hgv.A00 = c40339JAi;
                    c37006Hgv.A01 = c118825igAbs;
                    c37006Hgv.A02 = z2;
                    View view = fragment.mView;
                    if (view != null) {
                        elevation = view.getElevation();
                        translationZ = view.getTranslationZ();
                        background = view.getBackground();
                    } else {
                        elevation = 0.0f;
                        translationZ = 0.0f;
                        background = null;
                    }
                    c40339JAi.A07.add(new C22431AlV(0, view, c37006Hgv, z));
                    c40339JAi.A02(new C43377KeP(background, view, c37006Hgv, elevation, translationZ));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
        }
        return c37006Hgv;
    }
}
