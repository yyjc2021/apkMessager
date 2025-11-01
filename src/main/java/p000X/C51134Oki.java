package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.orca.R;
import com.facebook.wearable.datax.RemoteChannel;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.json.JsonElementSerializer;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oki */
/* loaded from: classes10.dex */
public final class C51134Oki implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3081$t;

    public C51134Oki(int i) {
        this.f3081$t = i;
    }

    public static C0MR A00(Object obj, int i) {
        return C0K9.A0D(obj, new C51134Oki(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3081$t) {
            case 0:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list = (List) obj;
                Object objA0p = C18N.A0p(list);
                QQT qqt = objA0p != null ? (QQT) objA0p : null;
                C24750yX.A0F(qqt);
                float f = qqt.A00;
                Object obj2 = list.get(1);
                C52844PuN c52844PuN = obj2 != null ? (C52844PuN) obj2 : null;
                C24750yX.A0F(c52844PuN);
                int i = c52844PuN.A00;
                Object obj3 = list.get(2);
                C52843PuM c52843PuM = obj3 != null ? (C52843PuM) obj3 : null;
                C24750yX.A0F(c52843PuM);
                int i2 = c52843PuM.A00;
                C53595QQn c53595QQn = new C53595QQn();
                c53595QQn.A00 = f;
                c53595QQn.A02 = i;
                c53595QQn.A01 = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c53595QQn;
            case 1:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list2 = (List) obj;
                Object objA0p2 = C18N.A0p(list2);
                Boolean bool = objA0p2 != null ? (Boolean) objA0p2 : null;
                C24750yX.A0F(bool);
                boolean zBooleanValue = bool.booleanValue();
                Object obj4 = list2.get(1);
                C52842PuL c52842PuL = obj4 != null ? (C52842PuL) obj4 : null;
                C24750yX.A0F(c52842PuL);
                int i3 = c52842PuL.A00;
                C53587QQa c53587QQa = new C53587QQa();
                c53587QQa.A01 = zBooleanValue;
                c53587QQa.A00 = i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c53587QQa;
            case 2:
            case 3:
                Context context = (Context) obj;
                C24750yX.A0G(context, 0);
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 4:
                ViewModelProvider.Factory factory = QBJ.A00;
                return new C51414Osq();
            case 5:
                AbstractC53780Qb1 abstractC53780Qb1 = (AbstractC53780Qb1) obj;
                C24750yX.A0G(abstractC53780Qb1, 0);
                return abstractC53780Qb1.A00;
            case 6:
                AbstractC53780Qb1 abstractC53780Qb12 = (AbstractC53780Qb1) obj;
                C24750yX.A0G(abstractC53780Qb12, 0);
                if (!(abstractC53780Qb12 instanceof C51513OuY)) {
                    return null;
                }
                C51513OuY c51513OuY = (C51513OuY) abstractC53780Qb12;
                return c51513OuY.A05(c51513OuY.A00.A00);
            case 7:
                View view = (View) obj;
                C24750yX.A0G(view, 0);
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    return parent;
                }
                return null;
            case 8:
                View view2 = (View) obj;
                C24750yX.A0G(view2, 0);
                Object tag = view2.getTag(R.id._name_removed__res_0x7f0b0f49);
                if (tag instanceof WeakReference) {
                    return ((Reference) tag).get();
                }
                if (tag instanceof AbstractC52687Prf) {
                    return tag;
                }
                return null;
            case 9:
                QJv qJv = (QJv) obj;
                C24750yX.A0G(qJv, 0);
                qJv.A01 = true;
                return C0Es.A00;
            case 10:
                C03R c03r = (C03R) obj;
                C24750yX.A0G(c03r, 0);
                return c03r.first;
            case 11:
                return new C51412Oso();
            case 12:
                AbstractC63202tV abstractC63202tV = (AbstractC63202tV) obj;
                C24750yX.A0G(abstractC63202tV, 0);
                return new C51411Osn(SavedStateHandleSupport.createSavedStateHandle(abstractC63202tV));
            case 13:
            case 14:
                AbstractC53780Qb1 abstractC53780Qb13 = (AbstractC53780Qb1) obj;
                C24750yX.A0G(abstractC53780Qb13, 0);
                C51513OuY c51513OuY2 = abstractC53780Qb13.A00;
                if (c51513OuY2 == null || c51513OuY2.A00.A00 != abstractC53780Qb13.A03.A00) {
                    return null;
                }
                return c51513OuY2;
            case 15:
                AbstractC53780Qb1 abstractC53780Qb14 = (AbstractC53780Qb1) obj;
                C24750yX.A0G(abstractC53780Qb14, 0);
                return Integer.valueOf(abstractC53780Qb14.A03.A00);
            case 16:
                QJv qJv2 = (QJv) obj;
                C24750yX.A0G(qJv2, 0);
                qJv2.A02 = true;
                return C0Es.A00;
            case 17:
                C24750yX.A0G(obj, 0);
                C18960nH.A0N("LinkManagerImpl", "Channel received error", Arrays.copyOf(new Object[]{obj}, 1));
                return C0Es.A00;
            case 18:
            case 19:
            case 21:
            case 22:
                RemoteChannel remoteChannel = (RemoteChannel) obj;
                C24750yX.A0G(remoteChannel, 0);
                remoteChannel.getId();
                return C0Es.A00;
            case 20:
            case 23:
            case 24:
            case 27:
                return AbstractC93744aC.A0v("%02x", AbstractC44811L6q.A1a(obj, 1));
            case 25:
            case 26:
                AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(obj, "Link switched to ", ECI.A13(obj)));
                return C0Es.A00;
            case 28:
                AbstractC51209Omj.A00("lam:LinkedDeviceManager", "Stopped gatt");
                return C0Es.A00;
            case 29:
                InterfaceC09800Mt interfaceC09800Mt = (InterfaceC09800Mt) obj;
                InterfaceC55774RpA interfaceC55774RpA = QDX.A00;
                C24750yX.A0G(interfaceC09800Mt, 0);
                C47R c47rA01 = QTp.A01(interfaceC09800Mt, new C47R[0]);
                if (c47rA01 != null) {
                    return c47rA01;
                }
                Object obj5 = QCW.A00.get(interfaceC09800Mt);
                if (obj5 != null) {
                    return obj5;
                }
                if (AbstractC069308o.A00(interfaceC09800Mt).isInterface()) {
                    return new PolymorphicSerializer(interfaceC09800Mt);
                }
                return null;
            case 30:
                InterfaceC09800Mt interfaceC09800Mt2 = (InterfaceC09800Mt) obj;
                InterfaceC55774RpA interfaceC55774RpA2 = QDX.A00;
                C24750yX.A0G(interfaceC09800Mt2, 0);
                C47R c47rA012 = QTp.A01(interfaceC09800Mt2, new C47R[0]);
                if (c47rA012 == null) {
                    c47rA012 = (C47R) QCW.A00.get(interfaceC09800Mt2);
                }
                if (c47rA012 == null) {
                    if (!AbstractC069308o.A00(interfaceC09800Mt2).isInterface()) {
                        return null;
                    }
                    c47rA012 = new PolymorphicSerializer(interfaceC09800Mt2);
                }
                return AbstractC53297QAy.A00(c47rA012);
            case 31:
                return C0Es.A00;
            case 32:
                C51137Okl c51137Okl = (C51137Okl) obj;
                JsonElementSerializer jsonElementSerializer = JsonElementSerializer.A00;
                C24750yX.A0G(c51137Okl, 0);
                C51138Okm c51138Okm = new C51138Okm(new C51055OjH(9));
                C17700kr c17700kr = C17700kr.A00;
                c51137Okl.A00("JsonPrimitive", c17700kr, c51138Okm);
                c51137Okl.A00("JsonNull", c17700kr, new C51138Okm(new C51055OjH(10)));
                c51137Okl.A00("JsonLiteral", c17700kr, new C51138Okm(new C51055OjH(11)));
                c51137Okl.A00("JsonObject", c17700kr, new C51138Okm(new C51055OjH(12)));
                c51137Okl.A00("JsonArray", c17700kr, new C51138Okm(new C51055OjH(13)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Map.Entry entry = (Map.Entry) obj;
                C24750yX.A0G(entry, 0);
                String strA0j = AnonymousClass001.A0j(entry);
                Object value = entry.getValue();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                C5J2.A00(sbA0k, strA0j);
                sbA0k.append(':');
                sbA0k.append(value);
                return C24750yX.A03(sbA0k);
            default:
                return null;
        }
    }
}
