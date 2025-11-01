package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* loaded from: classes6.dex */
public final class BSZ extends C0JW {

    /* renamed from: $t */
    public final int f1079$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    public BSZ(Context context, Bundle bundle, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata, C143526nJ c143526nJ, InterfaceC875945w interfaceC875945w, MailboxThreadSourceKey mailboxThreadSourceKey, InterfaceC90084Ig interfaceC90084Ig) {
        this.f1079$t = 0;
        this.A02 = context;
        this.A07 = lifecycleOwner;
        this.A03 = mailboxThreadSourceKey;
        this.A05 = fbUserSession;
        this.A00 = threadViewAiBotParamsMetadata;
        this.A01 = c143526nJ;
        this.A04 = interfaceC875945w;
        this.A06 = interfaceC90084Ig;
        this.A08 = bundle;
    }

    public boolean equals(Object obj) {
        if (this.f1079$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BSZ)) {
            return false;
        }
        BSZ bsz = (BSZ) obj;
        return bsz.f1079$t == 0 && C24750yX.areEqual(this.A02, bsz.A02) && C24750yX.areEqual(this.A07, bsz.A07) && C24750yX.areEqual(this.A03, bsz.A03) && C24750yX.areEqual(this.A05, bsz.A05) && C24750yX.areEqual(this.A00, bsz.A00) && C24750yX.areEqual(this.A01, bsz.A01) && C24750yX.areEqual(this.A04, bsz.A04) && C24750yX.areEqual(this.A06, bsz.A06) && C24750yX.areEqual(this.A08, bsz.A08);
    }

    public int hashCode() {
        if (this.f1079$t != 0) {
            return super.hashCode();
        }
        return AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A07, C18N.A06(this.A02)))))))) + AnonymousClass001.A00(this.A08);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BSZ(BSh bSh, P1K p1k, C23929BRg c23929BRg, C23930BRh c23930BRh, BSP bsp, C23887BPo c23887BPo, C23911BQo c23911BQo, C23913BQq c23913BQq, int i) {
        this(bSh, p1k, c23929BRg, c23930BRh, bsp, (i & 256) != 0 ? null : c23887BPo, c23911BQo, c23913BQq);
        this.f1079$t = 1;
    }

    public BSZ(BSh bSh, P1K p1k, C23929BRg c23929BRg, C23930BRh c23930BRh, BSP bsp, C23887BPo c23887BPo, C23911BQo c23911BQo, C23913BQq c23913BQq) {
        this.f1079$t = 1;
        this.A01 = bSh;
        this.A06 = c23911BQo;
        this.A07 = c23913BQq;
        this.A03 = bsp;
        this.A00 = c23930BRh;
        this.A04 = c23929BRg;
        this.A02 = p1k;
        this.A08 = null;
        this.A05 = c23887BPo;
    }
}
