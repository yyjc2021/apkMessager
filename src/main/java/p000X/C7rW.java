package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.7rW */
/* loaded from: classes5.dex */
public final class C7rW implements InterfaceC22128AgE {
    public final ThreadKey A02;
    public final C273418w A01 = C273318u.A00(67422);
    public final C273418w A00 = C273318u.A00(69382);

    public C7rW(ThreadKey threadKey) {
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC22128AgE
    public InterfaceC22127AgD AwO() {
        return new AI9(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0079  */
    @Override // p000X.InterfaceC22128AgE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BWk(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        C206889rd c206889rd = (C206889rd) C273418w.A0D(this.A01);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (((C81553qT) C273418w.A0D(c206889rd.A01)).A00(fbUserSessionA02)) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(c206889rd.A00);
            if (C18N.A1X(C1CO.A05(fbUserSessionA02), 72340937325418671L) && AbstractC165607oQ.A1Z(interfaceC164647mX) && !AbstractC169727wR.A00(interfaceC164647mX) && !AbstractC174078Aw.A00(interfaceC164647mX)) {
                boolean z = interfaceC164647mX instanceof C5WZ;
                if (z) {
                    ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
                    if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                        Iterator<E> it = immutableList.iterator();
                        while (it.hasNext()) {
                            if (((Photo) it.next()).A0K) {
                                break;
                            }
                        }
                        if (!C169567wB.A00.A00(fbUserSessionA02, interfaceC164647mX)) {
                            if (z) {
                                if (ThreadKey.A0q(threadKey) || threadKey.A12() || threadKey.A1L() || threadKey.A11()) {
                                    return true;
                                }
                            } else if (interfaceC164647mX instanceof C113945We) {
                                c0m4A0I.get();
                                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA02, 0), 72340937325615282L)) {
                                }
                            }
                        }
                    } else if (!C169567wB.A00.A00(fbUserSessionA02, interfaceC164647mX)) {
                    }
                }
            }
        }
        return false;
    }
}
