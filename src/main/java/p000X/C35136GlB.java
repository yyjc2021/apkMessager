package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.GlB, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35136GlB implements InterfaceC36373HPy {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC36374HPz A02;
    public final /* synthetic */ GBF A03;
    public final /* synthetic */ GroupInviteLinkData A04;
    public final /* synthetic */ String A05;

    public C35136GlB(Context context, FbUserSession fbUserSession, InterfaceC36374HPz interfaceC36374HPz, GBF gbf, GroupInviteLinkData groupInviteLinkData, String str) {
        this.A02 = interfaceC36374HPz;
        this.A00 = context;
        this.A04 = groupInviteLinkData;
        this.A03 = gbf;
        this.A01 = fbUserSession;
        this.A05 = str;
    }

    @Override // p000X.InterfaceC36373HPy
    public void Bky(int i) {
        InterfaceC36374HPz interfaceC36374HPz = this.A02;
        interfaceC36374HPz.DAA();
        interfaceC36374HPz.DAW(C18N.A0t(this.A00, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    @Override // p000X.InterfaceC36373HPy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bl0(ThreadKey threadKey) {
        FKV fkv;
        FLX flx = this.A04.A04;
        if (flx == FLX.A05) {
            C118315hS c118315hS = (C118315hS) C273418w.A0D(this.A03.A00);
            FbUserSession fbUserSession = this.A01;
            Long lA12 = AbstractC165607oQ.A12(threadKey);
            c118315hS.A0E(fbUserSession, EnumC28201Db.A0O, EnumC28021Bz.A1Q, lA12, this.A05);
        }
        InterfaceC36374HPz interfaceC36374HPz = this.A02;
        C141006ie c141006ieA0c = ECG.A0c(threadKey);
        c141006ieA0c.A02(EnumC28021Bz.A1Q);
        if (flx == null) {
            fkv = null;
        } else {
            int iOrdinal = flx.ordinal();
            if (iOrdinal == 5) {
                fkv = FKV.A03;
            } else if (iOrdinal == 6) {
                fkv = FKV.A02;
            }
        }
        c141006ieA0c.A0D = fkv;
        interfaceC36374HPz.DAh(new ThreadViewParams(c141006ieA0c));
        interfaceC36374HPz.DAW(C18N.A0t(this.A00, 2132023321));
    }

    @Override // p000X.InterfaceC36373HPy
    public void DAX(int i) {
        this.A02.DAW(C18N.A0t(this.A00, i));
    }
}
