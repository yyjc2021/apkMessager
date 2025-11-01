package p000X;

import com.facebook.presence.DefaultPresenceManager;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.1YN */
/* loaded from: classes2.dex */
public final class C1YN {
    public static final List A03;
    public static final List A04;
    public final C273418w A02 = C273518x.A00(65608);
    public Integer A00 = C0RG.A00;
    public ListIterator A01 = A04.listIterator();

    static {
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) "inbox_visible", (Object) "received_partial_active_ids", (Object) "received_full_active_ids");
        C24750yX.A0C(immutableListM413of);
        A03 = immutableListM413of;
        ImmutableList immutableListM415of = ImmutableList.m415of((Object) "load_active_users_start", (Object) "load_active_users_end", (Object) "prepare_view_model_start", (Object) "prepare_view_model_end", (Object) "view_render_end");
        C24750yX.A0C(immutableListM415of);
        A04 = immutableListM415of;
    }

    public final Integer A00() {
        C0M4 c0m4 = this.A02.A00;
        return ((DefaultPresenceManager) ((C46M) c0m4.get())).A01 == EnumC32091Xz.A06 ? C0RG.A0C : ((DefaultPresenceManager) ((C46M) c0m4.get())).A00 == EnumC32091Xz.A04 ? C0RG.A01 : C0RG.A00;
    }
}
