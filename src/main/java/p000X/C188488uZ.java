package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.orca.mca.MailboxOrcaJNI;

/* renamed from: X.8uZ */
/* loaded from: classes5.dex */
public final class C188488uZ implements MailboxCallback {

    /* renamed from: $t */
    public final int f567$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C188488uZ(C1070751e c1070751e, C5OS c5os, C37771kB c37771kB, int i, int i2, int i3) {
        this.f567$t = i3;
        this.A02 = c37771kB;
        this.A01 = i;
        this.A00 = i2;
        this.A04 = c5os;
        this.A03 = c1070751e;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.f567$t;
        AbstractC1070851f.A06(this.A01);
        MailboxOrcaJNI.dispatchVIOO(i != 0 ? 8 : 6, this.A00, obj, ((AbstractC89134Dp) this.A04).A00);
        ((MailboxObservableImpl) this.A03).setResult(null);
    }
}
