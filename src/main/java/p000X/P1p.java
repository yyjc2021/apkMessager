package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.services.uicontrol.PickerConfiguration;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.Set;

/* loaded from: classes10.dex */
public final class P1p extends C8r3 {
    public final InterfaceC55906Rs8 A00;
    public final AbstractC1919993c A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC22214Ahr A05;
    public final Context A06;
    public final FbUserSession A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P1p(FbUserSession fbUserSession, Context context) {
        super("PickerListPresenter");
        C18P.A1I(fbUserSession, context);
        this.A07 = fbUserSession;
        this.A06 = context;
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66505);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66018);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A05 = new C9RA(this, 3);
        this.A00 = new R4P(this);
        this.A01 = new C193749Cl(this, 5);
    }

    public static final C53476QJa A00(P1p p1p) {
        if (!p1p.A0U().isPresent()) {
            return new C53476QJa();
        }
        R5L r5l = (R5L) p1p.A0U().get();
        C53476QJa c53476QJa = new C53476QJa();
        C2N6.A06(r5l);
        c53476QJa.A02 = r5l.A02;
        c53476QJa.A00 = r5l.A00;
        c53476QJa.A01 = r5l.A01;
        c53476QJa.A03 = r5l.A03;
        return c53476QJa;
    }

    @Override // p000X.C8r3
    public void A0W() {
        C200579f6 c200579f6 = (C200579f6) C273418w.A0D(this.A04);
        InterfaceC55906Rs8 interfaceC55906Rs8 = this.A00;
        C24750yX.A0G(interfaceC55906Rs8, 0);
        Set set = c200579f6.A05;
        set.remove(interfaceC55906Rs8);
        if (set.isEmpty()) {
            c200579f6.A04.A02 = null;
        }
        ((C8HU) C273418w.A0D(this.A03)).A0A(this.A01);
        ((InterfaceC22289Aj9) C273418w.A0D(this.A02)).Cov(this.A05);
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        EffectItem effectItem;
        C24750yX.A0G(interfaceC21975AdY, 0);
        C0M4 c0m4 = this.A04.A00;
        C200579f6 c200579f6 = (C200579f6) c0m4.get();
        InterfaceC55906Rs8 interfaceC55906Rs8 = this.A00;
        C24750yX.A0G(interfaceC55906Rs8, 0);
        Set set = c200579f6.A05;
        if (set.isEmpty()) {
            R3S r3s = c200579f6.A04;
            InterfaceC55906Rs8 interfaceC55906Rs82 = c200579f6.A03;
            C24750yX.A0G(interfaceC55906Rs82, 0);
            r3s.A02 = interfaceC55906Rs82;
        }
        set.add(interfaceC55906Rs8);
        C0M4 c0m42 = this.A03.A00;
        ((C8HU) c0m42.get()).A09(this.A01);
        ((InterfaceC22289Aj9) C273418w.A0D(this.A02)).A6M(this.A05);
        if (!((C8HU) c0m42.get()).A0C() || (effectItem = ((C8HU) c0m42.get()).A00) == null) {
            return;
        }
        C200579f6 c200579f62 = (C200579f6) c0m4.get();
        String str = ((BaseItem) effectItem).A09;
        R3S r3s2 = c200579f62.A04;
        if (r3s2.A00 == null || !C24750yX.areEqual(str, r3s2.A03)) {
            r3s2.CJy();
            return;
        }
        InterfaceC55906Rs8 interfaceC55906Rs83 = r3s2.A02;
        if (interfaceC55906Rs83 != null) {
            interfaceC55906Rs83.CJx(r3s2.A01, str);
        }
        if (r3s2.A00 != null) {
            InterfaceC55906Rs8 interfaceC55906Rs84 = r3s2.A02;
            if (interfaceC55906Rs84 != null) {
                interfaceC55906Rs84.CK1();
            }
            PickerConfiguration pickerConfiguration = r3s2.A01;
            if (pickerConfiguration != null) {
                r3s2.A00(pickerConfiguration.mSelectedIndex);
            }
        }
    }
}
