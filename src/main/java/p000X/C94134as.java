package p000X;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.4as */
/* loaded from: classes4.dex */
public final class C94134as {
    public Set A00 = new HashSet();
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C0Js A04;

    public C94134as() {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        this.A04 = awakeTimeSinceBootClock;
        this.A02 = C273518x.A00(16658);
        this.A03 = C273518x.A00(16494);
        this.A01 = C273318u.A00(16419);
    }

    private final View A00(View view, int i, int i2) {
        if (view != null && view.isShown()) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            if (new Rect(i3, i4, view.getWidth() + i3, view.getHeight() + i4).contains(i, i2)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i5 = 0; i5 < childCount; i5++) {
                        View childAt = viewGroup.getChildAt(i5);
                        if (childAt instanceof ViewGroup) {
                            View viewA00 = A00(childAt, i, i2);
                            if (A02(viewA00).length() != 0) {
                                return viewA00;
                            }
                        }
                    }
                }
                if (A02(view).length() != 0) {
                    return view;
                }
            }
        }
        return null;
    }

    private final C46978MYy A01(Activity activity, MotionEvent motionEvent) throws Resources.NotFoundException {
        String string;
        Class<?> cls;
        View viewA00 = A00(activity.findViewById(R.id.content), (int) motionEvent.getX(), (int) motionEvent.getY());
        C48442Bl c48442BlA00 = ((C48432Bk) ((C35221fa) C273418w.A0D(this.A02)).A00.get()).A01.A00();
        String string2 = activity.toString();
        if (string2 == null) {
            string2 = "MISSING_DATA_FOR_FIELD";
        }
        if (viewA00 == null || (cls = viewA00.getClass()) == null || (string = cls.toString()) == null) {
            string = "MISSING_DATA_FOR_FIELD";
        }
        String strA02 = A02(viewA00);
        String str = c48442BlA00.A05;
        if (str == null) {
            str = "MISSING_DATA_FOR_FIELD";
        }
        String str2 = c48442BlA00.A04;
        if (str2 == null) {
            str2 = "MISSING_DATA_FOR_FIELD";
        }
        long jNow = this.A04.now();
        C46978MYy c46978MYy = new C46978MYy();
        c46978MYy.A01 = string2;
        c46978MYy.A04 = string;
        c46978MYy.A05 = strA02;
        c46978MYy.A03 = str;
        c46978MYy.A02 = str2;
        c46978MYy.A00 = jNow;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46978MYy;
    }

    public static final String A02(View view) throws Resources.NotFoundException {
        if (view != null && view.getId() != -1) {
            try {
                String resourceEntryName = view.getContext().getApplicationContext().getResources().getResourceEntryName(view.getId());
                C24750yX.A0C(resourceEntryName);
                return resourceEntryName;
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public final void A03(Activity activity, MotionEvent motionEvent, FbUserSession fbUserSession) throws Resources.NotFoundException {
        C24750yX.A0G(fbUserSession, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (mobileConfigUnsafeContext.Ac4(72341512851168240L)) {
            long jAxI = mobileConfigUnsafeContext.AxI(72622987827807459L);
            if (motionEvent.getActionMasked() != 1 || motionEvent.getEventTime() - motionEvent.getDownTime() > jAxI) {
                return;
            }
            C46978MYy c46978MYyA01 = A01(activity, motionEvent);
            if (C24750yX.areEqual(c46978MYyA01.A01, "MISSING_DATA_FOR_FIELD") || C24750yX.areEqual(c46978MYyA01.A04, "MISSING_DATA_FOR_FIELD") || c46978MYyA01.A05.length() == 0 || C24750yX.areEqual(c46978MYyA01.A03, "MISSING_DATA_FOR_FIELD") || C24750yX.areEqual(c46978MYyA01.A02, "MISSING_DATA_FOR_FIELD")) {
                return;
            }
            C273418w.A0E(this.A01).execute(new RunnableC50112OCy(fbUserSession, this, c46978MYyA01));
        }
    }
}
