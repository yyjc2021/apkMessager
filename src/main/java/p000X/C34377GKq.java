package p000X;

import android.content.pm.PackageInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.intent.model.AiActivityShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MontageShareIntentModel;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.GKq */
/* loaded from: classes7.dex */
public final class C34377GKq {
    public static final C51V A02 = new C51V();
    public final C273418w A01 = AbstractC93734aB.A0b();
    public final C273418w A00 = ECF.A0c();

    public final long A00(boolean z) {
        if (z) {
            return 100L;
        }
        return C18N.A0B(AbstractC93744aC.A0L(this.A01), 36597214478470905L);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(FbUserSession fbUserSession, BroadcastFlowIntentModel broadcastFlowIntentModel, EnumC32463FLf enumC32463FLf) {
        PackageInfo packageInfoA01;
        AbstractC93754aD.A1K(fbUserSession, enumC32463FLf);
        if (broadcastFlowIntentModel == null) {
            return false;
        }
        if (broadcastFlowIntentModel instanceof FacebookStoryIntentModel) {
            String str = "newsfeed".equalsIgnoreCase(((FacebookStoryIntentModel) broadcastFlowIntentModel).A04) ? "371" : ConstantsKt.CAMERA_ID_FRONT;
            PackageInfo packageInfoA012 = ((AbstractC18840mw) C273418w.A0D(this.A00)).A01("com.facebook.katana", 0);
            if (packageInfoA012 == null || A02.compare(packageInfoA012.versionName, str) < 0) {
                if (!(broadcastFlowIntentModel instanceof ForwardIntentModel) && !(broadcastFlowIntentModel instanceof MediaShareIntentModel)) {
                    if (broadcastFlowIntentModel instanceof ContactShareIntentModel) {
                        boolean z = ((ContactShareIntentModel) broadcastFlowIntentModel).A01.A07;
                        C4A5 c4a5A03 = C1CO.A03();
                        if ((!z || C18N.A1X(c4a5A03, 72339408317187348L)) && C18N.A1X(c4a5A03, 2378182417530750226L)) {
                        }
                    }
                    if (!(broadcastFlowIntentModel instanceof LinkShareIntentModel)) {
                    }
                } else if (broadcastFlowIntentModel.BDW() != EnumC32463FLf.A0A && broadcastFlowIntentModel.BDW() != EnumC32463FLf.A0B) {
                    if (!(broadcastFlowIntentModel instanceof LinkShareIntentModel)) {
                        LinkShareIntentModel linkShareIntentModel = (LinkShareIntentModel) broadcastFlowIntentModel;
                        if ((EnumC32463FLf.A06 != linkShareIntentModel.A01 || (packageInfoA01 = ((AbstractC18840mw) C273418w.A0D(this.A00)).A01("com.facebook.katana", 0)) == null || A02.compare(packageInfoA01.versionName, ConstantsKt.CAMERA_ID_FRONT) < 0) && !linkShareIntentModel.A01.isExternalShareSource) {
                            if (broadcastFlowIntentModel.BDW() != EnumC32463FLf.A08) {
                                return false;
                            }
                        }
                    }
                }
            }
        } else if (broadcastFlowIntentModel instanceof ContactShareIntentModel) {
            boolean z2 = ((ContactShareIntentModel) broadcastFlowIntentModel).A01.A07;
            C4A5 c4a5A032 = C1CO.A03();
            if ((z2 && !C18N.A1X(c4a5A032, 72339408317187348L)) || !C18N.A1X(c4a5A032, 2378182417530750226L)) {
            }
        } else if (!(broadcastFlowIntentModel instanceof MontageShareIntentModel) && !(broadcastFlowIntentModel instanceof AiActivityShareIntentModel)) {
        }
        return enumC32463FLf != EnumC32463FLf.A05;
    }
}
