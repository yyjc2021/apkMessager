package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnK */
/* loaded from: classes6.dex */
public final class C29111DnK extends C0RQ implements Function0 {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $pageName;
    public final /* synthetic */ Uri $pageProfileImageUri;
    public final /* synthetic */ String $whatsappNumber;
    public final /* synthetic */ WhatsAppNumberSharingTopSheetContainerImplementation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29111DnK(Uri uri, FbUserSession fbUserSession, WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation, String str, String str2) {
        super(0);
        this.this$0 = whatsAppNumberSharingTopSheetContainerImplementation;
        this.$fbUserSession = fbUserSession;
        this.$pageName = str;
        this.$whatsappNumber = str2;
        this.$pageProfileImageUri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation = this.this$0;
        whatsAppNumberSharingTopSheetContainerImplementation.A07 = false;
        whatsAppNumberSharingTopSheetContainerImplementation.A05.BSc(AbstractC93724aA.A00(1711));
        WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation2 = this.this$0;
        WhatsAppNumberSharingTopSheetContainerImplementation.A00(this.$pageProfileImageUri, this.$fbUserSession, whatsAppNumberSharingTopSheetContainerImplementation2, this.$pageName, this.$whatsappNumber);
        return C0Es.A00;
    }
}
