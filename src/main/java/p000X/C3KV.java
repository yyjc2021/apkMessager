package p000X;

import android.content.res.Resources;
import android.view.View;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.3KV, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3KV {
    public static final Pattern A00 = Pattern.compile("\\w*:id/(\\w*)");

    public static final String A00(View view) throws Resources.NotFoundException {
        try {
            if (view.getId() <= 0) {
                return null;
            }
            String resourceName = view.getContext().getResources().getResourceName(view.getId());
            Matcher matcher = A00.matcher(resourceName);
            String strGroup = matcher.find() ? matcher.group(1) : null;
            return strGroup == null ? resourceName : strGroup;
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }
}
