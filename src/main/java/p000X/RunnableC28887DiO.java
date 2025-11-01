package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DiO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28887DiO implements Runnable {
    public static final String __redex_internal_original_name = "SharedAlbumAddToAlbumRepository$addToAlbumWithExistingAttachment$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C27358CtM A02;
    public final /* synthetic */ Map A03;
    public final /* synthetic */ Function0 A04;

    public RunnableC28887DiO(C27358CtM c27358CtM, Map map, Function0 function0, long j, long j2) {
        this.A02 = c27358CtM;
        this.A01 = j;
        this.A00 = j2;
        this.A03 = map;
        this.A04 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A02.A03);
        long j = this.A01;
        long j2 = this.A00;
        Map map = this.A03;
        C22388Ako c22388AkoA00 = C22388Ako.A00(this.A04, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
        if (interfaceExecutorC879147rARm.CtE(new C59116TiT(7, j2, j, mailboxFutureImplA06, mailboxFeatureA0Z, map))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
