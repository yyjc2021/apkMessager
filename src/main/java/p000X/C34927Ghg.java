package p000X;

import com.facebook.platform.opengraph.model.OpenGraphActionRobotextComposer;
import com.facebook.platform.opengraph.server.GetRobotextPreviewMethod$Params;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Ghg */
/* loaded from: classes7.dex */
public final class C34927Ghg implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetRobotextPreviewMethod";
    public final C273418w A00 = C273318u.A00(98423);
    public final C273418w A01 = C273518x.A00(98421);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        GetRobotextPreviewMethod$Params getRobotextPreviewMethod$Params = (GetRobotextPreviewMethod$Params) obj;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(getRobotextPreviewMethod$Params, 0);
        C38441lR c38441lR = (C38441lR) C273418w.A0D(this.A00);
        String str = getRobotextPreviewMethod$Params.A04;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC89754Go interfaceC89754GoA1B = c38441lR.A05(str).A1B();
        C24750yX.A0C(interfaceC89754GoA1B);
        Iterator itA0Q = ((AbstractC38141kx) interfaceC89754GoA1B).A0Q();
        C24750yX.A0C(itA0Q);
        while (itA0Q.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
            String strA0j = AnonymousClass001.A0j(entryA13);
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) entryA13.getValue();
            if (!"image".equals(strA0j)) {
                arrayListA0v.add(new BasicNameValuePair(strA0j, abstractC38141kx.A0c() ? abstractC38141kx.A0L() : abstractC38141kx.toString()));
            }
        }
        arrayListA0v.add(new BasicNameValuePair("preview", ConstantsKt.CAMERA_ID_BACK));
        arrayListA0v.add(new BasicNameValuePair("proxied_app_id", getRobotextPreviewMethod$Params.A01));
        arrayListA0v.add(new BasicNameValuePair("android_key_hash", getRobotextPreviewMethod$Params.A02));
        String str2 = getRobotextPreviewMethod$Params.A03;
        if (str2 != null) {
            arrayListA0v.add(new BasicNameValuePair("fb:channel", str2));
        }
        return new C864740u(C0RG.A01, "get_robotext_preview_method", "POST", AbstractC10760Rg.A0Z("me/", getRobotextPreviewMethod$Params.A00), arrayListA0v);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        C24750yX.A0C(abstractC38141kxA0h);
        if (abstractC38141kxA0h.A0d("data")) {
            AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0h.A0G("data");
            if (abstractC38141kxA0G == null) {
                throw AnonymousClass001.A0O();
            }
            abstractC38141kxA0h = abstractC38141kxA0G.A0E(0);
        }
        C4Qu c4Qu = new C4Qu(null, abstractC38141kxA0h);
        c4Qu.A00 = (AbstractC91914Qt) C273418w.A0D(this.A01);
        return c4Qu.A1G(OpenGraphActionRobotextComposer.class);
    }
}
