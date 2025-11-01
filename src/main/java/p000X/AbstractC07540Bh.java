package p000X;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.0Bh */
/* loaded from: classes.dex */
public abstract class AbstractC07540Bh {
    public static final View A01(View view, int i) {
        if (view != null) {
            return view.findViewById(i);
        }
        throw AnonymousClass001.A0O();
    }

    public static final View A02(View view, int i) {
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        View viewFindViewById = view.findViewById(i);
        Resources resources = view.getResources();
        C24750yX.A0C(resources);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("Required view with ID %s not found. Either your layout is missing the ID you requested, or you want to use getOptionalView. Only use getOptionalView if you're sure that you need logic that depends on whether a particular child view exists.", resources.getResourceEntryName(i)));
    }

    public static final View A00(Activity activity, int i) {
        View viewFindViewById = activity.findViewById(i);
        Resources resources = activity.getResources();
        C24750yX.A0C(resources);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("Required view with ID %s not found. Either your layout is missing the ID you requested, or you want to use getOptionalView. Only use getOptionalView if you're sure that you need logic that depends on whether a particular child view exists.", resources.getResourceEntryName(i)));
    }
}
