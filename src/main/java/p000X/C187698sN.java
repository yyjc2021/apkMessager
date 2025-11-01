package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.BadParcelableException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.omnistore.mqtt.ConnectionStarter;
import com.facebook.sync.SyncInitializer;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8sN */
/* loaded from: classes5.dex */
public final class C187698sN implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f523$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C187698sN(Object obj, Object obj2, int i) {
        this.f523$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        switch (this.f523$t) {
            case 0:
                iA00 = C0D8.A00(1042126191);
                if (!intent.getBooleanExtra("connected", false)) {
                    DeviceConditionHelper.A00((DeviceConditionHelper) this.A00, C0RG.A01);
                }
                i = -864486216;
                break;
            case 1:
                iA00 = C0D8.A00(-1868506465);
                try {
                    DeviceConditionHelper.A00((DeviceConditionHelper) this.A00, ((NetworkInfo) intent.getParcelableExtra("networkInfo")).isConnected() ? C0RG.A0C : C0RG.A01);
                    i = -1999692824;
                    break;
                } catch (BadParcelableException e) {
                    DeviceConditionHelper deviceConditionHelper = (DeviceConditionHelper) this.A00;
                    DeviceConditionHelper.A00(deviceConditionHelper, C0RG.A0C);
                    C18N.A0I(deviceConditionHelper.A05).softReport("DeviceConditionHelper", e);
                    C0D8.A01(690963163, iA00);
                    return;
                }
            case 2:
                iA00 = C0D8.A00(-627850020);
                DeviceConditionHelper.A00((DeviceConditionHelper) this.A00, C0RG.A0C);
                i = 997415096;
                break;
            case 3:
                iA00 = C0D8.A00(539796231);
                C74P.A00((C74P) this.A01);
                ((InterfaceC21955AdE) this.A00).Clz();
                i = -641779784;
                break;
            case 4:
                iA00 = C0D8.A00(-1909107904);
                C97004gW c97004gW = (C97004gW) this.A00;
                ((InterfaceC88614Az) c97004gW.A01.get()).DDo(C0RG.A0C, C0RG.A01, new RunnableC21557ARh((FbUserSession) this.A01, c97004gW), "Video Player Service");
                i = -1282194930;
                break;
            case 5:
                iA00 = C0D8.A00(-644369526);
                C136916bJ.A02((C136916bJ) this.A00, C0RG.A00);
                i = 1014879778;
                break;
            case 6:
                iA00 = C0D8.A00(629181630);
                ((InterfaceC165037nE) this.A01).Clu("payments_updated");
                i = 1948784288;
                break;
            case 7:
                iA00 = C18P.A04(intent, 886179996);
                ((ConnectionStarter) this.A01).handleIntent(intent, (InterfaceC162677j9) this.A00);
                i = -339593555;
                break;
            default:
                SyncInitializer syncInitializer = (SyncInitializer) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                if (C0RG.A01 == AbstractC58222jC.A01(intent.getIntExtra("event", AbstractC58222jC.A00(C0RG.A0N)))) {
                    SyncInitializer.A00(fbUserSession, EnumC96604fl.NORMAL, syncInitializer, C18M.A00(494), syncInitializer.A0B);
                    return;
                }
                return;
        }
        C0D8.A01(i, iA00);
    }
}
