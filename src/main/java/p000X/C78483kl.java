package p000X;

import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.presence.api.model.NotePrompt;

/* renamed from: X.3kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78483kl extends C48U {
    public RankingLoggingItem A00;
    public NotePrompt A01;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A10;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "NOTE_PROMPT_ITEM";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        return (interfaceC877646s instanceof C78483kl) && this.A01.A03 == ((C78483kl) interfaceC877646s).A01.A03;
    }
}
