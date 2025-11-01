package p000X;

import android.app.Dialog;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.LpK */
/* loaded from: classes9.dex */
public final class C46068LpK extends AbstractC49920O4f {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C49434NoB A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46068LpK(Context context, FbUserSession fbUserSession, DialogInterfaceOnDismissListenerC42105JvY dialogInterfaceOnDismissListenerC42105JvY, NG4 ng4, C49434NoB c49434NoB) {
        super(dialogInterfaceOnDismissListenerC42105JvY, ng4);
        this.A02 = c49434NoB;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0118  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        NG4 ng4;
        Object obj2;
        boolean z;
        C58462jc c58462jc;
        String strA0t;
        C0NH c0nh;
        EnumC16870jG enumC16870jG;
        String str;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        String string = null;
        String str2 = null;
        String str3 = null;
        C49434NoB c49434NoB = this.A02;
        DialogInterfaceOnDismissListenerC42105JvY dialogInterfaceOnDismissListenerC42105JvY = (DialogInterfaceOnDismissListenerC42105JvY) c49434NoB.A00.get();
        Dialog dialog = dialogInterfaceOnDismissListenerC42105JvY.A00;
        if (dialog != null) {
            try {
                dialog.dismiss();
                dialogInterfaceOnDismissListenerC42105JvY.A00 = null;
            } catch (Exception unused) {
            }
        }
        if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
            ng4 = (NG4) c49434NoB.A01.get();
            ng4.A01(EnumC46650MKc.RENDERING_FAILED);
            AbstractC165607oQ.A1D(((NCG) ng4.A05.get()).A00, 2132023212, 0);
        } else {
            C45871Llb c45871Llb = (C45871Llb) obj2;
            if (c45871Llb.A0w() != null && c45871Llb.A0w().A0w() != null && c45871Llb.A0w().A0w().A0L(336560847, C45599Lgg.class, -1717194744) != null) {
                AbstractC44811L6q.A10(C18N.A0J(c45871Llb.A0w().A0w(), C45599Lgg.class, 336560847, -1717194744), C58462jc.class, -650232105, -988564847);
                HT4 ht4A0J = C18N.A0J(c45871Llb.A0w().A0w(), C45600Lgh.class, -365710121, 1250340125);
                if (ht4A0J != null) {
                    String strA0t2 = ht4A0J.A0t(1962741303);
                    int intValue = ht4A0J.getIntValue(-891111811);
                    String strA0t3 = ht4A0J.A0t(-440590732);
                    C271818c c271818cA0G = AbstractC93744aC.A0G();
                    if (strA0t2 == null) {
                        c0nh = (C0NH) c271818cA0G.get();
                        enumC16870jG = EnumC16870jG.MEDIUM_SEVERITY;
                        str = "promotionId is null";
                    } else if (strA0t3 == null) {
                        c0nh = (C0NH) c271818cA0G.get();
                        enumC16870jG = EnumC16870jG.MEDIUM_SEVERITY;
                        str = "encryptedInstanceLogData is null";
                    } else {
                        string = Integer.toString(intValue);
                        str3 = strA0t2;
                        str2 = strA0t3;
                        z = true;
                        ng4 = (NG4) c49434NoB.A01.get();
                        FbUserSession fbUserSession = this.A01;
                        Context context = this.A00;
                        c58462jc = (C58462jc) AbstractC165607oQ.A0H(C18N.A0J(c45871Llb.A0w().A0w(), C45599Lgg.class, 336560847, -1717194744), C58462jc.class, -650232105, -988564847);
                        if (c58462jc != null && (strA0t = c58462jc.A0t(642643451)) != null) {
                            C40266J7h c40266J7hA01 = ((C36705Hbs) C28231Dh.A01(context, 114764)).A01(fbUserSession, strA0t);
                            if (context != null) {
                                c40266J7hA01.A01 = context;
                            }
                            C118825ig c118825igA00 = c40266J7hA01.A00(c40266J7hA01.A01);
                            ng4.A00 = c118825igA00;
                            AbstractC40447JEq.A00(c58462jc, c118825igA00);
                            ng4.A01(EnumC46650MKc.FETCHING_DONE);
                            if (z) {
                                ((C48283Mya) ng4.A06.get()).A00().A02(str3, string, str2);
                            }
                        }
                    }
                    c0nh.CqM(enumC16870jG, "QpTrackingBase", str);
                    z = false;
                    ng4 = (NG4) c49434NoB.A01.get();
                    FbUserSession fbUserSession2 = this.A01;
                    Context context2 = this.A00;
                    c58462jc = (C58462jc) AbstractC165607oQ.A0H(C18N.A0J(c45871Llb.A0w().A0w(), C45599Lgg.class, 336560847, -1717194744), C58462jc.class, -650232105, -988564847);
                    if (c58462jc != null) {
                    }
                } else {
                    z = false;
                    ng4 = (NG4) c49434NoB.A01.get();
                    FbUserSession fbUserSession22 = this.A01;
                    Context context22 = this.A00;
                    c58462jc = (C58462jc) AbstractC165607oQ.A0H(C18N.A0J(c45871Llb.A0w().A0w(), C45599Lgg.class, 336560847, -1717194744), C58462jc.class, -650232105, -988564847);
                    if (c58462jc != null) {
                    }
                }
            }
            ng4.A01(EnumC46650MKc.RENDERING_FAILED);
            AbstractC165607oQ.A1D(((NCG) ng4.A05.get()).A00, 2132023212, 0);
        }
        super.A00 = true;
    }
}
