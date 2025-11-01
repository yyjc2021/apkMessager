package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final class MYL {
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C46803MQr A07;
    public LCT A08;
    public PrivacyContext A09;
    public C1YL A0A;
    public C2OJ A0B;
    public AtomicBoolean A0C;
    public AtomicBoolean A0D;
    public C0K4 A0E;

    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        int i;
        C02M.A05("UnifiedPresenceMailboxImpl.loadPresenceStateForAllUsers", -98903474);
        try {
            if (!((C4BJ) C273418w.A0D(this.A03)).BYw() || ((C4BJ) C273418w.A0D(this.A03)).BZ1()) {
                i = 2104608294;
            } else {
                User userAwz = ((C4BJ) C273418w.A0D(this.A03)).Awz();
                if (!C24750yX.areEqual(userAwz != null ? userAwz.A17 : null, ConstantsKt.CAMERA_ID_FRONT)) {
                    AtomicBoolean atomicBoolean = this.A0C;
                    if (atomicBoolean.get() && C273418w.A00(this.A04) - this.A00 < LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                        i = 752186249;
                    } else if (C273418w.A00(this.A04) - this.A00 < 0) {
                        i = -1210974565;
                    } else {
                        atomicBoolean.set(true);
                        this.A00 = C273418w.A00(this.A04);
                        this.A0B.A02(new L8H(this, 25), this.A09, C18P.A1Z(this.A0E));
                        i = -788456885;
                    }
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1516368581);
            throw th;
        }
    }
}
