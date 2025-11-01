package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.inject.FbInjector;
import com.facebook.user.model.User;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GIq */
/* loaded from: classes7.dex */
public final class C34334GIq {
    public View A00;
    public C30464EOo A01;
    public BetterRecyclerView A02;
    public final Context A03 = FbInjector.A00();
    public final HTL A04 = (HTL) AbstractC272018e.A05(486);

    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList A00(ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = immutableList.size();
        while (true) {
            size--;
            if (size < 0) {
                return builder.build();
            }
            User user = (User) immutableList.get(size);
            String str = Platform.stringIsNullOrEmpty(user.A0a.firstName) ? user.A0a.displayName : user.A0a.firstName;
            G2B g2b = new G2B();
            g2b.A00 = user;
            g2b.A02 = str;
            g2b.A01 = user.A17;
            builder.add((Object) g2b);
        }
    }
}
