package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Ghb */
/* loaded from: classes7.dex */
public final class C34922Ghb implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetThreadImageMethod";
    public final NF1 A00 = (NF1) C272118f.A01(100995);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C864240o c864240o;
        ModifyThreadParams modifyThreadParams = (ModifyThreadParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        ThreadKey threadKey = modifyThreadParams.A02;
        arrayListA0t.add(new BasicNameValuePair("tid", threadKey == null ? modifyThreadParams.A09 : C18O.A0g(threadKey)));
        arrayListA0t.add(new BasicNameValuePair("is_ai_generated_image", modifyThreadParams.A0A ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT));
        MediaResource mediaResource = modifyThreadParams.A06;
        if (mediaResource != null) {
            c864240o = new C864240o(this.A00.A01(mediaResource), "image");
        } else {
            arrayListA0t.add(new BasicNameValuePair("delete", ConstantsKt.CAMERA_ID_BACK));
            c864240o = null;
        }
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, C18M.A00(2114));
        c864640t.A0F = "method/messaging.setthreadimage";
        c864640t.A0J = arrayListA0t;
        c864640t.A06 = C0RG.A00;
        if (c864240o != null) {
            c864640t.A0I = ImmutableList.m411of((Object) c864240o);
        }
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
