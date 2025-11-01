package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Wo */
/* loaded from: classes4.dex */
public final class C135436Wo {
    public C135446Wp A00 = C135446Wp.A01;
    public C97H A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Context A04;

    public C135436Wo() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = contextA00;
        this.A02 = C27791Ba.A00(contextA00, 66930);
        this.A03 = C27791Ba.A00(contextA00, 66931);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C181488gO A00(FbUserSession fbUserSession, C181488gO c181488gO) {
        Message message;
        String str;
        boolean z;
        C183818kt c183818kt;
        boolean zA0V = C24750yX.A0V(fbUserSession, c181488gO);
        if (((C182098hY) C273418w.A0D(this.A02)).A00(fbUserSession, c181488gO, null) && (str = (message = c181488gO.A03).A1f) != null) {
            boolean zContains = this.A00.A00.contains(str);
            C8YU c8yu = c181488gO.A04;
            C183818kt c183818kt2 = (C183818kt) c8yu.A00(C183818kt.class);
            if (c183818kt2 != null) {
                int i = c183818kt2.A02 != zA0V ? 0 : 1;
                boolean zA1U = AbstractC93754aD.A1U(zContains ? 1 : 0, i);
                MessageRepliedTo messageRepliedTo = message.A0G;
                if (this.A00.A00.contains(messageRepliedTo != null ? messageRepliedTo.A09 : null)) {
                    z = true;
                    c183818kt = (C183818kt) c8yu.A00(C183818kt.class);
                    if (c183818kt == null) {
                        boolean z2 = c183818kt.A01 == zA0V;
                        boolean z3 = z != z2;
                        if (zA1U || z3) {
                            C183818kt c183818kt3 = new C183818kt();
                            c183818kt3.A00 = str;
                            c183818kt3.A02 = zContains;
                            c183818kt3.A01 = z;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return AbstractC93764aE.A0J(c183818kt3, c8yu, c181488gO);
                        }
                    }
                } else {
                    EnumC113175So enumC113175So = messageRepliedTo != null ? messageRepliedTo.A06 : null;
                    z = false;
                    if (enumC113175So == EnumC113175So.A03) {
                    }
                    c183818kt = (C183818kt) c8yu.A00(C183818kt.class);
                    if (c183818kt == null) {
                    }
                }
            }
        }
        return c181488gO;
    }
}
