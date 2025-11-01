package p000X;

import com.google.common.collect.ImmutableList;
import org.apache.http.HttpException;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhA */
/* loaded from: classes7.dex */
public final class C34895GhA implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "StartStreamUploadMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C32668FUt c32668FUt = (C32668FUt) obj;
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "start_stream_upload");
        c864640t.A0F = AbstractC10760Rg.A0k("messenger_videos/", c32668FUt.A01, "/?phase=start");
        c864640t.A0Y = true;
        c864640t.A0J = ECF.A14(ImmutableList.builder(), new BasicNameValuePair("video_type", AbstractC30402ELl.A00(c32668FUt.A00).apiStringValue));
        c864640t.A06 = C0RG.A01;
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws HttpException {
        c867842a.A03();
        if (c867842a.A00 == 200) {
            return AbstractC93754aD.A0r(c867842a.A01(), AbstractC76793hO.A00(222));
        }
        throw new HttpException(AbstractC93744aC.A0u("Video segment transcode upload failed. ", c867842a));
    }
}
