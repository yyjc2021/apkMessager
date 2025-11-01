package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import java.io.IOException;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Hqe */
/* loaded from: classes8.dex */
public abstract class AbstractC37438Hqe extends Fragment {
    public static final C40847JUz A0A = new C40847JUz();
    public static final String __redex_internal_original_name = "FoaContainerFragment";
    public InterfaceC30062E6z A00;
    public InterfaceC44164Ks8 A01;
    public AnonymousClass473 A02;
    public Boolean A03;
    public String A04;
    public Function0 A05;
    public boolean A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;

    public AbstractC37438Hqe() {
        C43748KkW c43748KkWA00 = C43748KkW.A00(this, 31);
        Integer num = C0RG.A0C;
        this.A09 = A06(num, c43748KkWA00, 32);
        this.A08 = A06(num, C43748KkW.A00(this, 30), 33);
        this.A07 = A06(num, C43748KkW.A00(this, 28), 34);
    }

    public static final InterfaceC30062E6z A05(Bundle bundle) {
        InterfaceC30062E6z interfaceC30062E6z;
        Parcelable parcelable = bundle != null ? bundle.getParcelable("fragment_props") : null;
        if ((parcelable instanceof InterfaceC30062E6z) && (interfaceC30062E6z = (InterfaceC30062E6z) parcelable) != null) {
            return interfaceC30062E6z;
        }
        if (bundle != null) {
            int i = bundle.getInt("fragment_props", -1);
            Object objA01 = AbstractC42008Jth.A01(i);
            interfaceC30062E6z = objA01 instanceof InterfaceC30062E6z ? (InterfaceC30062E6z) objA01 : null;
            AbstractC42008Jth.A04(Integer.valueOf(i));
        }
        return interfaceC30062E6z;
    }

