package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;

/* renamed from: X.Nix */
/* loaded from: classes9.dex */
public final class C49190Nix implements CallerContextable {
    public static final String __redex_internal_original_name = "PaymentsIdvProtocol";
    public Context A00;
    public FbUserSession A01;
    public EZI A02;
    public C0M4 A03;
    public C0M4 A04;
    public SettableFuture A05;

    public SettableFuture A00(MZ1 mz1) {
        SettableFuture settableFuture;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = mz1.A01.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(31);
            c58472jeA0H.A0A("field_id", AnonymousClass001.A0j(entryA13));
            c58472jeA0H.A0A("value", AnonymousClass001.A0i(entryA13));
            builder.add((Object) c58472jeA0H);
        }
        EZI ezi = new EZI(68);
        String str = mz1.A06;
        ezi.A0A("actor_id", str);
        ezi.A0A("receiver_id", str);
        ezi.A0A("submitted_screen", mz1.A04);
        AbstractC44813L6s.A11(ezi, mz1.A02);
        ezi.A0A("product_type", mz1.A03);
        ezi.A0A("session_id", mz1.A05);
        ezi.A0B("field_user_input_list", builder.build());
        EZI ezi2 = this.A02;
        if (ezi2 != null && ezi.A04().equals(ezi2.A04()) && AbstractC85763z2.A02(this.A05) && (settableFuture = this.A05) != null) {
            return settableFuture;
        }
        this.A05 = C18N.A0f();
        C18N.A14(this.A03).execute(new RunnableC50122ODi(ezi, mz1, this));
        return this.A05;
    }
}
