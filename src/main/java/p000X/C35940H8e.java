package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.H8e, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35940H8e implements C4LW {

    /* renamed from: $t */
    public final int f2044$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C35940H8e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f2044$t = i;
        this.A00 = obj3;
        this.A03 = obj4;
        this.A04 = obj5;
        this.A02 = obj;
        this.A01 = obj2;
        this.A05 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2044$t) {
            case 0:
                ChatHeadService chatHeadService = (ChatHeadService) this.A00;
                ChatHeadService.A0K((Intent) this.A02, (FbUserSession) this.A01, chatHeadService, this.A05);
                chatHeadService.A09 = false;
                break;
            case 1:
                C273418w.A0G(((C40829JUg) this.A04).A05);
                ((Function1) this.A00).invoke(this.A01);
                break;
            default:
                C18960nH.A0G(C34666GdK.__redex_internal_original_name, "Business inbox ban action graphql mutation failed.");
                C34666GdK c34666GdK = (C34666GdK) this.A00;
                c34666GdK.A06.A02("Business inbox ban action graphql mutation failed.");
                User userA00 = ((C8NI) ((C0M4) this.A02).get()).A00(((User) this.A04).A0n);
                if (userA00 != null && this.A05.equals("BAN") == userA00.A1u) {
                    c34666GdK.A01((FbUserSession) this.A01, (ThreadSummary) this.A03, userA00);
                    ECH.A1T(ECF.A10(c34666GdK.A03), 2132023214);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00de  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        GLO glo;
        String str;
        String str2;
        switch (this.f2044$t) {
            case 0:
                C7JK c7jk = (C7JK) obj;
                if (c7jk != null && "AdvancedCrypto".equals(c7jk.A01)) {
                    ChatHeadService chatHeadService = (ChatHeadService) this.A00;
                    ImmutableSet immutableSet = ChatHeadService.A0x;
                    if (chatHeadService.A02 != null) {
                        chatHeadService.A0a.get();
                        if (!C18N.A1X(C1CO.A05(chatHeadService.A02), 72343677515344009L)) {
                            ThreadSummary threadSummaryA07 = ((C5Q4) this.A03).A07(ImmutableSet.A03(this.A04, chatHeadService.A0b.get()));
                            if (threadSummaryA07 != null) {
                                ChatHeadService.A0J((Intent) this.A02, (FbUserSession) this.A01, chatHeadService, threadSummaryA07.A0i);
                                break;
                            }
                        } else {
                            C1E6.A0D(EDM.A00(this, 12), ((C5Q4) this.A03).A08(ImmutableSet.A03(this.A04, chatHeadService.A0b.get()), null));
                        }
                    }
                }
                ChatHeadService chatHeadService2 = (ChatHeadService) this.A00;
                ChatHeadService.A0K((Intent) this.A02, (FbUserSession) this.A01, chatHeadService2, this.A05);
                chatHeadService2.A09 = false;
                break;
            case 1:
                ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey == null || !threadKey.A12()) {
                    glo = (GLO) C273418w.A0D(((C40829JUg) this.A04).A05);
                    str = this.A05;
                    str2 = ((UserKey) this.A03).f3830id;
                    C24750yX.A0C(str2);
                    threadKey = (ThreadKey) this.A01;
                } else {
                    glo = (GLO) C273418w.A0D(((C40829JUg) this.A04).A05);
                    str = this.A05;
                    str2 = ((UserKey) this.A03).f3830id;
                    C24750yX.A0C(str2);
                }
                String strValueOf = String.valueOf(threadKey.A0w());
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(glo.A00), "qr_code_thread_id_retrieval_success");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("qr_unique_id", str);
                    c62112rgA0A.A6X("target_user_id", C18O.A0c(str2));
                    AbstractC165617oR.A13(c62112rgA0A, strValueOf);
                }
                AbstractC22352AkD.A1V(this.A00, threadKey);
                break;
            default:
                ((C34666GdK) this.A00).A06.A01();
                break;
        }
    }
}
