package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* renamed from: X.8XT */
/* loaded from: classes5.dex */
public final class C8XT implements InterfaceC21995Ads, CallerContextable {
    public static final CallerContext A04 = CallerContext.A0A(C8XT.class, "photo_thread_view", "photo_thread_view");
    public static final String __redex_internal_original_name = "PipelineWrapperImageRequestFactory";
    public final C8XU A03 = (C8XU) C272118f.A01(66529);
    public final C183388k3 A00 = (C183388k3) C272118f.A01(66543);
    public final C0M4 A02 = new C271818c(16437);
    public final InterfaceC12750aj A01 = new C187298rX(this, 35);

    @Override // p000X.InterfaceC21995Ads
    public ListenableFuture B5T(FbUserSession fbUserSession, ImageAttachmentData imageAttachmentData, C177838Xe c177838Xe) {
        return C2AA.A02(new Function(fbUserSession, imageAttachmentData, this) { // from class: X.8Xg
            public final FbUserSession A00;
            public final ImageAttachmentData A01;
            public final /* synthetic */ C8XT A02;

            public C177858Xg(FbUserSession fbUserSession2, ImageAttachmentData imageAttachmentData2, C8XT this) {
                this.A02 = this;
                this.A00 = fbUserSession2;
                this.A01 = imageAttachmentData2;
            }

            @Override // com.google.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                C177848Xf c177848Xf = (C177848Xf) obj;
                C2CD[] c2cdArr = c177848Xf.A01;
                ArrayList arrayList = new ArrayList(c2cdArr.length);
                ImageAttachmentData imageAttachmentData2 = this.A01;
                String str = imageAttachmentData2.A0C;
                if (str != null) {
                    C8XT c8xt = this.A02;
                    CallerContext callerContext = C8XT.A04;
                    File fileA07 = ((C8k5) c8xt.A01.get()).A07(C0RG.A00, str);
                    if (fileA07 != null) {
                        arrayList.add(C2CD.A00(Uri.fromFile(fileA07)));
                    }
                }
                String str2 = imageAttachmentData2.A07 == C8VT.WEBP ? "image/webp" : "image/gif";
                for (C2CD c2cd : c2cdArr) {
                    arrayList.add(this.A02.A00.A02(this.A00, C8XT.A04, c2cd, str, str2));
                }
                return new C177848Xf(this.A02.A00.A02(this.A00, C8XT.A04, c177848Xf.A00, str, str2), (C2CD[]) arrayList.toArray(new C2CD[arrayList.size()]));
            }
        }, this.A03.B5T(fbUserSession2, imageAttachmentData2, c177838Xe), (Executor) this.A02.get());
    }
}
