package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class L9F implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "RegistrationHandler";
    public final C0M4 A00 = C271918d.A00(131167);
    public final C0M4 A01 = C271918d.A00(131801);
    public final L9G A02 = (L9G) AbstractC272018e.A05(131165);
    public final Context A03;

    @NeverInline
    public L9F(Context context) {
        this.A03 = context;
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws Exception {
        Object objA0c;
        String str = c1nl.A06;
        if ("register_push".equals(str)) {
            objA0c = AbstractC44812L6r.A0W().A05(null, AbstractC44810L6p.A0F(this.A00), null, c1nl.A00.getParcelable("registerPushTokenParams"));
        } else {
            if ("unregister_push".equals(str)) {
                AbstractC44812L6r.A0W().A08(AbstractC44810L6p.A0F(this.A01), c1nl.A00.getParcelable("unregisterPushTokenParams"));
                return OperationResult.A00;
            }
            if (!"register_push_no_user".equals(str)) {
                throw new Exception("Unknown type");
            }
            Parcelable parcelable = c1nl.A00.getParcelable("registerPushTokenNoUserParams");
            C1UK c1ukA0W = AbstractC44812L6r.A0W();
            objA0c = AbstractC44810L6p.A0c(CallerContext.A09(getClass(), "MAGIC_LOGOUT_TAG"), this.A02, c1ukA0W, parcelable);
        }
        return OperationResult.A05(objA0c);
    }
}
