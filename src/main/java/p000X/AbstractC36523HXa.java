package p000X;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;

/* renamed from: X.HXa */
/* loaded from: classes8.dex */
public abstract class AbstractC36523HXa implements InterfaceC44480KxM {
    public static final C36546HXz A0B = C36546HXz.A00;
    public final Context A00;
    public final FbUserSession A01;
    public final HXZ A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C1071251k A08;
    public final boolean A09;
    public final C273418w A0A;

    public AbstractC36523HXa(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme, C1071251k c1071251k) {
        C24750yX.A0G(migColorScheme, 3);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = C27791Ba.A00(context, 114764);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 115458);
        AbstractC272018e.A05(115459);
        this.A02 = new HXZ(migColorScheme);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 115460);
        this.A0A = C273318u.A00(132486);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 132469);
        this.A07 = C18N.A0L();
        this.A08 = c1071251k == null ? C1071251k.A00() : c1071251k;
        this.A09 = AnonymousClass001.A1S(c1071251k);
    }

    public abstract SparseArray A00();

    @NeverInline
    public final N21 A01() {
        return (N21) C273418w.A0D(this.A0A);
    }

    @Override // p000X.InterfaceC44480KxM
    public SparseArray ALG() {
        Window window;
        SparseArray sparseArrayClone = A00().clone();
        C24750yX.A0C(sparseArrayClone);
        Context context = this.A00;
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0233, context);
        C36738HcQ c36738HcQA00 = HYH.A00(new HYA(sparseArrayA0f));
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0245, C18O.A0x("gql", ((C36711Hbz) C273418w.A0D(this.A06)).A00));
        LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("ls", new C36609HaK()), C18N.A17("gs", ((C36710Hby) C273418w.A0D(this.A05)).A00.getValue()), C18N.A17("acq", new C36596Ha7(c36738HcQA00)), C18N.A17("media_store", new C36595Ha6()));
        Activity activityA00 = LBN.A00(context);
        if (activityA00 != null && (window = activityA00.getWindow()) != null) {
            linkedHashMapA07.put("bloks_android_system_insets", new C36603HaE(window));
        }
        FbUserSession fbUserSession = this.A01;
        linkedHashMapA07.put("stream", new C36605HaG(((FbUserSessionImpl) fbUserSession).A04 ? (C36616HaR) JJI.A00.getValue() : C41123JcY.A00(fbUserSession)));
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b023e, linkedHashMapA07);
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0233, context);
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b026b, fbUserSession);
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b023a, true);
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b024c, A0B);
        C36600HaB c36600HaB = (C36600HaB) AbstractC272018e.A07(((C36705Hbs) C273418w.A0D(this.A04)).A00, 114765);
        Object objA05 = AbstractC272018e.A05(49419);
        C36598Ha9 c36598Ha9 = new C36598Ha9(null, C36709Hbx.A01, c36600HaB, (C41967Jsc) C28231Dh.A01(ECF.A0A(c36600HaB.A00), 114763));
        SparseArray sparseArrayA0f2 = AbstractC36435HSq.A0f();
        sparseArrayA0f2.put(R.id._name_removed__res_0x7f0b0f9e, c36598Ha9);
        sparseArrayA0f2.put(R.id._name_removed__res_0x7f0b0f9c, C18N.A0g());
        sparseArrayA0f2.put(R.id._name_removed__res_0x7f0b0f9d, new C36599HaA());
        sparseArrayA0f2.put(R.id._name_removed__res_0x7f0b024a, objA05);
        int size = sparseArrayA0f2.size();
        for (int i = 0; i < size; i++) {
            sparseArrayClone.put(sparseArrayA0f2.keyAt(i), sparseArrayA0f2.valueAt(i));
        }
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0237, c36738HcQA00);
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0257, new LBO());
        return sparseArrayClone;
    }

    @Override // p000X.InterfaceC44480KxM
    public InterfaceC44582Kz2 Abr() {
        return this.A02;
    }
}
