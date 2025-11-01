package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.memu.intent.MemuOnboardingIntentHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.84F, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84F implements InterfaceC22350AkB {
    public static final Set A06;
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C4H5 A03;
    public final C0K4 A04;
    public final ThreadKey A05;

    static {
        Set setSingleton = Collections.singleton("xma_memu_onboarding");
        C24750yX.A0C(setSingleton);
        A06 = setSingleton;
    }

    public C84F(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C4H5 c4h5) {
        C18Q.A0J(1, context, fbUserSession, threadKey, c4h5);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A05 = threadKey;
        this.A03 = c4h5;
        this.A04 = AnonymousClass016.A00(C0RG.A0C, new C29683Dwc(this, 42));
        this.A02 = C273518x.A00(67779);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    @Override // p000X.InterfaceC22350AkB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        boolean z;
        C23061AwO c23061AwOA0b;
        int i;
        C24750yX.A0G(view, 0);
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        if (!A06.contains(c130906Du.A06)) {
            return false;
        }
        Context context = this.A00;
        boolean zA00 = AbstractC31971Xk.A00(context);
        ThreadKey threadKey = this.A05;
        boolean zA0Z = ThreadKey.A0Z(threadKey);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36321052375401613L);
        if (!zA0Z) {
            z = zA1X;
        }
        boolean zA0L = ((C45401z8) C273418w.A0D(this.A02)).A0L();
        if (!zA0L && z && zA00) {
            AbstractC10200Or.A0A(context, MemuOnboardingIntentHandler.A00);
            return true;
        }
        if (zA0L) {
            if (z) {
                c23061AwOA0b = AbstractC165637oT.A0b(context);
                c23061AwOA0b.A0M(2132025602);
                i = 2132025601;
            }
            c23061AwOA0b.A05(i);
            c23061AwOA0b.A0A(null);
            c23061AwOA0b.A0K(false);
            c23061AwOA0b.A03();
            return true;
        }
        if (z) {
            String strA0i = C18P.A0i();
            AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A04.getValue();
            EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
            Integer num = C0RG.A01;
            String str = zA0Z ? "AI_BOT" : threadKey.A1F() ? "ONE_TO_ONE" : threadKey.A1C() ? "GROUP" : null;
            BotResponseMetadata botResponseMetadata = (BotResponseMetadata) c113955Wf.B09(C1299469t.A00);
            AbstractC42014Jtp.A05(context, anonymousClass473, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, C17700kr.A00, null, false, false, false, false, true, true), new C21477AOf(this, c113955Wf, zA0Z));
            return true;
        }
        c23061AwOA0b = AbstractC165637oT.A0b(context);
        c23061AwOA0b.A0M(2132025604);
        i = 2132025603;
        c23061AwOA0b.A05(i);
        c23061AwOA0b.A0A(null);
        c23061AwOA0b.A0K(false);
        c23061AwOA0b.A03();
        return true;
    }
}
