package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.widget.EditText;
import java.io.FileOutputStream;
import java.util.List;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NMo {
    public static final NMo A00 = new NMo();

    private final Activity A00(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context contextA0R = AbstractC36435HSq.A0R(context);
        C24750yX.A0C(contextA0R);
        return A00(contextA0R);
    }

    public static final String A01(C36624HaZ c36624HaZ, C44871L9k c44871L9k) throws MLS {
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htz = (HTZ) objA02;
        Object objA0e = AbstractC44810L6p.A0e(c44871L9k, 1);
        C24750yX.A0K(objA0e, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htz2 = (HTZ) objA0e;
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            throw AnonymousClass001.A0O();
        }
        View viewA05 = htz.A05(c118825ig);
        if (viewA05 == null) {
            throw new MLS("Got null view from component");
        }
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        C52I c52i = new C52I((InterfaceC884049y) C272118f.A01(131136), (C1HD) AbstractC272018e.A05(131135));
        if (htz2.getBoolean(35, true)) {
            Activity activityA00 = A00.A00(context);
            View currentFocus = activityA00 != null ? activityA00.getCurrentFocus() : null;
            if (!(currentFocus instanceof EditText)) {
                currentFocus = null;
            }
            if (currentFocus != null) {
                currentFocus.setEnabled(false);
                currentFocus.setEnabled(true);
            }
        }
        int measuredWidth = viewA05.getMeasuredWidth();
        int measuredHeight = viewA05.getMeasuredHeight();
        int iA01 = measuredWidth;
        Float fA01 = AbstractC36540HXt.A01(htz2, 38);
        if (fA01 != null) {
            String string = htz2.getString(38);
            boolean zEndsWith = string != null ? string.endsWith("%") : false;
            float fFloatValue = fA01.floatValue();
            if (zEndsWith) {
                fFloatValue = fFloatValue * 0.01f * measuredWidth;
            }
            iA01 = C09670Ly.A01(fFloatValue);
        }
        int iA012 = measuredHeight;
        Float fA012 = AbstractC36540HXt.A01(htz2, 36);
        if (fA012 != null) {
            String string2 = htz2.getString(36);
            boolean zEndsWith2 = string2 != null ? string2.endsWith("%") : false;
            float fFloatValue2 = fA012.floatValue();
            if (zEndsWith2) {
                fFloatValue2 = fFloatValue2 * 0.01f * measuredHeight;
            }
            iA012 = C09670Ly.A01(fFloatValue2);
        }
        C4KU c4ku = (C4KU) C272118f.A01(32821);
        C2D2 c2d2A03 = c4ku.A03(measuredWidth, measuredHeight);
        Bitmap bitmap = (Bitmap) c2d2A03.A09();
        viewA05.draw(new Canvas(bitmap));
        O0R o0r = new O0R();
        o0r.A02 = "avatar-burn-text";
        o0r.A00 = 1;
        o0r.A01 = 3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(UUID.randomUUID());
        String strA0e = AnonymousClass001.A0e(".png", sbA0k);
        C24750yX.A0G(strA0e, 1);
        C4DH c4dhAw0 = c52i.A01.Aw0();
        C1S5 c1s5 = new C1S5("tempfiles");
        c1s5.A00 = o0r.A01;
        String str = o0r.A02;
        C24750yX.A0G(str, 0);
        List listA0t = c1s5.A02;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            c1s5.A02 = listA0t;
        }
        listA0t.add(str);
        String strA09 = AbstractC10760Rg.A09('d', o0r.A00);
        C24750yX.A0G(strA09, 0);
        List listA0t2 = c1s5.A02;
        if (listA0t2 == null) {
            listA0t2 = AnonymousClass001.A0t();
            c1s5.A02 = listA0t2;
        }
        listA0t2.add(strA09);
        c1s5.A01(o0r);
        C09370Kj c09370KjA00 = AbstractC47387MhI.A00(c4dhAw0.AWE(c1s5), strA0e);
        if (c09370KjA00.exists()) {
            c09370KjA00.setLastModified(System.currentTimeMillis());
        }
        if (iA01 != measuredWidth && iA012 != measuredHeight) {
            C2D2 c2d2A06 = c4ku.A06(bitmap, iA01, iA012, true);
            c2d2A03.close();
            c2d2A03 = c2d2A06;
        }
        FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(c09370KjA00);
        try {
            try {
                ((Bitmap) c2d2A03.A09()).compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamA0b);
                fileOutputStreamA0b.close();
                c2d2A03.close();
                return AbstractC44811L6q.A0e(c09370KjA00);
            } finally {
            }
        } finally {
        }
    }
}
