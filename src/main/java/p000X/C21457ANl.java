package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.ANl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21457ANl implements InterfaceC22078AfE {
    public final Context A00;
    public final Fragment A01;
    public final FbUserSession A02;
    public final C0K4 A03;
    public final ThreadKey A04;

    @NeverInline
    public C21457ANl(Context context, Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey) {
        AbstractC165637oT.A1P(context, fbUserSession, fragment);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A04 = threadKey;
        this.A01 = fragment;
        this.A03 = C187108rC.A07(this, 33);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5 A[PHI: r1
      0x00d5: PHI (r1v3 X.5hP) = (r1v2 X.5hP), (r1v12 X.5hP) binds: [B:36:0x00d1, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    @Override // p000X.InterfaceC22078AfE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        C118285hP c118285hPA0z;
        C118285hP c118285hPA10;
        InterfaceC22303AjQ interfaceC22303AjQ;
        C118275hO c118275hOA0y;
        C118275hO c118275hOA0y2;
        C118275hO c118275hOA0y3;
        boolean zA0V = C24750yX.A0V(view, c113955Wf);
        C24750yX.A0G(interfaceC1519178w, 2);
        if (!(interfaceC1519178w instanceof C130906Du)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Expected GenericXmaAction. Got action ");
            sbA0k.append(interfaceC1519178w.AX7().actionName);
            AnonymousClass001.A1D(interfaceC1519178w, " of type ", sbA0k);
            throw AnonymousClass001.A0L(sbA0k.toString());
        }
        InterfaceC118405he interfaceC118405heB09 = c113955Wf.B09(C133986Qx.A00);
        if (interfaceC118405heB09 == null) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0k("Required SyncXmaMetadata not set for CTA type: ", ((C130906Du) interfaceC1519178w).A06, ". (You might be missing a KeyedXmaCtaHandler and are incorrectly falling back to this handler)"));
        }
        InterfaceC22304AjR interfaceC22304AjR = (InterfaceC22304AjR) ((C9IU) interfaceC118405heB09).A00;
        C130906Du c130906Du = (C130906Du) interfaceC1519178w;
        String str = c130906Du.A06;
        Integer num = c130906Du.A04;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        Object obj = null;
        C118285hP c118285hPA11 = (c118265hNBG0 == null || (c118275hOA0y3 = c118265hNBG0.A0y()) == null) ? null : c118275hOA0y3.A11();
        C118285hP c118285hPA0y = (c118265hNBG0 == null || (c118275hOA0y2 = c118265hNBG0.A0y()) == null) ? null : c118275hOA0y2.A0y();
        if (c118265hNBG0 == null || (c118275hOA0y = c118265hNBG0.A0y()) == null) {
            c118285hPA0z = null;
            if (c118265hNBG0 == null) {
                c118285hPA10 = null;
            }
            for (Object obj2 : AbstractC93734aB.A1E(new InterfaceC22303AjQ[]{c118285hPA11, c118285hPA0y, c118285hPA0z, c118285hPA10})) {
                Object obj3 = (InterfaceC22303AjQ) obj2;
                if (C24750yX.areEqual(AbstractC165607oQ.A16((HT4) obj3), str) && (num == null || ((TreeJNI) obj3).getIntValue(-1350568534) == num.intValue())) {
                    obj = obj2;
                    break;
                }
            }
            interfaceC22303AjQ = (InterfaceC22303AjQ) obj;
            if (interfaceC22303AjQ != null) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("CTA ");
                sbA0k2.append(str);
                sbA0k2.append(" Id ");
                sbA0k2.append(num);
                throw AnonymousClass001.A0Q(" not found", sbA0k2);
            }
            ThreadKey threadKey = this.A04;
            Message messageA00 = C7UJ.A00(threadKey, c113955Wf);
            FbUserSession fbUserSession = this.A02;
            C183208jj c183208jjA01 = C183208jj.A01(this.A00, fbUserSession);
            C8YU c8yu = C8YU.A02;
            Map map = (Map) this.A03.getValue();
            C24750yX.A0G(map, 2);
            AEV aev = new AEV();
            aev.A00 = messageA00;
            aev.A01 = map;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c183208jjA01.A07(view, fbUserSession, interfaceC22303AjQ, messageA00, c8yu, threadKey, aev, null, null, null, str, str);
            return zA0V;
        }
        c118285hPA0z = c118275hOA0y.A0z();
        C118275hO c118275hOA0y4 = c118265hNBG0.A0y();
        if (c118275hOA0y4 != null) {
            c118285hPA10 = c118275hOA0y4.A10();
        }
        while (r7.hasNext()) {
        }
        interfaceC22303AjQ = (InterfaceC22303AjQ) obj;
        if (interfaceC22303AjQ != null) {
        }
    }
}
