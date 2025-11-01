package p000X;

import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29060DmT extends C0NU implements C08R {

    /* renamed from: $t */
    public final int f1480$t;
    public Object A00;
    public Object A01;
    public boolean A02;
    public boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29060DmT(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(5, interfaceC09350Kg);
        this.f1480$t = i;
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = this.f1480$t;
        boolean zA1U = AnonymousClass001.A1U(obj3);
        boolean zA1U2 = AnonymousClass001.A1U(obj4);
        C29060DmT c29060DmT = new C29060DmT(AbstractC22358AkJ.A1Z(i) ? 1 : 0, (InterfaceC09350Kg) obj5);
        c29060DmT.A00 = obj;
        c29060DmT.A01 = obj2;
        c29060DmT.A02 = zA1U;
        c29060DmT.A03 = zA1U2;
        return c29060DmT.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AX.A01(obj);
        C4CT c4ct = (C4CT) this.A00;
        MetaAiVoiceState metaAiVoiceState = (MetaAiVoiceState) this.A01;
        boolean z = this.A02;
        boolean z2 = this.A03;
        C24750yX.A0G(c4ct, 1);
        CZ8 cz8 = new CZ8();
        cz8.A00 = c4ct;
        cz8.A01 = metaAiVoiceState;
        cz8.A03 = z;
        cz8.A02 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cz8;
    }
}
