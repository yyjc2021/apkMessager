package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29744Dxd extends C0RQ implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $entryPoint;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ Function0 $launchSharedAlbumBottomSheet;
    public final /* synthetic */ Function0 $onAlbumCreatedCallback;
    public final /* synthetic */ Function0 $onVideoSizeExceeded;
    public final /* synthetic */ Parcelable $parcelable;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ C27647CzI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29744Dxd(Context context, Parcelable parcelable, FbUserSession fbUserSession, ThreadKey threadKey, C27647CzI c27647CzI, String str, Function0 function0, Function0 function02, Function0 function03) {
        super(1);
        this.$context = context;
        this.this$0 = c27647CzI;
        this.$launchSharedAlbumBottomSheet = function0;
        this.$parcelable = parcelable;
        this.$fbUserSession = fbUserSession;
        this.$threadKey = threadKey;
        this.$entryPoint = str;
        this.$onAlbumCreatedCallback = function02;
        this.$onVideoSizeExceeded = function03;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iA01 = AnonymousClass001.A01(obj);
        Context context = this.$context;
        String strA0z = ((User) C273418w.A0D(this.this$0.A06)).A0a.firstName;
        if (strA0z == null) {
            strA0z = AbstractC22353AkE.A0z((User) C273418w.A0D(this.this$0.A06));
        }
        String strA14 = AbstractC165627oS.A14(context, strA0z, 2132021113);
        if (iA01 > 0) {
            this.$launchSharedAlbumBottomSheet.invoke();
        } else {
            boolean z = this.$parcelable instanceof MediaResourceList;
            C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(this.this$0.A01);
            FbUserSession fbUserSession = this.$fbUserSession;
            ThreadKey threadKey = this.$threadKey;
            String str = this.$entryPoint;
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0H(threadKey, 1, str);
            C22470AmA.A01(EnumC26024CNy.BOTTOM_SHEET_CREATE, EnumC26018CNs.valueOf(str), threadKey, c22470AmAA0Y, "click", "button_create");
            C27647CzI c27647CzI = this.this$0;
            FbUserSession fbUserSession2 = this.$fbUserSession;
            ThreadKey threadKey2 = this.$threadKey;
            if (z) {
                c27647CzI.A03(fbUserSession2, threadKey2, (MediaResourceList) this.$parcelable, strA14, this.$onAlbumCreatedCallback, this.$onVideoSizeExceeded);
            } else {
                c27647CzI.A02(this.$parcelable, fbUserSession2, threadKey2, strA14, this.$onAlbumCreatedCallback);
            }
        }
        return C0Es.A00;
    }
}
