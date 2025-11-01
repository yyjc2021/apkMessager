package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.55G */
/* loaded from: classes4.dex */
public final class C55G extends C49E {
    public static volatile C6Q4 A0A;
    public int A00;
    public int A01;
    public C2D2 A02;
    public C2CD A03;
    public C55J A04;
    public AtomicReference A05;
    public AtomicReference A06;
    public final FbUserSession A07;
    public final C61612qq A08;
    public final C2DT A09;

    public C55G(FbUserSession fbUserSession, C2DT c2dt, C61612qq c61612qq, Executor executor) {
        super(null, executor);
        this.A05 = new AtomicReference();
        this.A06 = new AtomicReference();
        this.A07 = fbUserSession;
        this.A09 = c2dt;
        this.A08 = c61612qq;
    }

    @Override // p000X.C49E
    public C4AG A05() {
        return this.A09.A09(this.A03, super.A01);
    }

    @Override // p000X.C49E
    public /* bridge */ /* synthetic */ Object A06() {
        ByteBuffer byteBuffer = (ByteBuffer) this.A05.get();
        if (byteBuffer == null) {
            return null;
        }
        AtomicReference atomicReference = this.A06;
        Object obj = atomicReference.get();
        if (obj != null && C1GT.A00(atomicReference, obj, null)) {
            return obj;
        }
        try {
            if (A0A == null) {
                synchronized (C55G.class) {
                    if (A0A == null) {
                        A0A = new C6Q4();
                    }
                }
            }
            return A0A.A00(byteBuffer);
        } catch (Exception e) {
            AbstractC19000nL.A04(C55F.__redex_internal_original_name, "Failed to decode keyframes document", e);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p000X.C49E
    public void A07() {
        C2D2.A04(this.A02);
        this.A04 = null;
    }

    @Override // p000X.C49E
    public /* bridge */ /* synthetic */ boolean A08(Object obj) {
        C2D2 c2d2 = (C2D2) obj;
        this.A02 = c2d2;
        if (c2d2 == null) {
            return false;
        }
        C6QN c6qn = (C6QN) ((C4LQ) c2d2.A09());
        this.A05.set(c6qn.A02);
        this.A06.set(c6qn.A01);
        return true;
    }
}
