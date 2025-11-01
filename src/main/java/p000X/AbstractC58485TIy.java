package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.view.View;
import redex.C$StoreFenceHelper;

/* renamed from: X.TIy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58485TIy {
    public static final Handler A00 = AnonymousClass001.A09();

    public static void A00(View view, C118825ig c118825ig, HTZ htz, HTZ htz2) {
        TXw tXw;
        C58778TcW c58778TcW = (C58778TcW) HYL.A07(htz, c118825ig);
        A00.removeCallbacks(c58778TcW.A03);
        boolean z = htz.getBoolean(67, false);
        String string = htz.getString(68);
        String str = string != null ? string : "all";
        if (c58778TcW.A02) {
            tXw = c58778TcW.A00;
            if (tXw != null) {
                tXw.A07 = z;
                tXw.A05 = str;
            }
        } else {
            S3P s3p = new S3P();
            s3p.A05 = new C06A(2);
            s3p.A02 = c118825ig;
            s3p.A04 = htz;
            s3p.A03 = htz2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Context context = c118825ig.A00;
            GestureDetector gestureDetector = new GestureDetector(context, s3p);
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, s3p);
            scaleGestureDetector.setQuickScaleEnabled(false);
            scaleGestureDetector.setStylusScaleEnabled(false);
            c58778TcW.A01 = s3p;
            tXw = new TXw();
            tXw.A08 = false;
            tXw.A04 = s3p;
            tXw.A02 = gestureDetector;
            tXw.A03 = scaleGestureDetector;
            tXw.A07 = z;
            tXw.A05 = str;
            tXw.A06 = false;
            tXw.A00 = Float.MAX_VALUE;
            tXw.A01 = Float.MAX_VALUE;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c58778TcW.A00 = tXw;
            c58778TcW.A02 = true;
        }
        S3P s3p2 = c58778TcW.A01;
        if (s3p2 != null) {
            s3p2.A01 = view;
        }
        if (z && (view instanceof C36585HZv)) {
            ((C36585HZv) view).A00 = new TES(c58778TcW);
        }
        view.setOnTouchListener(tXw);
        view.setOnKeyListener(new ViewOnKeyListenerC36677HbQ(c58778TcW));
    }
}
