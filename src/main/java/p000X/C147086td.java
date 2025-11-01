package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import java.util.List;

/* renamed from: X.6td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147086td implements InterfaceC44593KzD {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public C147086td(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A05 = context;
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A02 = C273518x.A00(68564);
        this.A04 = C273518x.A00(16421);
        this.A03 = C273318u.A00(66038);
    }

    public static String A00(C147086td c147086td, Object obj, int i) {
        C24750yX.A0G(obj, i);
        return ((C105094wT) c147086td.A03.A00.get()).A00(318);
    }

    public static final void A01(FbUserSession fbUserSession, InterfaceC60126U9q interfaceC60126U9q, C147086td c147086td, String str, boolean z) {
        c147086td.A02(z, str);
        C273418w.A0E(c147086td.A04).execute(new RunnableC59711Tvx(fbUserSession, interfaceC60126U9q, z));
    }

    private final void A02(boolean z, String str) {
        if (str != null) {
            C105094wT c105094wT = (C105094wT) C273418w.A0D(this.A03);
            if (z) {
                c105094wT.A04(318, str);
            } else {
                c105094wT.A03(318, str);
            }
        }
    }

    @Override // p000X.InterfaceC44593KzD
    public void BPc(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, List list) {
        String strA00 = A00(this, list, 2);
        try {
            ((C877146l) C273418w.A0D(this.A01)).A0I(C112785Qg.A00(this.A02, threadKey), list).addResultCallback(new S0Y(interfaceC60126U9q, this, strA00, 9));
        } catch (Exception e) {
            A02(false, strA00);
            C273418w.A0E(this.A04).execute(new RunnableC59705Tvr(interfaceC60126U9q, this, e));
        }
    }

    @Override // p000X.InterfaceC44593KzD
    public void BPe(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, InterfaceC164647mX interfaceC164647mX) {
        List list;
        String strA00 = A00(this, threadKey, 1);
        GroupedMessageForwardMetadata groupedMessageForwardMetadata = (GroupedMessageForwardMetadata) interfaceC164647mX.B09(C130796Dj.A00);
        if (groupedMessageForwardMetadata == null || (list = groupedMessageForwardMetadata.A01) == null) {
            return;
        }
        try {
            ((C877146l) C273418w.A0D(this.A01)).A0I(C112785Qg.A00(this.A02, threadKey), AnonymousClass001.A0v(list)).addResultCallback(new S0Y(interfaceC60126U9q, this, strA00, 10));
        } catch (Exception e) {
            A02(false, strA00);
            C273418w.A0E(this.A04).execute(new RunnableC59706Tvs(interfaceC60126U9q, this, e));
        }
    }

    @Override // p000X.InterfaceC44593KzD
    public void BPf(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, InterfaceC164647mX interfaceC164647mX) {
        String strA00 = A00(this, threadKey, 1);
        try {
            C877146l c877146l = (C877146l) C273418w.A0D(this.A01);
            String strA002 = C112785Qg.A00(this.A02, threadKey);
            String str = ((AbstractC187088rA) interfaceC164647mX).A08;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146l.mMailboxApiHandleMetaProvider.ARm(0);
            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
            int iA03 = AbstractC62092re.A03(c1070751eA07, "unsendMessageWithThreadIdentifier");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C190828ye(c1070751eA07, c877146l, strA002, str, iA03, 0), false), iA03);
            c1070751eA07.addResultCallback(new S0Y(interfaceC60126U9q, this, strA00, 11));
        } catch (Exception e) {
            A02(false, strA00);
            C273418w.A0E(this.A04).execute(new RunnableC59707Tvt(interfaceC60126U9q, this, e));
        }
    }

    @Override // p000X.InterfaceC44593KzD
    public void BeY(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, List list) {
        String strA00 = A00(this, list, 2);
        try {
            ((C877146l) C273418w.A0D(this.A01)).A0H(C112785Qg.A00(this.A02, threadKey), list).addResultCallback(new S0Y(interfaceC60126U9q, this, strA00, 12));
        } catch (Exception e) {
            A02(false, strA00);
            C273418w.A0E(this.A04).execute(new RunnableC59708Tvu(interfaceC60126U9q, this, e));
        }
    }

    @Override // p000X.InterfaceC44593KzD
    public void Bea(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, InterfaceC164647mX interfaceC164647mX) {
        List list;
        String strA00 = A00(this, threadKey, 1);
        GroupedMessageForwardMetadata groupedMessageForwardMetadata = (GroupedMessageForwardMetadata) interfaceC164647mX.B09(C130796Dj.A00);
        if (groupedMessageForwardMetadata == null || (list = groupedMessageForwardMetadata.A01) == null) {
            return;
        }
        try {
            ((C877146l) C273418w.A0D(this.A01)).A0H(C112785Qg.A00(this.A02, threadKey), AnonymousClass001.A0v(list)).addResultCallback(new S0Y(interfaceC60126U9q, this, strA00, 13));
        } catch (Exception e) {
            A02(false, strA00);
            C273418w.A0E(this.A04).execute(new RunnableC59709Tvv(interfaceC60126U9q, this, e));
        }
    }

    @Override // p000X.InterfaceC44593KzD
    public void Beb(ThreadKey threadKey, InterfaceC60126U9q interfaceC60126U9q, InterfaceC164647mX interfaceC164647mX) {
        String strA00 = A00(this, threadKey, 1);
        try {
            ((C877146l) C273418w.A0D(this.A01)).A0V(C112785Qg.A00(this.A02, threadKey), ((AbstractC187088rA) interfaceC164647mX).A08).A00(new S0Y(interfaceC60126U9q, this, strA00, 14));
        } catch (Exception e) {
            A02(false, strA00);
            C273418w.A0E(this.A04).execute(new RunnableC59710Tvw(interfaceC60126U9q, this, e));
        }
    }
}
