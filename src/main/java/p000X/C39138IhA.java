package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.IhA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39138IhA extends AbstractC1521779z {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C45441zC A01;
    public final /* synthetic */ C115585c8 A02;
    public final /* synthetic */ PlayerOrigin A03;
    public final /* synthetic */ C131276Fw A04;
    public final /* synthetic */ AnonymousClass899 A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ AtomicBoolean A07;
    public final /* synthetic */ AtomicBoolean A08;
    public final /* synthetic */ AtomicReference A09;
    public final /* synthetic */ boolean A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39138IhA(FbUserSession fbUserSession, C45441zC c45441zC, C115585c8 c115585c8, PlayerOrigin playerOrigin, C131276Fw c131276Fw, AnonymousClass899 anonymousClass899, String str, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicReference atomicReference, boolean z) {
        super(false);
        this.A06 = str;
        this.A09 = atomicReference;
        this.A08 = atomicBoolean;
        this.A02 = c115585c8;
        this.A05 = anonymousClass899;
        this.A00 = fbUserSession;
        this.A03 = playerOrigin;
        this.A01 = c45441zC;
        this.A07 = atomicBoolean2;
        this.A04 = c131276Fw;
        this.A0A = z;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C6IN.class;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    @Override // p000X.HVH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        String str;
        boolean zA1V;
        AnonymousClass899 anonymousClass899;
        C167327sI c167327sIA05;
        C6IN c6in = (C6IN) interfaceC21871Abq;
        C24750yX.A0G(c6in, 0);
        C6IX c6ix = c6in.A01;
        if (c6ix == null || (str = c6in.A02) == null) {
            return;
        }
        String str2 = this.A06;
        if (str.equals(str2)) {
            this.A09.set(c6ix);
            boolean z = this.A08.get();
            C115585c8 c115585c8 = this.A02;
            if (c115585c8.A3e) {
                zA1V = c115585c8.A3d;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 2342154634164178429L);
                c115585c8.A3d = zA1V;
                c115585c8.A3e = true;
            }
            if (zA1V && (anonymousClass899 = this.A05) != null) {
                PlayerOrigin playerOrigin = this.A03;
                boolean zA1V2 = false;
                if (anonymousClass899.A01.get() && str2 != null && playerOrigin != null && (c167327sIA05 = anonymousClass899.A05(playerOrigin, str2)) != null) {
                    zA1V2 = c167327sIA05.A1V();
                }
                z |= zA1V2;
            }
            if (C6IX.A08 == c6ix && z) {
                AbstractC22354AkF.A1M(this.A01, 0.0f);
                this.A07.set(false);
                C38686IVb.A05(this.A03, this.A04, str2, false);
                return;
            }
            if (C6IX.A07 == c6ix) {
                AbstractC22354AkF.A1M(this.A01, 1.0f);
                this.A07.set(true);
            } else if (C6IX.A06 != c6ix) {
                return;
            } else {
                if (!this.A0A) {
                }
            }
            C38686IVb.A05(this.A03, this.A04, str2, true);
        }
    }

    public C39138IhA() {
        super(false);
    }
}
