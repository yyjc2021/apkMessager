package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Locale;

/* renamed from: X.Nm3 */
/* loaded from: classes9.dex */
public final class C49321Nm3 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "QuickExperimentSyncServiceHandler";
    public Context A00;
    public C49478Noy A01;
    public C43N A02;
    public C0M4 A03;
    public InterfaceC12750aj A04;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        boolean z;
        String str;
        C48c c48cEdit;
        C28051Cd c28051Cd;
        List listA0t;
        String strJoin;
        String str2 = c1nl.A06;
        FbUserSession fbUserSession = c1nl.A01;
        if ("sync_qe".equals(str2)) {
            z = false;
        } else {
            if (!C18M.A00(2153).equals(str2)) {
                if (!"log_to_qe".equals(str2)) {
                    throw AbstractC10760Rg.A04("Unknown operation type: ", str2);
                }
                ((C1UK) this.A04.get()).A06(c1nl.A02, this.A01, c1nl.A00.getParcelable("experiment_logging_params"));
                return OperationResult.A00;
            }
            z = true;
        }
        MW2 mw2 = (MW2) this.A03.get();
        Bundle bundle = c1nl.A00;
        bundle.getInt("chunk_count");
        bundle.getInt("chunk_number");
        Object objA03 = C1C7.A03(mw2.A0A, fbUserSession, 115435);
        if (z) {
            C30851Pw.A00(mw2.A07);
            str = "Device Id must be available";
        } else {
            z = (((FbUserSessionImpl) fbUserSession).A00.equals(ConstantsKt.CAMERA_ID_FRONT) || objA03 == null) ? false : true;
            str = "UID an UID Hash must be available";
        }
        Preconditions.checkState(z, str);
        if (z) {
            C28051Cd c28051Cd2 = AbstractC47605MlA.A01;
            c28051Cd = AbstractC47605MlA.A00;
            c48cEdit = mw2.A0B.edit();
            c48cEdit.CkB(c28051Cd2, mw2.A06.now());
            strJoin = Locale.getDefault().toString();
        } else {
            C0M4 c0m4 = mw2.A09;
            C29051Hk c29051Hk = (C29051Hk) ((C48615NCj) c0m4.get()).A00.get();
            C28061Ce c28061Ce = AbstractC28041Cc.A0B;
            C28051Cd c28051CdA06 = c29051Hk.A06(c28061Ce, "config/qe/last_fetch_time_ms", true);
            C28051Cd c28051CdA062 = ((C29051Hk) ((C48615NCj) c0m4.get()).A00.get()).A06(c28061Ce, "config/qe/last_fetch_locale", true);
            C48c c48cEdit2 = mw2.A0B.edit();
            c48cEdit2.CkB(c28051CdA06, mw2.A06.now());
            c48cEdit2.CkF(c28051CdA062, Locale.getDefault().toString());
            c48cEdit2.commit();
            c48cEdit = mw2.A0B.edit();
            c28051Cd = C48615NCj.A02;
            C47890Mq0 c47890Mq0 = mw2.A02;
            if (C18P.A1Y(c47890Mq0.A01)) {
                String strBGI = c47890Mq0.A00.BGI(c28051Cd, "");
                if (strBGI.equals("")) {
                    listA0t = C18N.A11();
                } else {
                    Splitter.C04045 c04045 = new Splitter.C04045(Splitter.m409on(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1), strBGI);
                    listA0t = C18N.A11();
                    AbstractC53412Zr.A0C(c04045, listA0t);
                }
            } else {
                listA0t = AnonymousClass001.A0t();
            }
            Preconditions.checkArgument(listA0t.size() <= 5, "Too many UIDs were initially stored in the system.");
            if (listA0t instanceof ImmutableList) {
                listA0t = AbstractC29301Ir.A02(listA0t);
            }
            listA0t.remove(objA03);
            if (listA0t.size() >= 5) {
                listA0t = listA0t.subList(0, 4);
            }
            listA0t.add(0, objA03);
            strJoin = new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).join(listA0t);
        }
        c48cEdit.CkF(c28051Cd, strJoin);
        c48cEdit.commit();
        ImmutableList.builder();
        mw2.A08.get();
        if (z) {
            throw AnonymousClass001.A0R("getSessionlessExperimentNames");
        }
        throw AnonymousClass001.A0R("getSessionedExperimentNames");
    }
}
