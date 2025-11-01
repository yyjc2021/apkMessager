package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.common.callercontext.CallerContextable;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.M1d */
/* loaded from: classes9.dex */
public final class C46440M1d extends AbstractC46985MZg implements CallerContextable {
    public static final String __redex_internal_original_name = "UberbarDataSource";
    public Context A00;
    public Handler A01;
    public C1D3 A02;
    public InterfaceC76673fl A03;
    public C46438M1b A04;
    public NGN A05;

    public static ImmutableList A00(List list) {
        String str;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iOrdinal = ((EnumC46580MGj) it.next()).ordinal();
            if (iOrdinal == 0) {
                str = "user";
            } else if (iOrdinal == 1) {
                str = "page";
            } else if (iOrdinal == 3) {
                str = "group";
            } else if (iOrdinal == 4) {
                str = "event";
            }
            builder.add((Object) str);
        }
        return builder.build();
    }
}
