package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.mca.MailboxOrcaJNI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5OS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OS extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ C37771kB A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5OS(InterfaceExecutorC879147r interfaceExecutorC879147r, C37771kB c37771kB) {
        super(interfaceExecutorC879147r);
        this.A00 = c37771kB;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        final C37771kB c37771kB = this.A00;
        L7B l7b = C37771kB.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37771kB.mMailboxApiHandleMetaProvider.ARm(0);
        final C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        final int iA00 = AbstractC1070851f.A00("threadViewDataObserverUnregister", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new MailboxCallback() { // from class: X.5Xh
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                AbstractC1070851f.A06(iA00);
                MailboxOrcaJNI.dispatchVOO(7, obj, ((AbstractC89134Dp) this).A00);
                c1070751e.setResult(null);
            }
        });
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return c1070751e;
    }

    public C1070751e A02(int i) {
        C37771kB c37771kB = this.A00;
        L7B l7b = C37771kB.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37771kB.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("threadViewDataObserverLoadMoreMessages", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C188488uZ(c1070751e, this, c37771kB, iA00, i, 1));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return c1070751e;
    }

    @NeverInline
    public void A03(int i) {
        C37771kB c37771kB = this.A00;
        L7B l7b = C37771kB.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37771kB.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "threadViewDataObserverUpdatePriority");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C188488uZ(c1070751eA07, this, c37771kB, iA03, i, 0), false), iA03);
    }

    public void A04(final String str) {
        final C37771kB c37771kB = this.A00;
        L7B l7b = C37771kB.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37771kB.mMailboxApiHandleMetaProvider.ARm(0);
        final C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        final int iA00 = AbstractC1070851f.A00("threadViewDataObserverSetAnchoredMessageId", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new MailboxCallback() { // from class: X.820
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                AbstractC1070851f.A06(iA00);
                MailboxOrcaJNI.dispatchVOOO(9, obj, ((AbstractC89134Dp) this).A00, str);
                c1070751e.setResult(null);
            }
        });
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }
}
