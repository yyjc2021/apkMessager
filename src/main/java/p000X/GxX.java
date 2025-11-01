package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class GxX implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C52742Wq A02;
    public final /* synthetic */ DAS A03;
    public final /* synthetic */ Long A04;
    public final /* synthetic */ Function0 A05;
    public final /* synthetic */ Function0 A06;
    public final /* synthetic */ Function0 A07;

    public GxX(FbUserSession fbUserSession, C52742Wq c52742Wq, DAS das, Long l, Function0 function0, Function0 function02, Function0 function03, long j) {
        this.A03 = das;
        this.A01 = fbUserSession;
        this.A07 = function0;
        this.A04 = l;
        this.A05 = function02;
        this.A02 = c52742Wq;
        this.A00 = j;
        this.A06 = function03;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Function0 function0;
        if (((C5RU) obj).A00 == 0) {
            DAS.A00(this.A03).A03("fetch_join_flow_data_with_community_id_succeed");
            this.A07.invoke();
            return;
        }
        Long l = this.A04;
        if (l != null && (function0 = this.A05) != null) {
            C52742Wq c52742Wq = this.A02;
            long j = this.A00;
            c52742Wq.A0C(new GxS(0, j, this.A01, this.A06, function0, l, this.A03), j, 0L);
        } else {
            DAS das = this.A03;
            DAS.A00(das).A02(Long.valueOf(this.A00), l, "failed_to_fetch_community_join_info");
            Function0 function02 = this.A06;
            if (function02 != null) {
                function02.invoke();
            }
            AbstractC22358AkJ.A12(das.A00, das.A0J, 2132023306);
        }
    }
}