    public static C0K4 A06(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C43748KkW(obj, i));
    }

    public final InterfaceC30062E6z A07() {
        C0K4 c0k4 = this.A08;
        if (c0k4.getValue() == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Props: null. Is fragment state restored: ");
            sbA0k.append(this.A06);
            sbA0k.append(". Is BloksDataStorage cleared: ");
            sbA0k.append(this.A03);
            sbA0k.append(".\n ");
            int i = requireArguments().getInt("fragment_props", -1);
            Object objA01 = AbstractC42008Jth.A01(i);
            if (!(objA01 instanceof InterfaceC30062E6z)) {
                objA01 = null;
            }
            int i2 = requireArguments().getInt("bottomsheet_container", -1);
            Object objA02 = AbstractC42008Jth.A02(InterfaceC44164Ks8.class, Integer.valueOf(i2));
            int i3 = requireArguments().getInt("session", -1);
            Object objA022 = AbstractC42008Jth.A02(AnonymousClass473.class, Integer.valueOf(i3));
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("BloksDataStorage info:\n\tProps key: ");
            sbA0k2.append(i);
            sbA0k2.append(" (exists: ");
            sbA0k2.append(AnonymousClass001.A1S(objA01));
            sbA0k2.append(")\n\tContainer key: ");
            sbA0k2.append(i2);
            sbA0k2.append(" (exists: ");
            sbA0k2.append(AnonymousClass001.A1S(objA02));
            sbA0k2.append(")\n\tSession key: ");
            sbA0k2.append(i3);
            sbA0k2.append(" (exists: ");
            sbA0k2.append(objA022 != null);
            C18960nH.A0E(__redex_internal_original_name, AnonymousClass001.A0e(AnonymousClass001.A0e(")\n", sbA0k2), sbA0k));
        }
        InterfaceC30062E6z interfaceC30062E6z = (InterfaceC30062E6z) c0k4.getValue();
        if (interfaceC30062E6z != null) {
            return interfaceC30062E6z;
        }
        throw AnonymousClass001.A0O();
    }

    public final InterfaceC44164Ks8 A08() {
        InterfaceC44164Ks8 interfaceC44164Ks8 = this.A01;
        if (interfaceC44164Ks8 != null) {
            return interfaceC44164Ks8;
        }
        InterfaceC44164Ks8 interfaceC44164Ks82 = (InterfaceC44164Ks8) AbstractC42008Jth.A03(InterfaceC44164Ks8.class, Integer.valueOf(requireArguments().getInt("bottomsheet_container", -1)));
        this.A01 = interfaceC44164Ks82;
        return interfaceC44164Ks82;
    }

    public final AnonymousClass473 A09() {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A09.getValue();
        if (anonymousClass473 != null) {
            return anonymousClass473;
        }
        throw AnonymousClass001.A0O();
    }

    public String A0A() {
        return this instanceof C39414Ioe ? "LoginScreen" : this instanceof C39418Ioi ? "DEBUG_VOICE_CARD" : this instanceof C39425Iop ? "TaskManagementLauncher" : this instanceof C39422Iom ? "TaskLongPressLauncher" : this instanceof C39423Ion ? "TaskLauncher" : this instanceof C39417Ioh ? C39417Ioh.__redex_internal_original_name : this instanceof C39419Ioj ? C39419Ioj.__redex_internal_original_name : this instanceof C39420Iok ? ((C42777KKy) A07()).A01 : this instanceof C39416Iog ? C39416Iog.__redex_internal_original_name : this instanceof C39415Iof ? "MetaAIButtonDemo" : this instanceof C39421Iol ? "ArtifactLauncher" : this instanceof C39652Isg ? "WriteWithAILauncher" : this instanceof C39638IsS ? C39638IsS.__redex_internal_original_name : this instanceof C39636IsQ ? C39636IsQ.__redex_internal_original_name : this instanceof C39641IsV ? "PromptSheetFragment" : this instanceof C39650Ise ? C39650Ise.__redex_internal_original_name : this instanceof C39635IsP ? C39635IsP.__redex_internal_original_name : this instanceof C39651Isf ? "MetaAIPersonalizationTransparencyLauncher" : this instanceof C39576IrS ? ((C39576IrS) this).A00 : this instanceof C39575IrR ? ((C39575IrR) this).A00 : this instanceof C39642IsW ? "Meta Ai App Install Fragment" : this instanceof C39639IsT ? C39629IsJ.__redex_internal_original_name : this instanceof C39643IsX ? C39643IsX.__redex_internal_original_name : this instanceof C39647Isb ? ((C39647Isb) this).A07 : this instanceof C39645IsZ ? C39645IsZ.__redex_internal_original_name : this instanceof C39644IsY ? ((C39644IsY) this).A05 : this instanceof C39646Isa ? C39646Isa.__redex_internal_original_name : this instanceof C39567IrH ? C39567IrH.__redex_internal_original_name : this instanceof C39568IrI ? C39568IrI.__redex_internal_original_name : this instanceof C39571IrL ? ((C39571IrL) this).A0A : this instanceof C39570IrK ? ((C39570IrK) this).A07 : this instanceof C39569IrJ ? C39569IrJ.__redex_internal_original_name : this instanceof C39640IsU ? C39640IsU.__redex_internal_original_name : this instanceof C39637IsR ? ((C39637IsR) this).A00 : this instanceof C39649Isd ? ((C39649Isd) this).A00 : ((C39648Isc) this).A00;
    }

    public void A0B(Bundle bundle) {
        Object value = this.A09.getValue();
        if (value != null) {
            bundle.putInt("session", AbstractC42008Jth.A00(value));
        }
        InterfaceC30062E6z interfaceC30062E6z = (InterfaceC30062E6z) this.A08.getValue();
        if (interfaceC30062E6z instanceof Parcelable) {
            Parcelable parcelable = (Parcelable) interfaceC30062E6z;
            if (parcelable != null) {
                bundle.putParcelable("fragment_props", parcelable);
            }
        } else if (interfaceC30062E6z != null) {
            N4H.A00(bundle, interfaceC30062E6z, "fragment_props");
        }
        String str = (String) this.A07.getValue();
        if (str != null) {
            bundle.putString("screen_id", str);
        }
    }

    public boolean A0C() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(1401743246);
        super.onCreate(bundle);
        this.A06 = AnonymousClass001.A1S(bundle);
        if (this.A03 == null) {
            C43748KkW c43748KkWA00 = C43748KkW.A00(this, 29);
            this.A05 = c43748KkWA00;
            synchronized (AbstractC42008Jth.A02) {
                AbstractC42008Jth.A03.add(c43748KkWA00);
            }
            this.A03 = false;
        }
        this.A00 = A05(bundle);
        if (bundle != null) {
            if (A08() == null) {
                this.A01 = (InterfaceC44164Ks8) AbstractC42008Jth.A03(InterfaceC44164Ks8.class, Integer.valueOf(bundle.getInt("bottomsheet_container")));
            } else {
                int i = bundle.getInt("bottomsheet_container", -1);
                if (i != -1) {
                    AbstractC42008Jth.A04(Integer.valueOf(i));
                }
            }
        }
        this.A02 = bundle != null ? (AnonymousClass473) AbstractC42008Jth.A03(AnonymousClass473.class, Integer.valueOf(bundle.getInt("session"))) : null;
        this.A04 = bundle != null ? bundle.getString("screen_id") : null;
        C0DX.A08(1986773410, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1764070342);
        super.onDestroy();
        Function0 function0 = this.A05;
        if (function0 != null) {
            synchronized (AbstractC42008Jth.A02) {
                AbstractC42008Jth.A03.remove(function0);
            }
        }
        C0DX.A08(-1931901228, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        if (interfaceC44164Ks8A08 != null) {
            bundle.putInt("bottomsheet_container", AbstractC42008Jth.A00(interfaceC44164Ks8A08));
        }
        A0B(bundle);
    }
}
