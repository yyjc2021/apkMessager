package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Djg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28962Djg implements InterfaceC17470kT {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ B6D A03;
    public final /* synthetic */ MigColorScheme A04;
    public final /* synthetic */ C168337u4 A05;

    public C28962Djg(FbUserSession fbUserSession, C41681s6 c41681s6, ThreadKey threadKey, B6D b6d, MigColorScheme migColorScheme, C168337u4 c168337u4) {
        this.A03 = b6d;
        this.A01 = c41681s6;
        this.A02 = threadKey;
        this.A00 = fbUserSession;
        this.A04 = migColorScheme;
        this.A05 = c168337u4;
    }

    @Override // p000X.InterfaceC17470kT
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        BTS bts = (BTS) obj;
        B6D b6d = this.A03;
        C41681s6 c41681s6 = this.A01;
        ThreadKey threadKey = this.A02;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        List list = (List) bts.A00;
        B6D.A01(fbUserSession, c41681s6, threadKey, b6d, migColorScheme, this.A05, (Integer) bts.A01, list);
        return C0Es.A00;
    }
}
