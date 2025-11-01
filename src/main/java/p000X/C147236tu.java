package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import java.util.Map;

/* renamed from: X.6tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147236tu {
    public FbUserSession A02;
    public ThreadKey A03;
    public InterfaceC162987ji A05;
    public EBO A06;
    public InterfaceC22133AgJ A07 = AbstractC147246tv.A00;
    public boolean A09 = false;
    public boolean A0A = false;
    public C113775Vj A04 = null;
    public Map A08 = null;
    public boolean A0B = false;
    public boolean A0C = false;
    public boolean A0D = false;
    public boolean A0E = false;
    public boolean A0F = false;
    public boolean A0G = false;
    public boolean A0H = false;
    public boolean A0I = false;
    public int A00 = 0;
    public int A01 = 13;
    public boolean A0J = false;

    public final C147236tu A00(InterfaceC162987ji interfaceC162987ji) {
        Preconditions.checkNotNull(interfaceC162987ji);
        this.A05 = interfaceC162987ji;
        return this;
    }

    public final void A01() {
        this.A0I = true;
    }

    public final void A02(FbUserSession fbUserSession) {
        Preconditions.checkNotNull(fbUserSession);
        this.A02 = fbUserSession;
    }

    public final void A03(ThreadKey threadKey) {
        if (threadKey != null) {
            this.A03 = threadKey;
        } else {
            Preconditions.checkNotNull(threadKey);
            throw C0RU.createAndThrow();
        }
    }

    public final void A04(EBO ebo) {
        if (ebo != null) {
            this.A06 = ebo;
        } else {
            Preconditions.checkNotNull(ebo);
            throw C0RU.createAndThrow();
        }
    }
}
