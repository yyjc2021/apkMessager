package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.TlF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59271TlF implements InterfaceC44593KzD {
    public final FbUserSession A00;
    public final C273418w A01;

    @NeverInline
    public C59271TlF(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AbstractC165607oQ.A0K();
    }

    @Override // p000X.InterfaceC44593KzD
    public void BPc(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, List list) {
    }

    @Override // p000X.InterfaceC44593KzD
    public void BPe(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, InterfaceC164647mX interfaceC164647mX) {
    }

    @Override // p000X.InterfaceC44593KzD
    public void BPf(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, InterfaceC164647mX interfaceC164647mX) throws NumberFormatException {
        try {
            C24750yX.A0F(((C37781kC) AbstractC29061Hl.A06(this.A00, 65700)).A05(new C56232Ryg(interfaceC60126U9q, this, 31), Long.parseLong(((AbstractC187088rA) interfaceC164647mX).A08)));
        } catch (Exception e) {
            C273418w.A0E(this.A01).execute(new RunnableC59713Tvz(interfaceC60126U9q, this, e));
        }
    }

    @Override // p000X.InterfaceC44593KzD
    public void BeY(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, List list) {
    }

    @Override // p000X.InterfaceC44593KzD
    public void Bea(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, InterfaceC164647mX interfaceC164647mX) {
    }

    @Override // p000X.InterfaceC44593KzD
    public void Beb(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, InterfaceC164647mX interfaceC164647mX) throws NumberFormatException {
        try {
            C24750yX.A0F(((C37781kC) AbstractC29061Hl.A06(this.A00, 65700)).A04(new C56232Ryg(interfaceC60126U9q, this, 32), Long.parseLong(((AbstractC187088rA) interfaceC164647mX).A08)));
        } catch (Exception e) {
            C273418w.A0E(this.A01).execute(new Tw1(interfaceC60126U9q, this, e));
        }
    }
}
