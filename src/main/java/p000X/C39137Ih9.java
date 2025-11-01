package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Ih9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39137Ih9 extends AbstractC1521779z {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C45441zC A01;
    public final /* synthetic */ PlayerOrigin A02;
    public final /* synthetic */ C131276Fw A03;
    public final /* synthetic */ C6J9 A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ AtomicBoolean A06;
    public final /* synthetic */ AtomicBoolean A07;
    public final /* synthetic */ AtomicReference A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39137Ih9(FbUserSession fbUserSession, C45441zC c45441zC, PlayerOrigin playerOrigin, C131276Fw c131276Fw, C6J9 c6j9, String str, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicReference atomicReference) {
        super(false);
        this.A06 = atomicBoolean;
        this.A08 = atomicReference;
        this.A01 = c45441zC;
        this.A04 = c6j9;
        this.A07 = atomicBoolean2;
        this.A00 = fbUserSession;
        this.A03 = c131276Fw;
        this.A05 = str;
        this.A02 = playerOrigin;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C9VY.class;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        C45441zC c45441zC;
        Object objA02;
        this.A06.set(true);
        AtomicReference atomicReference = this.A08;
        if (atomicReference == null || (c45441zC = this.A01) == null) {
            return;
        }
        C6J9 c6j9 = this.A04;
        if (C18N.A1X(C1CO.A08(), 36312995035224424L) || ((C18N.A1X(C1CO.A08(), 36312995035289961L) && (c6j9 == null || (objA02 = c6j9.A02("CoverImageParamsKey")) == null || ((objA02 instanceof C2CD) && ((C2CD) objA02).A05 == null))) || C6IX.A08 == atomicReference.get())) {
            AbstractC22354AkF.A1M(c45441zC, 0.0f);
            this.A07.set(false);
            C38686IVb.A05(this.A02, this.A03, this.A05, false);
        }
    }

    public C39137Ih9() {
        super(false);
    }
}
