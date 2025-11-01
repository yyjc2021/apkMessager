package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Function;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class H76 implements Function {
    public final /* synthetic */ C117455fa A00;
    public final /* synthetic */ MediaResource A01;
    public final /* synthetic */ String A02;

    public H76(C117455fa c117455fa, MediaResource mediaResource, String str) {
        this.A00 = c117455fa;
        this.A01 = mediaResource;
        this.A02 = str;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        OperationResult operationResultA0B = ECH.A0B(obj);
        MediaResource mediaResource = (MediaResource) operationResultA0B.A0A();
        C117455fa c117455fa = this.A00;
        if (mediaResource == null) {
            C117455fa.A02(c117455fa).A02(operationResultA0B.errorDescription, this.A01.A10);
            String str = this.A02;
            if (str != null) {
                C117455fa.A00(c117455fa).A06(str, null, 4, 1108);
                return null;
            }
        } else {
            C117255fF c117255fF = (C117255fF) C273418w.A0D(c117455fa.A08);
            MediaResource mediaResource2 = this.A01;
            c117255fF.A01(mediaResource2, mediaResource);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(String.valueOf(mediaResource2.A04));
            arrayListA0t.add(String.valueOf(mediaResource2.A00));
            arrayListA0t.add(String.valueOf(mediaResource.A04));
            arrayListA0t.add(String.valueOf(mediaResource.A00));
            arrayListA0t.add(String.valueOf(mediaResource2.A08));
            arrayListA0t.add(String.valueOf(mediaResource2.A07));
            C117455fa.A02(c117455fa).A00(mediaResource2.A10);
            if (this.A02 != null) {
                C117455fa.A00(c117455fa);
                return null;
            }
        }
        return null;
    }
}
