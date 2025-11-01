package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.3kC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78193kC extends View {
    public BTS A00;
    public ScheduledFuture A01;
    public final C2TX A02;
    public final C47714Mmz A03;
    public final C92074Sf A04;
    public final C273418w A05;
    public final C273418w A06;
    public final int[] A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C78193kC(Context context, C2TX c2tx) {
        super(context);
        C24750yX.A0G(c2tx, 2);
        setTag(R.id._name_removed__res_0x7f0b08ba, true);
        this.A02 = c2tx;
        this.A06 = C273318u.A01(context, 65552);
        this.A05 = C273518x.A00(16431);
        C92074Sf c92074Sf = new C92074Sf();
        c92074Sf.A00 = context;
        c92074Sf.A01 = C273518x.A00(16431);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c92074Sf;
        this.A03 = new C47714Mmz(this);
        this.A07 = new int[2];
        this.A00 = new BTS(new C4VC(), C17700kr.A00);
    }

    public static Layout A00(Context context, C50122Iq c50122Iq, CharSequence charSequence, float f, int i) {
        c50122Iq.A09(i);
        c50122Iq.A0A(JCC.A00(context, f));
        c50122Iq.A02(JCC.A00(context, f));
        c50122Iq.A0G(charSequence);
        return c50122Iq.A00();
    }

    public static final void A01(Canvas canvas, Layout layout, Layout layout2, boolean z) {
        int iSave = canvas.save();
        try {
            float height = layout.getHeight();
            float fA00 = JCA.A00(layout);
            canvas.translate(z ? canvas.getWidth() - fA00 : 0.0f, canvas.getHeight() - height);
            Paint paint = AbstractC40580JJw.A02;
            paint.setColor(-1);
            paint.setAlpha(200);
            canvas.drawRect(0.0f, 0.0f, fA00, height, paint);
            layout.draw(canvas);
            float height2 = layout2.getHeight();
            float fA002 = JCA.A00(layout2);
            canvas.translate(z ? fA00 - fA002 : 0.0f, -height2);
            paint.setColor(-1);
            paint.setAlpha(200);
            canvas.drawRect(0.0f, 0.0f, fA002, height2, paint);
            layout2.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1084828552);
        super.onAttachedToWindow();
        FbUserSession fbUserSession = C19p.A07;
        this.A01 = ((ScheduledExecutorService) C273418w.A0D(this.A05)).scheduleAtFixedRate(new OBA(C273418w.A04(this.A06), this), 0L, 1L, TimeUnit.SECONDS);
        C0DX.A0C(-809540881, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(2025386418);
        super.onDetachedFromWindow();
        ScheduledFuture scheduledFuture = this.A01;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        invalidate();
        C0DX.A0C(1558916176, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iA00;
        Integer num;
        int iIntValue;
        Layout layoutA00;
        String string;
        Layout layoutA002;
        C24750yX.A0G(canvas, 0);
        C4VC c4vc = (C4VC) this.A00.A01;
        C24750yX.A0G(c4vc, 1);
        int i = 0;
        int i2 = 0;
        Map map = c4vc.A00;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            C47916MqR c47916MqR = (C47916MqR) itA0u.next();
            C24750yX.A0G(c47916MqR, 0);
            i += c47916MqR.A00;
            i2 += c47916MqR.A01;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C4VC.A00((EnumC46594MHc) entryA13.getKey(), sbA0k, ((C47916MqR) entryA13.getValue()).A00, i, true);
            C4VC.A00((EnumC46594MHc) entryA13.getKey(), sbA0k2, ((C47916MqR) entryA13.getValue()).A01, i2, false);
        }
        if (sbA0k.length() != 0) {
            sbA0k.deleteCharAt(sbA0k.length() - 1);
        }
        if (sbA0k2.length() != 0) {
            sbA0k2.deleteCharAt(sbA0k2.length() - 1);
        }
        String strA03 = C24750yX.A03(sbA0k);
        String strA032 = C24750yX.A03(sbA0k2);
        int i3 = AbstractC40580JJw.A00;
        Context context = getContext();
        C24750yX.A0C(context);
        int i4 = AbstractC40580JJw.A01;
        C50122Iq c50122Iq = AbstractC40580JJw.A03;
        Layout layoutA003 = A00(context, c50122Iq, strA03, 16.0f, i4);
        if (layoutA003 != null && (layoutA00 = A00(context, c50122Iq, strA032, 16.0f, i4)) != null) {
            Object objOrNull = this.A02.A00().orNull();
            if (objOrNull == null || (string = objOrNull.toString()) == null) {
                string = "unknown module";
            }
            Layout layoutA004 = A00(context, c50122Iq, string, 12.0f, i4);
            if (layoutA004 != null && (layoutA002 = A00(context, c50122Iq, "Leaf Pixels:", 12.0f, i4)) != null) {
                A01(canvas, layoutA003, layoutA004, false);
                A01(canvas, layoutA00, layoutA002, true);
            }
        }
        if (((List) this.A00.A00).isEmpty()) {
            return;
        }
        int[] iArr = this.A07;
        getLocationOnScreen(iArr);
        float f = -iArr[0];
        float f2 = iArr[1];
        Activity activityA00 = C0A0.A00(context);
        if (activityA00 == null) {
            iA00 = 0;
        } else {
            View decorView = activityA00.getWindow().getDecorView();
            C24750yX.A0C(decorView);
            AbstractC41631rz.A00(decorView, new C42384K5m());
            Resources resources = activityA00.getResources();
            C24750yX.A0C(resources);
            iA00 = C43411vV.A00(resources);
        }
        canvas.translate(f, -(f2 + iA00));
        for (BTP btp : (List) this.A00.A00) {
            C48585NBa c48585NBa = OZO.A00;
            TreeMap treeMap = new TreeMap();
            String str = btp.A02;
            EnumC46594MHc enumC46594MHc = (EnumC46594MHc) btp.A00;
            Rect rect = (Rect) btp.A01;
            C18P.A1K(str, enumC46594MHc);
            C24750yX.A0G(rect, 6);
            int i5 = enumC46594MHc.color;
            Paint paint = AbstractC40580JJw.A02;
            paint.setColor(i5);
            paint.setAlpha(30);
            Rect rect2 = C48585NBa.A00;
            rect2.set(rect);
            rect2.offset(iArr[0], iArr[1]);
            int iSave = canvas.save();
            try {
                canvas.drawRect(rect2, paint);
                c50122Iq.A09(AbstractC40580JJw.A00);
                c50122Iq.A0A(JCC.A00(context, 6.0f));
                c50122Iq.A02(JCC.A00(context, 4.0f));
                c50122Iq.A0G(str);
                Layout layoutA005 = c50122Iq.A00();
                if (layoutA005 != null) {
                    float height = layoutA005.getHeight();
                    float fA00 = JCA.A00(layoutA005);
                    rect2.right = rect2.left + C09670Ly.A01(fA00);
                    rect2.bottom = rect2.top + C09670Ly.A01(height);
                    Rect rect3 = new Rect(rect2);
                    if (!rect3.isEmpty()) {
                        Iterator it = treeMap.navigableKeySet().tailSet(Integer.valueOf(rect3.top)).iterator();
                        while (it.hasNext() && (iIntValue = (num = (Integer) it.next()).intValue()) > rect3.top) {
                            Object obj = treeMap.get(num);
                            C24750yX.A0F(obj);
                            if (Rect.intersects(rect3, (Rect) ((C03R) obj).first)) {
                                rect3.offsetTo(rect3.left + 5, iIntValue);
                            }
                        }
                        treeMap.put(Integer.valueOf(rect3.bottom), C18N.A17(rect3, layoutA005));
                    }
                    canvas.translate(rect3.left, rect3.top);
                    paint.setColor(-1);
                    paint.setAlpha(200);
                    canvas.drawRect(0.0f, 0.0f, fA00, height, paint);
                    layoutA005.draw(canvas);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }
}
