package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DiQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28889DiQ implements Runnable {
    public static final String __redex_internal_original_name = "SharedAlbumCreateRepository$optimisticCreateSharedAlbum$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C27359CtN A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Map A03;
    public final /* synthetic */ Function1 A04;

    public RunnableC28889DiQ(C27359CtN c27359CtN, String str, Map map, Function1 function1, long j) {
        this.A01 = c27359CtN;
        this.A00 = j;
        this.A02 = str;
        this.A03 = map;
        this.A04 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A01.A03);
        long j = this.A00;
        String str = this.A02;
        Map map = this.A03;
        C56244Ryt c56244Ryt = new C56244Ryt(this.A04, 19);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c56244Ryt);
        if (interfaceExecutorC879147rARm.CtE(new C59117TiU(mailboxFeatureA0Z, mailboxFutureImplA06, map, str, 4, j))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
