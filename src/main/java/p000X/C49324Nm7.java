package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nm7 */
/* loaded from: classes9.dex */
public final class C49324Nm7 implements C4G0, CallerContextable {
    public static final CallerContext A01 = CallerContext.A09(C49324Nm7.class, "MAGIC_LOGOUT_TAG");
    public static final String __redex_internal_original_name = "FacebookAccountInfoServiceHandler";
    public C0M4 A00;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        ArrayList parcelableArrayList;
        String str = c1nl.A06;
        Bundle bundle = c1nl.A00;
        if (!C18M.A00(182).equals(str) || (parcelableArrayList = bundle.getParcelableArrayList("session_info_list")) == null) {
            return OperationResult.A02(EnumC37701k2.ORCA_SERVICE_UNKNOWN_OPERATION);
        }
        String string = bundle.getString(Property.SYMBOL_Z_ORDER_SOURCE);
        if (string == null) {
            string = "inbox";
        }
        MQ0 mq0 = new MQ0();
        mq0.A01 = parcelableArrayList;
        mq0.A00 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return OperationResult.A07((ArrayList) AbstractC44810L6p.A0c(A01, AbstractC44810L6p.A0F(this.A00), AbstractC44812L6r.A0W(), mq0));
    }
}
