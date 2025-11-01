package p000X;

import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29724DxH extends C0RQ implements Function1 {
    public final /* synthetic */ String $albumName;
    public final /* synthetic */ MediaResourceList $attachments;
    public final /* synthetic */ long $entryPoint = 0;
    public final /* synthetic */ Function0 $onAlbumCreatedCallback;
    public final /* synthetic */ C27359CtN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29724DxH(MediaResourceList mediaResourceList, C27359CtN c27359CtN, String str, Function0 function0) {
        super(1);
        this.$attachments = mediaResourceList;
        this.this$0 = c27359CtN;
        this.$albumName = str;
        this.$onAlbumCreatedCallback = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        long jA07 = AnonymousClass001.A07(obj);
        List listA04 = RepositoryHelperKt.A04(this.$attachments, (C183888l0) C273418w.A0D(this.this$0.A05), null);
        C27359CtN.A00(this.this$0, this.$albumName, listA04, this.$onAlbumCreatedCallback, jA07, this.$entryPoint);
        return C0Es.A00;
    }
}
