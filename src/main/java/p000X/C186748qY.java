package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qY */
/* loaded from: classes5.dex */
public final class C186748qY extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f458$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186748qY(int i, Object obj, Object obj2, Object obj3, boolean z) {
        super(0);
        this.f458$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
        this.A03 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d2  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C140626hx c140626hx;
        HRG hrgA00;
        boolean z;
        switch (this.f458$t) {
            case 0:
                if (!this.A03) {
                    final C2JG c2jg = (C2JG) this.A00;
                    Runnable runnable = new Runnable() { // from class: X.5s9
                        public static final String __redex_internal_original_name = "NotesAnimatedEmojiComponent$render$1$onInitialized$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            c2jg.A01();
                        }
                    };
                    ((C1075453g) this.A02).A01(runnable);
                    NotesAnimatedEmoji notesAnimatedEmoji = (NotesAnimatedEmoji) this.A01;
                    if (notesAnimatedEmoji.A00) {
                        runnable.run();
                    } else {
                        notesAnimatedEmoji.A04.add(AbstractC93734aB.A1C(runnable));
                    }
                }
                return new C2JO(new C29681Dwa(this.A02, 44));
            case 1:
                if (!this.A03) {
                    return null;
                }
                NotesAnimatedEmoji notesAnimatedEmoji2 = (NotesAnimatedEmoji) this.A00;
                C123705s5 c123705s5 = (C123705s5) this.A02;
                FbUserSession fbUserSession = c123705s5.A02;
                String str = c123705s5.A05;
                C2JG c2jg2 = (C2JG) this.A01;
                c2jg2.A03(notesAnimatedEmoji2.A01(fbUserSession, str, new C22663ApP(c2jg2, 1)));
                return null;
            default:
                C46F c46f = (C46F) this.A01;
                if (c46f != null) {
                    c140626hx = (C140626hx) this.A02;
                    if (C18N.A1X(c140626hx.A06(), 36317410238607873L)) {
                        hrgA00 = null;
                    } else {
                        C131646Hq c131646Hq = (C131646Hq) AbstractC272018e.A05(66050);
                        c140626hx = (C140626hx) this.A02;
                        hrgA00 = c131646Hq.A00(c140626hx.Ao4(), c140626hx.BIw());
                    }
                }
                Context contextAZ5 = c140626hx.AZ5();
                HV7 hv7 = new HV7(contextAZ5, new C149296xU(contextAZ5, c140626hx.Ar1()));
                C1727885c c1727885c = new C1727885c(C24750yX.A07(new C149536xs(C188698uu.A00)));
                InterfaceC22070Af6 interfaceC22070Af6 = c140626hx.A07;
                C149256xQ c149256xQ = (C149256xQ) interfaceC22070Af6;
                C188658uq c188658uq = new C188658uq(C18N.A1X(C1CO.A03(), 72340525009474965L) ? (InterfaceC22180Ah9) C273418w.A0D(c149256xQ.A03) : null, c140626hx);
                C53F c53f = C188108ti.A0a;
                ThreadKey threadKeyBIw = c140626hx.BIw();
                boolean zA15 = threadKeyBIw.A15();
                if (!threadKeyBIw.A1L()) {
                    z = threadKeyBIw.A11();
                }
                AnonymousClass713 anonymousClass713 = (AnonymousClass713) c149256xQ.AzV().getValue();
                InterfaceC22181AhA interfaceC22181AhA = (InterfaceC22181AhA) c149256xQ.A0G.getValue();
                boolean zBDt = c140626hx.BDt();
                InterfaceC147926v3 interfaceC147926v3AyX = c140626hx.AyX();
                C62082rd c62082rdAo0 = c140626hx.Ao0();
                InterfaceC22045Aeh interfaceC22045Aeh = (InterfaceC22045Aeh) this.A00;
                boolean z2 = this.A03;
                InterfaceC22349AkA interfaceC22349AkA = (InterfaceC22349AkA) interfaceC22070Af6;
                C24750yX.A0G(interfaceC22349AkA, 0);
                ThreadKey threadKeyBIw2 = interfaceC22349AkA.BIw();
                return new C188108ti(contextAZ5, c62082rdAo0, hrgA00, hv7, threadKeyBIw2.A1J() ? new C207789tZ(threadKeyBIw2, interfaceC22349AkA.Ar1(), AbstractC167417sT.A00(interfaceC22349AkA)) : null, c188658uq, c46f, interfaceC22045Aeh, interfaceC22181AhA, anonymousClass713, c1727885c, interfaceC147926v3AyX, zA15, z, zBDt, z2);
        }
    }
}
