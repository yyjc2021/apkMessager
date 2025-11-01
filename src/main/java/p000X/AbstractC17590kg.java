package p000X;

import android.widget.BaseAdapter;
import com.facebook.profilo.provider.constants.ExternalProviders;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17590kg {
    @NeverInline
    public static void A00(BaseAdapter baseAdapter, int i) {
        ExternalProviders.A07.A00().A01(6, 19, i, 0, 0L);
        baseAdapter.notifyDataSetChanged();
    }

    public static void A01(BaseAdapter baseAdapter, int i) {
        ExternalProviders.A07.A00().A01(6, 19, i, 0, 0L);
        baseAdapter.notifyDataSetInvalidated();
    }
}
