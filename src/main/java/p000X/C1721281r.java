package p000X;

import com.facebook.msys.mci.AccountSession;
import com.messenger.magicalmessenger.MagicalMessengerEntityEnrichmentWrapperMCFBridgejniDispatcher;
import kotlin.jvm.functions.Function1;

/* renamed from: X.81r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1721281r extends C0RQ implements Function1 {
    public static final C1721281r A00 = new C1721281r();

    public C1721281r() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        C24750yX.A0G(accountSession, 0);
        MagicalMessengerEntityEnrichmentWrapperMCFBridgejniDispatcher.SetActiveThreadKeyNative(accountSession, 0L);
        return C0Es.A00;
    }
}
