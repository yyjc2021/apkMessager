package p000X;

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: X.9yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209989yt {
    public static final void A00(ViewGroup viewGroup, C209989yt c209989yt, List list) {
        Object objCast;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                A00((ViewGroup) childAt, c209989yt, list);
            }
            if (TextureView.class.isInstance(childAt) && (objCast = TextureView.class.cast(childAt)) != null) {
                list.add(objCast);
            }
        }
    }
}
