package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.Set;

/* loaded from: classes6.dex */
public final class Db9 implements InterfaceC22056Aes {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ C169547w8 A03;
    public final /* synthetic */ InterfaceC164647mX A04;
    public final /* synthetic */ InterfaceC30142EAc A05;
    public final /* synthetic */ C144636p9 A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ Set A08;

    public Db9(FbUserSession fbUserSession, C273418w c273418w, C41681s6 c41681s6, C169547w8 c169547w8, InterfaceC164647mX interfaceC164647mX, InterfaceC30142EAc interfaceC30142EAc, C144636p9 c144636p9, String str, Set set) {
        this.A00 = fbUserSession;
        this.A02 = c41681s6;
        this.A07 = str;
        this.A05 = interfaceC30142EAc;
        this.A08 = set;
        this.A06 = c144636p9;
        this.A03 = c169547w8;
        this.A04 = interfaceC164647mX;
        this.A01 = c273418w;
    }

    @Override // p000X.InterfaceC22056Aes
    public void CNu(Reaction reaction) {
        C24750yX.A0G(reaction, 0);
        C41681s6 c41681s6 = this.A02;
        String str = this.A07;
        InterfaceC30142EAc interfaceC30142EAc = this.A05;
        Set set = this.A08;
        C22521Amz.A07(c41681s6, reaction, interfaceC30142EAc, (CT7) C273418w.A0D(this.A01), this.A06, str, set);
        this.A03.A02(this.A04, "reaction_tray_overreact", reaction.A01, (String) AbstractC12100Xa.A0O(set));
    }
}
