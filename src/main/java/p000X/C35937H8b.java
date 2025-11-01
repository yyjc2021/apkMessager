package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function0;

/* renamed from: X.H8b, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35937H8b implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34231GDt A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Function0 A04;
    public final /* synthetic */ Function0 A05;
    public final /* synthetic */ boolean A06;

    public C35937H8b(FbUserSession fbUserSession, C34231GDt c34231GDt, String str, Function0 function0, Function0 function02, long j, boolean z) {
        this.A06 = z;
        this.A02 = c34231GDt;
        this.A01 = fbUserSession;
        this.A03 = str;
        this.A05 = function0;
        this.A04 = function02;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        if (th instanceof TimeoutException) {
            C18960nH.A0F("MarketplaceCallingService", AbstractC10760Rg.A0X("GetMarketplaceConversationQuery timed out after ", this.A00, " milliseconds"));
        } else {
            C18960nH.A0H("MarketplaceCallingService", "Error calling GetMarketplaceConversationQuery", th);
        }
        this.A04.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        int i;
        Function0 function0;
        boolean z;
        HT4 ht4;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        TreeJNI treeJNIA0L = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : ht4.A0L(1110847732, C31290EkA.class, 1019051281);
        boolean z2 = this.A06;
        if (z2) {
            if (treeJNIA0L != null) {
                i = -37146948;
                z = treeJNIA0L.getBooleanValue(i);
                if (z2) {
                    if (!treeJNIA0L.getBooleanValue(-37146948)) {
                        this.A02.A02(this.A01, true, this.A03);
                    }
                } else if (!treeJNIA0L.getBooleanValue(518184882)) {
                    this.A02.A03(this.A01, true, this.A03);
                }
                if (!z) {
                    function0 = this.A05;
                }
            }
            function0 = this.A04;
        } else {
            if (treeJNIA0L != null) {
                i = 518184882;
                if (treeJNIA0L.getBooleanValue(i)) {
                }
                if (z2) {
                }
                if (!z) {
                }
            }
            function0 = this.A04;
        }
        function0.invoke();
    }
}
