package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;

/* renamed from: X.7qW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166597qW implements InterfaceC30162EAw {
    public final FbUserSession A00;
    public final C34781ei A01;
    public final C45401z8 A02;
    public final Context A03;
    public final ThreadKey A04;
    public final C2J8 A05;

    public C166597qW(Context context, FbUserSession fbUserSession, C34781ei c34781ei, C45401z8 c45401z8, ThreadKey threadKey, C2J8 c2j8) {
        C24750yX.A0G(c34781ei, 3);
        C24750yX.A0G(c45401z8, 5);
        C24750yX.A0G(c2j8, 6);
        this.A00 = fbUserSession;
        this.A04 = threadKey;
        this.A01 = c34781ei;
        this.A03 = context;
        this.A02 = c45401z8;
        this.A05 = c2j8;
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ Float AMW() {
        return null;
    }

    @Override // p000X.InterfaceC30162EAw
    public CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
        AbstractC93754aD.A1K(context, migColorScheme);
        return GQ1.A00.A01(context, migColorScheme, C18O.A0l(C1CO.A03(), context.getString(2132019624), 1225827955981550115L), " ", C0RG.A0N, C18O.A0l(C1CO.A03(), context.getString(2132019623), 1225827955981877796L), C18O.A0l(C1CO.A03(), context.getString(2132019622), 1225827955981943333L));
    }

    @Override // p000X.InterfaceC30162EAw
    public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132019624;
    }

    @Override // p000X.InterfaceC30162EAw
    public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        if (!C34781ei.A0g(this.A00, this.A04)) {
            return false;
        }
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (!C6EI.A09(interfaceC164647mX)) {
            return false;
        }
        C45401z8 c45401z8 = this.A02;
        boolean zA0M = c45401z8.A0M((float) ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73187926351216962L));
        boolean z = C45401z8.A00(c45401z8, "c50_imagine_contextual_mustache_impression_count") < C18N.A08(C1CO.A03(), 72624976397862638L);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72343501421225970L);
        if ((!z || !zA0M) && !zA1X) {
            return false;
        }
        BotResponseMetadata botResponseMetadataA0e = AbstractC165617oR.A0e(interfaceC164647mX);
        EnumC142706lu enumC142706lu = botResponseMetadataA0e != null ? botResponseMetadataA0e.A00 : null;
        return enumC142706lu == EnumC142706lu.MEMU || enumC142706lu == EnumC142706lu.IMAGINE || enumC142706lu == EnumC142706lu.IMAGINE_RESTYLE;
    }

    @Override // p000X.InterfaceC30162EAw
    public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
        C2J8 c2j8 = this.A05;
        ThreadKey threadKey = this.A04;
        Boolean boolValueOf = Boolean.valueOf(threadKey.A15());
        C2J8.A0B(C2ON.A0s, C2J9.A00(threadKey), c2j8, boolValueOf, C18M.A00(1061), C18O.A0g(threadKey), 0, 8);
    }

    @Override // p000X.InterfaceC30162EAw
    public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(fbUserSession, 0);
        this.A02.A0B();
        this.A05.A0k(this.A04);
    }

    @Override // p000X.InterfaceC30162EAw
    public boolean D9B() {
        return false;
    }
}
