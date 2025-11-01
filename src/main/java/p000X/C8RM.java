package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.dominantspeaker.gen.DominantSpeakerModel;
import com.facebook.rsys.state.gen.State;

/* renamed from: X.8RM */
/* loaded from: classes5.dex */
public final class C8RM implements InterfaceC22105Afn {
    public String A00;

    @Override // p000X.InterfaceC22105Afn
    public void BQY(FbUserSession fbUserSession, InterfaceC22266Aim interfaceC22266Aim, AbstractC186988qx abstractC186988qx, C8BY c8by) {
        String str;
        C24750yX.A0G(abstractC186988qx, 1);
        C24750yX.A0G(c8by, 2);
        if (interfaceC22266Aim != null) {
            InterfaceC881448s interfaceC881448s = State.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            Object objA05 = abstractC186988qx.A05(interfaceC881448s);
            if (objA05 == null) {
                throw AnonymousClass001.A0O();
            }
            if (((State) objA05).callState != 2) {
                str = null;
            } else {
                InterfaceC881448s interfaceC881448s2 = DominantSpeakerModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s2);
                DominantSpeakerModel dominantSpeakerModel = (DominantSpeakerModel) abstractC186988qx.A05(interfaceC881448s2);
                if (dominantSpeakerModel == null) {
                    return;
                }
                str = dominantSpeakerModel.dominantSpeakerUserId;
                if (C24750yX.areEqual(str, this.A00)) {
                    return;
                }
                C24750yX.A0F(str);
                C24750yX.A0G(str, 1);
                c8by.A1c.incrementAndGet();
                C8BY.A0Q(c8by, new RunnableC21591ASp(c8by, str));
            }
            this.A00 = str;
        }
    }

    @Override // p000X.InterfaceC22105Afn
    public void Bnk() {
        this.A00 = null;
    }
}
