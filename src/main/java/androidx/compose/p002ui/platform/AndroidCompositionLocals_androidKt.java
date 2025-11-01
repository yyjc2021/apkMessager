package androidx.compose.p002ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import androidx.compose.runtime.MutableState;
import androidx.savedstate.SavedStateRegistry;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC56225RyY;
import p000X.AbstractC56226RyZ;
import p000X.AbstractC57755Sud;
import p000X.AbstractC57778Sv0;
import p000X.AbstractC57780Sv2;
import p000X.AbstractC58457THa;
import p000X.AbstractC58461THe;
import p000X.AbstractC58634Ta7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C10950Sf;
import p000X.C11000Sk;
import p000X.C18M;
import p000X.C22608AoS;
import p000X.C22816AsA;
import p000X.C24750yX;
import p000X.C43772Kku;
import p000X.C57127Sew;
import p000X.C58322T9q;
import p000X.C58610TZj;
import p000X.C58628Ta1;
import p000X.C58629Ta2;
import p000X.C58675Tam;
import p000X.C58676Tan;
import p000X.C58731Tbi;
import p000X.E46;
import p000X.InterfaceC09720Mh;
import p000X.InterfaceC10960Sg;
import p000X.R13;
import p000X.S4J;
import p000X.S4K;
import p000X.S4L;
import p000X.S4M;
import p000X.TDS;
import p000X.TEQ;
import p000X.TRj;
import p000X.TUE;
import p000X.TUZ;
import p000X.TWQ;
import p000X.TWR;
import p000X.U1A;
import p000X.U1B;
import p000X.U1C;
import p000X.U1D;
import p000X.U1E;
import p000X.U2Y;
import p000X.U2Z;
import p000X.U3P;
import p000X.U61;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class AndroidCompositionLocals_androidKt {
    public static final S4M A00 = S4L.A00(U1A.A00);
    public static final S4M A01 = S4J.A00(U1B.A00);
    public static final S4M A05 = new S4K(U2Y.A00);
    public static final S4M A03 = S4J.A00(U1C.A00);
    public static final S4M A04 = S4J.A00(U1D.A00);
    public static final S4M A02 = S4J.A00(U1E.A00);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, AndroidComposeView androidComposeView, Function2 function2, int i) {
        C58676Tan c58676Tan;
        String strValueOf;
        LinkedHashMap linkedHashMap;
        boolean z;
        interfaceC10960Sg.DCg(-520299287);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, androidComposeView) | i : i;
        if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function2);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 19, 18))) {
            Context context = androidComposeView.getContext();
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            Object obj = C10950Sf.A00;
            if (objA0G == obj) {
                objA0G = AbstractC58634Ta7.A03(new Configuration(AbstractC165617oR.A0A(context)));
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            MutableState mutableState = (MutableState) objA0G;
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            if (objA0G2 == obj) {
                objA0G2 = U3P.A00(mutableState, 35);
                C11000Sk.A0n(c11000Sk, objA0G2);
            }
            androidComposeView.A07 = (Function1) objA0G2;
            Object objA0G3 = C11000Sk.A0G(c11000Sk);
            Object obj2 = objA0G3;
            if (objA0G3 == obj) {
                C58731Tbi c58731Tbi = new C58731Tbi();
                c58731Tbi.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C11000Sk.A0n(c11000Sk, c58731Tbi);
                obj2 = c58731Tbi;
            }
            C57127Sew c57127Sew = (C57127Sew) androidComposeView.A0V.getValue();
            if (c57127Sew == null) {
                throw AnonymousClass001.A0P("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objA0G4 = C11000Sk.A0G(c11000Sk);
            Object obj3 = objA0G4;
            if (objA0G4 == obj) {
                InterfaceC09720Mh interfaceC09720Mh = c57127Sew.A01;
                Object parent = androidComposeView.getParent();
                C24750yX.A0K(parent, C18M.A00(0));
                View view = (View) parent;
                Object tag = view.getTag(R.id._name_removed__res_0x7f0b052a);
                if (!(tag instanceof String) || (strValueOf = (String) tag) == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String strA0b = AbstractC10760Rg.A0b("SaveableStateRegistry", strValueOf, ':');
                SavedStateRegistry savedStateRegistry = interfaceC09720Mh.getSavedStateRegistry();
                Bundle bundleA00 = savedStateRegistry.A00(strA0b);
                if (bundleA00 != null) {
                    linkedHashMap = new LinkedHashMap();
                    Iterator<String> it = bundleA00.keySet().iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        ArrayList parcelableArrayList = bundleA00.getParcelableArrayList(strA0h);
                        C24750yX.A0K(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
                        linkedHashMap.put(strA0h, parcelableArrayList);
                    }
                } else {
                    linkedHashMap = null;
                }
                C58629Ta2 c58629Ta2 = new C58629Ta2(linkedHashMap, U2Z.A00);
                try {
                    z = true;
                    savedStateRegistry.A01(new R13(c58629Ta2, 1), strA0b);
                } catch (IllegalArgumentException unused) {
                    z = false;
                }
                C22816AsA c22816AsA = new C22816AsA(savedStateRegistry, strA0b, 0, z);
                C58628Ta1 c58628Ta1 = new C58628Ta1();
                c58628Ta1.A01 = c58629Ta2;
                c58628Ta1.A00 = c22816AsA;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C11000Sk.A0n(c11000Sk, c58628Ta1);
                obj3 = c58628Ta1;
            }
            C0Es c0Es = C0Es.A00;
            boolean zAEi = interfaceC10960Sg.AEi(obj3);
            Object objA0G5 = C11000Sk.A0G(c11000Sk);
            if (zAEi || objA0G5 == obj) {
                objA0G5 = U3P.A00(obj3, 36);
                C11000Sk.A0n(c11000Sk, objA0G5);
            }
            TUE.A01(interfaceC10960Sg, c0Es, (Function1) objA0G5);
            Object objA0G6 = C11000Sk.A0G(c11000Sk);
            Object obj4 = objA0G6;
            if (objA0G6 == obj) {
                if (Build.VERSION.SDK_INT >= 31) {
                    Vibrator vibrator = (Vibrator) context.getSystemService(Vibrator.class);
                    int[] iArrA1W = AbstractC56225RyY.A1W();
                    // fill-array-data instruction
                    iArrA1W[0] = 1;
                    iArrA1W[1] = 7;
                    iArrA1W[2] = 2;
                    if (vibrator.areAllPrimitivesSupported(iArrA1W)) {
                        C58675Tam c58675Tam = new C58675Tam();
                        c58675Tam.A00 = androidComposeView;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58676Tan = c58675Tam;
                    } else {
                        c58676Tan = new C58676Tan();
                    }
                    C11000Sk.A0n(c11000Sk, c58676Tan);
                    obj4 = c58676Tan;
                }
            }
            Configuration configuration = (Configuration) mutableState.getValue();
            Object objA0G7 = C11000Sk.A0G(c11000Sk);
            if (objA0G7 == obj) {
                objA0G7 = new C58322T9q();
                C11000Sk.A0n(c11000Sk, objA0G7);
            }
            C58322T9q c58322T9q = (C58322T9q) objA0G7;
            Object objA0G8 = C11000Sk.A0G(c11000Sk);
            Object obj5 = objA0G8;
            if (objA0G8 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                C11000Sk.A0n(c11000Sk, configuration2);
                obj5 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj5;
            Object objA0G9 = C11000Sk.A0G(c11000Sk);
            if (objA0G9 == obj) {
                objA0G9 = new TWR(configuration3, c58322T9q);
                C11000Sk.A0n(c11000Sk, objA0G9);
            }
            boolean zAEi2 = interfaceC10960Sg.AEi(context);
            Object objA0G10 = C11000Sk.A0G(c11000Sk);
            if (zAEi2 || objA0G10 == obj) {
                objA0G10 = new C43772Kku(5, context, objA0G9);
                C11000Sk.A0n(c11000Sk, objA0G10);
            }
            TUE.A01(interfaceC10960Sg, c58322T9q, (Function1) objA0G10);
            Object objA0G11 = C11000Sk.A0G(c11000Sk);
            if (objA0G11 == obj) {
                objA0G11 = new TEQ();
                C11000Sk.A0n(c11000Sk, objA0G11);
            }
            TEQ teq = (TEQ) objA0G11;
            Object objA0G12 = C11000Sk.A0G(c11000Sk);
            if (objA0G12 == obj) {
                objA0G12 = new TWQ(teq);
                C11000Sk.A0n(c11000Sk, objA0G12);
            }
            boolean zAEi3 = interfaceC10960Sg.AEi(context);
            Object objA0G13 = C11000Sk.A0G(c11000Sk);
            if (zAEi3 || objA0G13 == obj) {
                objA0G13 = new C43772Kku(6, context, objA0G12);
                C11000Sk.A0n(c11000Sk, objA0G13);
            }
            TUE.A01(interfaceC10960Sg, teq, (Function1) objA0G13);
            S4M s4m = TRj.A07;
            AbstractC58457THa.A01(interfaceC10960Sg, AbstractC58461THe.A00(interfaceC10960Sg, new C22608AoS(0, androidComposeView, obj2, function2), 1059770793), new TDS[]{A00.A02(mutableState.getValue()), A01.A02(context), AbstractC57778Sv0.A00.A02(c57127Sew.A00), AbstractC57780Sv2.A00.A02(c57127Sew.A01), AbstractC57755Sud.A00.A02(obj3), A02.A02(androidComposeView), A03.A02(c58322T9q), A04.A02(teq), s4m.A02(Boolean.valueOf(AnonymousClass001.A1U(TUZ.A04(c11000Sk, s4m)) | androidComposeView.A0M())), TRj.A03.A02(obj4)}, 56);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new E46(i, 0, androidComposeView, function2));
        }
    }

    public static final /* synthetic */ void A01(String str) {
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("CompositionLocal ", str, " not present"));
    }

    public static final S4M getLocalLifecycleOwner() {
        return AbstractC57778Sv0.A00;
    }

    public static final S4M getLocalSavedStateRegistryOwner() {
        return AbstractC57780Sv2.A00;
    }
}
