package p000X;

import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Joiner;
import com.google.common.base.Joiner.C04002;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhE */
/* loaded from: classes7.dex */
public final class C34899GhE implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "DeleteMessagesMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        Joiner joiner = new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        Joiner.C04002 c04002 = joiner.new C04002(joiner);
        ImmutableSet immutableSet = ((DeleteMessagesParams) obj).A01;
        C24750yX.A0G(immutableSet, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableSet);
        Iterator<E> it = immutableSet.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC33399Foz.A00(AnonymousClass001.A0h(it)));
        }
        String strJoin = c04002.join(arrayListA1R);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("ids", strJoin));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        return new C864740u(C0RG.A00, "deleteMessages", "DELETE", "", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
