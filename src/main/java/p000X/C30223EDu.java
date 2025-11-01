package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.EDu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30223EDu implements EBY {
    public static final String __redex_internal_original_name = "ContactsTabMergedLoaderCoordinatorV2";
    public EDU A00;
    public final C273418w A01 = C273518x.A00(98437);
    public final InterfaceC36340HOp A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C30222EDt A05;
    public final C30224EDv A06;

    public C30223EDu(Context context, FbUserSession fbUserSession, InterfaceC36340HOp interfaceC36340HOp) {
        this.A02 = interfaceC36340HOp;
        this.A03 = context;
        this.A04 = fbUserSession;
        AbstractC272018e.A05(164141);
        this.A05 = new C30222EDt(context, fbUserSession, new C30221EDs(this));
        AbstractC272018e.A05(164142);
        this.A06 = new C30224EDv(context, fbUserSession, new C30225EDw(this));
        this.A00 = new EDU(new EDV());
    }

    @Override // p000X.EBY
    public void Bym() {
        if (((C51432Pj) C273418w.A0D(this.A01)).A00()) {
            this.A06.Bym();
        }
    }

    @Override // p000X.EBY
    public void init() {
        this.A05.init();
        ((C51432Pj) C273418w.A0D(this.A01)).A00();
    }

    @Override // p000X.EBY
    public void start() {
        this.A05.start();
        if (((C51432Pj) C273418w.A0D(this.A01)).A00()) {
            this.A06.start();
        }
    }

    @Override // p000X.EBY
    public void stop() {
        this.A05.stop();
        if (((C51432Pj) C273418w.A0D(this.A01)).A00()) {
            this.A06.stop();
        }
    }
}
