package p000X;

import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.meta.warp.core.api.engine.camera.CallCameraState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aq8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22708Aq8 extends C0L1 implements Function3 {

    /* renamed from: $t */
    public final int f1005$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22708Aq8(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f1005$t = i;
        if (i != 0) {
            cls = WarpMessengerCallEngine.class;
            str = "handleActiveCameraUpdates(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V";
            i2 = 0;
            i3 = 3;
            str2 = "handleActiveCameraUpdates";
        } else {
            cls = C23110AxH.class;
            str = "combineUserListWithSelectedIds(Lcom/facebook/messaging/montage/common/model/Resource;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
            i2 = 0;
            i3 = 3;
            str2 = "combineUserListWithSelectedIds";
        }
        super(i3, obj, cls, str2, str, i2);
    }

    public static final C5P A00(MsgrQuicksnapAudience msgrQuicksnapAudience, Set set) {
        String str = msgrQuicksnapAudience.A00;
        String str2 = msgrQuicksnapAudience.A01;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = msgrQuicksnapAudience.A02;
        boolean zContains = set.contains(str);
        boolean z = msgrQuicksnapAudience.A05;
        C24750yX.A0G(str, 1);
        C5P c5p = new C5P();
        c5p.A00 = str;
        c5p.A01 = str2;
        c5p.A02 = str3;
        c5p.A03 = zContains;
        c5p.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5p;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        List list;
        Iterable iterableA0e;
        if (this.f1005$t != 0) {
            String str = (String) obj;
            String str2 = (String) obj2;
            String str3 = (String) obj3;
            WarpMessengerCallEngine warpMessengerCallEngine = (WarpMessengerCallEngine) AbstractC22356AkH.A0o(str, this);
            if (str2 != null) {
                C0WF c0wf = warpMessengerCallEngine.A0O;
                CallCameraState callCameraState = (CallCameraState) c0wf.getValue();
                if (callCameraState != null && HeraCallEngineStateKt.isWearableCameraEnabled(callCameraState)) {
                    CallCameraState callCameraState2 = (CallCameraState) c0wf.getValue();
                    str2 = callCameraState2 != null ? callCameraState2.deviceIdDesired_ : null;
                    CallCameraState callCameraState3 = (CallCameraState) c0wf.getValue();
                    str3 = callCameraState3 != null ? callCameraState3.cameraIdDesired_ : null;
                    warpMessengerCallEngine.A0G.A05(str, true);
                }
            }
            warpMessengerCallEngine.getCameraApi().updateActiveCamera(str, str2, str3);
            if (C24750yX.areEqual(str2, ConstantsKt.DEVICE_ID_HOST) && !warpMessengerCallEngine.A0A) {
                WarpMessengerCallEngine.A05(warpMessengerCallEngine, warpMessengerCallEngine.A0G.A06());
            }
            return C0Es.A00;
        }
        Set set = (Set) obj2;
        C23110AxH c23110AxH = (C23110AxH) this.receiver;
        List list2 = (List) ResourceCoroutineExtKt.A01((AbstractC26039CPi) obj);
        if (list2 == null) {
            return C17700kr.A00;
        }
        MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = c23110AxH.A02;
        if (msgrQuicksnapAudienceList == null || (list = msgrQuicksnapAudienceList.A04) == null) {
            list = C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj4 : list2) {
            MsgrQuicksnapAudience msgrQuicksnapAudience = (MsgrQuicksnapAudience) obj4;
            Set set2 = c23110AxH.A03;
            if (set2 == null) {
                C24750yX.A0O("initialSelectedUsers");
                throw C0RU.createAndThrow();
            }
            AbstractC22358AkJ.A1W(msgrQuicksnapAudience.A00, obj4, arrayListA0t, set2);
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj5 : arrayListA0t) {
            if (((MsgrQuicksnapAudience) obj5).A05) {
                arrayListA0t2.add(obj5);
            } else {
                arrayListA0t3.add(obj5);
            }
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(A00((MsgrQuicksnapAudience) it.next(), set));
        }
        if (arrayListA0t2.isEmpty()) {
            iterableA0e = C17700kr.A00;
        } else {
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 2);
            C5O c5o = new C5O();
            c5o.A01 = "";
            c5o.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            List listA07 = C24750yX.A07(c5o);
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t2);
            Iterator it2 = arrayListA0t2.iterator();
            while (it2.hasNext()) {
                arrayListA1S2.add(A00((MsgrQuicksnapAudience) it2.next(), set));
            }
            iterableA0e = AbstractC12100Xa.A0e(arrayListA1S2, listA07);
        }
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(iterableA0e, arrayListA1S);
        Integer num2 = C0RG.A01;
        C24750yX.A0G(num2, 2);
        C5O c5o2 = new C5O();
        c5o2.A01 = "";
        c5o2.A00 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA072 = C24750yX.A07(c5o2);
        ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA0t3);
        Iterator it3 = arrayListA0t3.iterator();
        while (it3.hasNext()) {
            arrayListA1S3.add(A00((MsgrQuicksnapAudience) it3.next(), set));
        }
        return AbstractC12100Xa.A0e(AbstractC12100Xa.A0e(arrayListA1S3, listA072), arrayListA0e);
    }
}
