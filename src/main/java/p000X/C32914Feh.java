package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.List;
import java.util.Set;

/* renamed from: X.Feh */
/* loaded from: classes7.dex */
public final class C32914Feh {
    public Context A00;
    public FbUserSession A01;
    public C1Ae A02;
    public C34447GSv A03;

    /* JADX WARN: Removed duplicated region for block: B:58:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(Context context, ThreadSummary threadSummary, FNA fna, MigColorScheme migColorScheme, String str, String str2) throws NumberFormatException {
        Set<String> stringSet;
        String strA0g;
        List listA0w;
        C24750yX.A0G(context, 0);
        C18O.A1N(migColorScheme, 1, fna);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36325690928421606L);
        if (zA1X) {
            String strBGH = C18P.A0W().BGH(AbstractC93744aC.A0N(C28061Ce.A01, AbstractC28041Cc.A0A, "supervision_target_user_ids", ((FbUserSessionImpl) this.A01).A02));
            if (strBGH != null && (listA0w = C18O.A0w(strBGH, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) != null) {
                stringSet = AbstractC12100Xa.A0x(listA0w);
            }
            return false;
        }
        stringSet = context.getSharedPreferences("supervision_", 0).getStringSet("supervision_target_user_ids", null);
        if (stringSet != null && stringSet.contains(str2)) {
            String strA0i = C18P.A0i();
            ECF.A1Q(this.A02, 68401);
            C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
            c23061AwO.A0M(2132030948);
            c23061AwO.A0J(C18O.A0f(context, str, (zA1X ? C18P.A0W().Atr(AbstractC93744aC.A0N(C28061Ce.A01, AbstractC28041Cc.A0A, "supervision_target_user_type", ((FbUserSessionImpl) this.A01).A02), -1) : context.getSharedPreferences("supervision_", 0).getInt("supervision_target_user_type", -1)) == 1 ? 2132030950 : 2132030949));
            c23061AwO.A0D(GUK.A00, 2132029486);
            c23061AwO.A0B(new DialogInterfaceOnClickListenerC34452GTg(context, threadSummary, fna, this, str2, strA0i), 2132023266);
            c23061AwO.A03();
            C34447GSv c34447GSv = this.A03;
            ThreadKey threadKeyA0O = ECI.A0O(threadSummary);
            long j = Long.parseLong(str2);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34447GSv.A01), "messenger_wellbeing_supervised_block_prevent_impression");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A5q(C34447GSv.A00(threadKeyA0O, c34447GSv), Property.SYMBOL_Z_ORDER_SOURCE);
                c62112rgA0A.A5q(fna.A01(), "entry_point");
                c62112rgA0A.A0F("source_owner");
                if (threadKeyA0O == null) {
                    strA0g = "";
                    c62112rgA0A.A7f("thread_id", strA0g);
                    c62112rgA0A.A6X("other_user_id", Long.valueOf(j));
                    c62112rgA0A.A7f(TraceFieldType.RequestID, strA0i);
                    c62112rgA0A.Beo();
                } else {
                    strA0g = C18O.A0g(threadKeyA0O);
                    if (strA0g == null) {
                        strA0g = "";
                    }
                    if (strA0g == null) {
                    }
                    c62112rgA0A.A7f("thread_id", strA0g);
                    c62112rgA0A.A6X("other_user_id", Long.valueOf(j));
                    c62112rgA0A.A7f(TraceFieldType.RequestID, strA0i);
                    c62112rgA0A.Beo();
                }
            }
            return true;
        }
        return false;
    }
}
