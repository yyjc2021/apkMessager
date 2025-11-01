package com.facebook.messaging.rtc.incall.impl.root;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.facebook.widget.CustomFrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165607oQ;
import p000X.AbstractC190188xX;
import p000X.C0RU;
import p000X.C175818Im;
import p000X.C175828In;
import p000X.C24750yX;
import p000X.C8G8;
import p000X.C8GH;
import p000X.C8J7;

/* loaded from: classes5.dex */
public final class WindowInsetsReportingFrameLayout extends CustomFrameLayout {
    public C8G8 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowInsetsReportingFrameLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        C24750yX.A0G(rect, 0);
        Rect rect2 = new Rect(rect);
        boolean zFitSystemWindows = super.fitSystemWindows(rect);
        C8G8 c8g8 = this.A00;
        if (c8g8 != null) {
            C8GH c8gh = c8g8.A00.A0E;
            if (c8gh == null) {
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            C8J7 c8j7 = (C8J7) c8gh.A07.A00.get();
            if (!C24750yX.areEqual(c8j7.A06, rect2)) {
                c8j7.A06 = rect2;
                Set set = c8j7.A0S;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((AbstractC190188xX) it.next()).A05();
                }
                C8J7.A01(c8j7);
                C8J7.A02(c8j7);
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    ((AbstractC190188xX) it2.next()).A00();
                }
                C8J7.A01(c8j7);
            }
            C175818Im c175818ImA01 = C8GH.A01(c8gh);
            c175818ImA01.A05 = rect2;
            if (!c175818ImA01.A0A.contains("windowInsetsPadding")) {
                HashSet hashSet = new HashSet(c175818ImA01.A0A);
                c175818ImA01.A0A = hashSet;
                hashSet.add("windowInsetsPadding");
            }
            c8gh.A0a(new C175828In(c175818ImA01));
        }
        return zFitSystemWindows;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowInsetsReportingFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowInsetsReportingFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
    }
}
