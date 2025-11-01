package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AVX implements Runnable {
    public static final String __redex_internal_original_name = "RtcExpressionCircularEffectsAdapter$applyEffect$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C92Q A01;
    public final /* synthetic */ EffectItem A02;
    public final /* synthetic */ InterfaceC22267Ain A03;
    public final /* synthetic */ C9AM A04;
    public final /* synthetic */ Integer A05;
    public final /* synthetic */ String A06;

    public AVX(C92Q c92q, EffectItem effectItem, InterfaceC22267Ain interfaceC22267Ain, C9AM c9am, Integer num, String str, int i) {
        this.A04 = c9am;
        this.A01 = c92q;
        this.A02 = effectItem;
        this.A06 = str;
        this.A03 = interfaceC22267Ain;
        this.A05 = num;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002f A[PHI: r0 r3
      0x002f: PHI (r0v18 X.Aig) = (r0v6 X.Aig), (r0v25 X.Aig) binds: [B:26:0x00ad, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r3v4 X.Ain) = (r3v0 X.Ain), (r3v6 X.Ain) binds: [B:26:0x00ad, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        InterfaceC22267Ain interfaceC22267Ain;
        InterfaceC22260Aig interfaceC22260AigA00;
        C9AM c9am = this.A04;
        C273418w.A0G(c9am.A07);
        FbUserSession fbUserSession = c9am.A03;
        if (C123985sb.A00(fbUserSession) && this.A01.A00() == -5) {
            interfaceC22267Ain = null;
            interfaceC22260AigA00 = C8QT.A00(((C8HY) AbstractC29061Hl.A04(c9am.A01, fbUserSession, 67687)).A02);
            if (interfaceC22260AigA00 != null) {
            }
        } else {
            EffectItem effectItem = this.A02;
            if (effectItem != null) {
                Context context = c9am.A01;
                C8HU c8hu = (C8HU) AbstractC29061Hl.A04(context, fbUserSession, 66018);
                C8HY c8hy = (C8HY) AbstractC29061Hl.A04(context, fbUserSession, 67687);
                Integer num = C0RG.A0u;
                Integer num2 = C0RG.A00;
                C92Q c92q = C92Q.A01;
                String strA0c = !AbstractC202069iL.A00(effectItem) ? AnonymousClass001.A0c(AbstractC165617oR.A0k(effectItem), c8hu.A0R) : null;
                C2N6.A07(num, "effectTrigger");
                c8hy.A02(new A26(effectItem, num, num2, strA0c, null));
                String str = this.A06;
                if (str != null) {
                    c8hy.A03(new JSONObject(C18O.A0x("imageUrl", str)));
                }
            } else {
                interfaceC22267Ain = this.A03;
                if (interfaceC22267Ain != null && (interfaceC22260AigA00 = C8QT.A00(((C8HY) AbstractC29061Hl.A04(c9am.A01, fbUserSession, 67687)).A02)) != null) {
                    interfaceC22260AigA00.CwX(interfaceC22267Ain);
                }
            }
        }
        Integer num3 = this.A05;
        if (num3 != null) {
            c9am.A0C(num3.intValue(), C9YI.A06);
        }
        c9am.A0C(this.A00, C9YI.A06);
    }
}
