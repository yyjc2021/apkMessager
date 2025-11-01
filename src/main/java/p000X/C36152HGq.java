package p000X;

import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.PolymorphicSerializer;
import redex.C$StoreFenceHelper;

/* renamed from: X.HGq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36152HGq implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f2069$t;
    public final Object A00;

    public C36152HGq(Object obj, int i) {
        this.f2069$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f2069$t) {
            case 0:
                C34491e2.A08((C34491e2) this.A00);
                break;
            case 1:
                EGJ.A0n(((C30316EHw) this.A00).A00);
                break;
            case 2:
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                ((AuthLockChatState) c30607EVz.A0o.get()).A01.set(false);
                C30607EVz.A0K(c30607EVz, C0RG.A00);
                return null;
            case 3:
                C30607EVz c30607EVz2 = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                G8I g8i = c30607EVz2.A0L;
                if (g8i != null) {
                    g8i.A00.finish();
                    break;
                }
                break;
            default:
                PolymorphicSerializer polymorphicSerializer = (PolymorphicSerializer) this.A00;
                C51139Okn c51139OknA01 = AbstractC51136Okk.A01("kotlinx.serialization.Polymorphic", new C36153HGr(polymorphicSerializer, 9), C36258HLi.A00);
                InterfaceC09800Mt interfaceC09800Mt = polymorphicSerializer.A01;
                C24750yX.A0G(interfaceC09800Mt, 1);
                C55095RaC c55095RaC = new C55095RaC();
                c55095RaC.A02 = c51139OknA01;
                c55095RaC.A01 = interfaceC09800Mt;
                c55095RaC.A00 = AbstractC10760Rg.A0c(c51139OknA01.BD6(), AbstractC069208n.A01(((C08O) interfaceC09800Mt).A00), '<', '>');
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c55095RaC;
        }
        return C0Es.A00;
    }
}
